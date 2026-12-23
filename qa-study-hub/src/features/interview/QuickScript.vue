<script setup lang="ts">
import { computed, nextTick, onBeforeUnmount, ref, watch } from 'vue'
import { useStorage, useEventListener } from '@vueuse/core'
import { rescue, type Script } from '@/content/dryrun'
import { topics, localized, findScripts } from './quickIndex'

const tab = useStorage('qa-dryrun-topic-v2', 'focus')
const openId = useStorage('qa-dryrun-open', '')
const onlyHot = useStorage('qa-dryrun-hot', false)
const showVi = useStorage('qa-dryrun-vi', true)
const query = ref('')
const search = ref<HTMLInputElement>()
const list = ref<HTMLElement>()
const card = ref<HTMLElement>()
const help = ref(false)
const example = ref(false)
const exampleTitles: Record<string, string> = {
  logincases: '7 ca kiểm thử',
  bugsample: 'Mẫu Jira',
  casesample: 'Mẫu test case',
  retest: 'Ví dụ Login',
  severity: 'Ví dụ',
  form: '10 ca kiểm thử',
  anyfeature: 'Ví dụ tìm kiếm',
}
const exampleTitle = computed(() => current.value?.code && exampleTitles[current.value.id])
const done = ref(new Set<string>())
const active = computed(() => topics.find((g) => g.id === tab.value) ?? topics[0])
const searching = computed(() => !!query.value.trim())
const shown = computed(() =>
  searching.value
    ? [{ title: 'Tất cả chủ đề', items: findScripts(query.value, onlyHot.value) }]
    : active.value.sections
        .map((g) => ({ ...g, items: g.items.filter((item) => !onlyHot.value || item.hot) }))
        .filter((g) => g.items.length),
)
const results = computed(() => shown.value.flatMap((g) => g.items))
const current = computed(() => results.value.find((s) => s.id === openId.value) ?? results.value[0])
const tr = computed(() => (showVi.value && current.value ? localized[current.value.id] : undefined))

watch([query, tab, onlyHot], () => {
  help.value = false
  if (searching.value || !results.value.some((s) => s.id === openId.value))
    openId.value = results.value[0]?.id ?? ''
  list.value?.scrollTo(0, 0)
})
watch([current, help], () => {
  stop()
  example.value = false
  copied.value = false
  card.value?.scrollTo(0, 0)
})
function clearSearch() {
  query.value = ''
  search.value?.focus()
}
function topic(id: string) {
  query.value = ''
  tab.value = id
  help.value = false
}
function select(item: Script) {
  help.value = false
  openId.value = item.id
  done.value.add(item.id)
}
function step(delta: number) {
  const items = results.value
  if (!items.length) return
  select(items[(items.indexOf(current.value) + delta + items.length) % items.length])
  nextTick(() => list.value?.querySelector('[aria-pressed=true]')?.scrollIntoView({ block: 'nearest' }))
}
useEventListener(
  window,
  'keydown',
  (event: KeyboardEvent) => {
    if (
      event.isComposing ||
      event.altKey ||
      event.ctrlKey ||
      event.metaKey ||
      document.querySelector('[aria-modal="true"]')
    )
      return
    const target = event.target as HTMLElement
    if (target !== search.value && target.closest('input,textarea,select,[contenteditable]')) return
    if (event.key !== '/' && target !== document.body && !target.closest('.quick')) return
    if (event.key === '/' && target !== search.value) {
      event.preventDefault()
      event.stopImmediatePropagation()
      search.value?.focus()
      search.value?.select()
    } else if (event.key === 'Escape') {
      if (help.value) help.value = false
      else if (query.value) query.value = ''
      else search.value?.blur()
    } else if (event.key === 'ArrowDown' || event.key === 'ArrowUp') {
      event.preventDefault()
      step(event.key === 'ArrowDown' ? 1 : -1)
    } else if (event.key === 'Enter' && target === search.value && current.value) {
      event.preventDefault()
      select(current.value)
      search.value?.blur()
    }
  },
  { capture: true },
)
const canSpeak = 'speechSynthesis' in window
const speaking = ref('')
function stop() {
  if (canSpeak) window.speechSynthesis.cancel()
  speaking.value = ''
}
function listen(text: string) {
  const same = speaking.value === text
  stop()
  if (same) return
  const u = new SpeechSynthesisUtterance(text)
  u.lang = 'en-US'
  u.rate = 0.8
  u.onend = () => {
    if (speaking.value === text) speaking.value = ''
  }
  speaking.value = text
  window.speechSynthesis.speak(u)
}
onBeforeUnmount(stop)

const copied = ref(false)
async function copy(text: string) {
  await navigator.clipboard.writeText(text)
  copied.value = true
  setTimeout(() => (copied.value = false), 1500)
}
</script>

<template>
  <div class="wrap">
    <div class="quick">
      <div class="bar">
        <h1>Tra nhanh</h1>
        <label class="lookup"
          ><i class="pi pi-search"></i>
          <input
            ref="search"
            v-model="query"
            type="search"
            aria-label="Tìm câu phỏng vấn"
            placeholder="Tìm mọi chủ đề · nút lưu, Jira, verify…"
            autocomplete="off"
          />
          <kbd v-if="!query">/</kbd></label
        >
        <button :aria-pressed="onlyHot" @click="onlyHot = !onlyHot">
          <i class="pi pi-star"></i> Hay hỏi
        </button>
        <button :aria-pressed="showVi" @click="showVi = !showVi">Dịch Việt</button>
        <button :aria-pressed="help" @click="help = !help">Khi bí</button>
        <RouterLink to="/phong-van/qa">Luyện nói <i class="pi pi-arrow-right"></i></RouterLink>
      </div>
      <div class="tabs" role="group" aria-label="Nhóm câu hỏi">
        <button
          v-for="g in topics"
          :key="g.id"
          :aria-pressed="!searching && active.id === g.id"
          @click="topic(g.id)"
        >
          {{ g.title }}
        </button>
      </div>
      <div class="panes">
        <div class="browse">
          <div class="info">
            <span role="status">{{ results.length }} câu{{ searching ? ' tìm thấy' : '' }}</span>
            <button v-if="done.size" title="Xóa dấu đã xem" @click="done.clear()">
              {{ done.size }} đã xem <i class="pi pi-refresh"></i>
            </button>
            <span class="keys">↑ ↓ chọn câu</span>
          </div>
          <div ref="list" class="list">
            <section v-for="g in shown" :key="g.title">
              <h3 v-if="g.items.length">{{ g.title }}</h3>
              <div class="chips">
                <button
                  v-for="s in g.items"
                  :key="s.id"
                  :aria-pressed="current?.id === s.id && !help"
                  :title="s.q"
                  @click="select(s)"
                >
                  <i v-if="done.has(s.id)" class="pi pi-check"></i>
                  <span>{{ s.tag }}</span><i
                    v-if="s.hot && !onlyHot && active.id !== 'focus'"
                    class="pi pi-star-fill"
                  ></i>
                </button>
              </div>
            </section>
          </div>
        </div>
        <article ref="card" tabindex="0" aria-label="Câu trả lời">
          <div v-if="help" class="rescue">
            <button class="back" @click="help = false">Quay lại</button>
            <section v-for="col in rescue" :key="col.title">
              <h2>{{ col.title }}</h2>
              <p v-for="[en, meaning] in col.items" :key="en">
                <span lang="en">{{ en }}</span><small v-if="showVi">{{ meaning }}</small>
              </p>
            </section>
          </div>
          <template v-else-if="current">
            <div class="head">
              <h2 lang="en" style="flex: 1">{{ current.q }}</h2>
              <button v-if="exampleTitle" :aria-pressed="example" @click="example = !example">
                {{ example ? 'Câu trả lời' : exampleTitle }}
              </button>
              <button v-if="canSpeak" @click="listen(current.say.join(' ') + ' ' + (current.end ?? ''))">
                <i :class="speaking ? 'pi pi-stop' : 'pi pi-volume-up'"></i> {{ speaking ? 'Dừng' : 'Nghe' }}
              </button>
            </div>
            <small v-if="tr">{{ tr.q }}</small>
            <template v-if="!example">
              <div v-if="tr" class="words">
                <span v-for="[en, meaning] in tr.words" :key="en"
                  ><b lang="en">{{ en }}</b> {{ meaning }}</span
                >
              </div>
              <p v-else-if="showVi">{{ current.vi }}</p>
              <ol>
                <li v-for="(line, i) in current.say" :key="i">
                  <span lang="en">{{ line }}</span><small v-if="tr">{{ tr.say[i] }}</small>
                </li>
              </ol>
              <p v-if="current.end" class="end">
                <span lang="en">{{ current.end }}</span><small v-if="tr">{{ tr.end }}</small>
              </p>
            </template>
            <template v-if="current.code && (!exampleTitle || example)">
              <div class="snippet">
                <strong>Ví dụ</strong
                ><button @click="copy(current.code)">
                  <i class="pi pi-copy"></i> {{ copied ? 'Đã chép' : 'Sao chép' }}
                </button>
              </div>
              <pre><code>{{current.code}}</code></pre>
            </template>
            <details v-if="showVi && tr && current.vi">
              <summary>Gợi ý trả lời</summary>
              {{ current.vi }}
            </details>
          </template>
          <div v-else>
            <h2>Chưa tìm thấy câu phù hợp</h2>
            <p>Thử một từ như “login”, “bug” hoặc “Save”.</p>
            <button v-if="onlyHot" @click="onlyHot = false">Bỏ lọc câu hay hỏi</button>
            <button v-if="query" @click="clearSearch">Xóa tìm kiếm</button>
          </div>
        </article>
      </div>
    </div>
  </div>
</template>
<style scoped src="./quickScript.css"></style>
