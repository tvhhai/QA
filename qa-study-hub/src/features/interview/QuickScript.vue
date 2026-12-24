<script setup lang="ts">
import { computed, nextTick, onBeforeUnmount, onMounted, ref, watch } from 'vue'
import { useStorage, useEventListener } from '@vueuse/core'
import { rescue } from '@/content/dryrun'
import { topics, localized, findScripts, resolveId } from './quickIndex'

import { useRoute } from 'vue-router'
import { useProgress } from '@/stores/progress'
import { related } from './related'
import { entryById, practicePath, type Entry } from './catalog'
import { spoken } from './answers'
import RecallActions from './RecallActions.vue'

const progress = useProgress()
const route = useRoute()
// Mỗi tab trình duyệt giữ chủ đề và câu đang mở riêng (sessionStorage), để mở 2 tab soạn 2 câu.
const tab = useStorage('qa-dryrun-topic-v2', 'focus', sessionStorage)
const openId = useStorage('qa-dryrun-open', '', sessionStorage)
const onlyHot = useStorage('qa-dryrun-hot', false, localStorage, { listenToStorageChanges: false })
const showVi = useStorage('qa-dryrun-vi', true, localStorage, { listenToStorageChanges: false })
openId.value = resolveId(openId.value)
const migrated: Record<string, string> = {
  start: 'frontend',
  fe: 'frontend',
  qawork: 'qa',
  element: 'playwright',
  live: 'playwright',
  event: 'playwright',
  fw: 'framework',
  tools: 'framework',
  jiraFlow: 'jira',
  scrum: 'jira',
  code: 'java',
}
const home = (id: string) =>
  topics.slice(1).find((t) => t.sections.some((g) => g.items.some((s) => s.id === id)))
if (migrated[tab.value]) tab.value = home(openId.value)?.id ?? migrated[tab.value]
const linked = resolveId(String(route.query.q ?? ''))
if (route.query.round === 'start' || (!linked && tab.value === 'focus')) {
  tab.value = 'focus'
  openId.value = 'self'
  onlyHot.value = false
} else if (linked && home(linked)) {
  tab.value = home(linked)!.id
  openId.value = linked
  onlyHot.value = false
}
const section = ref('')
const query = ref('')
const search = ref<HTMLInputElement>()
const list = ref<HTMLElement>()
const card = ref<HTMLElement>()
const help = ref(false)
const example = ref(false)
const expanded = ref(false)
const variant = ref(0)
const filter = ref('all')
const done = ref(new Set<string>())
const active = computed(() => topics.find((g) => g.id === tab.value) ?? topics[0])
const searching = computed(() => !!query.value.trim())
function matches(item: Entry) {
  if (onlyHot.value && !item.hot) return false
  const review = progress.reviews['itv-' + item.progressId]
  switch (filter.value) {
    case 'saved':
      return progress.saved.includes(item.progressId)
    case 'known':
      return !!review?.streak
    case 'weak':
      return !review?.streak
    case 'scenario':
      return item.scenario
    default:
      return true
  }
}
const shown = computed(() => {
  const groups = searching.value
    ? [{ title: 'Tất cả chủ đề', items: findScripts(query.value) }]
    : active.value.sections
  return groups.map((g) => ({ ...g, items: g.items.filter(matches) })).filter((g) => g.items.length)
})
const sections = computed(() => shown.value.filter((g) => !section.value || g.title === section.value))
const results = computed(() => sections.value.flatMap((g) => g.items))
const current = computed(() => results.value.find((s) => s.id === openId.value) ?? results.value[0])
const tr = computed(() => (current.value ? localized[current.value.id] : undefined))
const summary = computed(() => (current.value ? spoken(current.value) : undefined))
const alt = computed(() => current.value?.variants[variant.value - 1])
const lines = computed(() =>
  alt.value
    ? [[alt.value.answer, alt.value.translation]]
    : ((expanded.value ? summary.value?.full : summary.value?.brief) ?? []),
)
const inlineCode = computed(() =>
  ['savebtn', 'rowbtn', 'javaList', 'iconbtn', 'failedsave'].includes(current.value?.id),
)
const reading = computed(() => lines.value.map((r) => r[0]).join(' '))
const inRound = computed(() => active.value.id === 'focus' && !searching.value)
const rehearsal = ref(false)
const reveal = ref(false)
const hidden = computed(() => inRound.value && rehearsal.value && !reveal.value)
const trail = ref<string[]>([])
const branches = computed(() =>
  current.value ? related(current.value.id, inRound.value).map(entryById) : [],
)
function follow(id: string, back = false) {
  if (!back && current.value && id !== current.value.id) trail.value.push(current.value.id)
  resetFilters()
  // Câu tiếp theo có thể nằm ở nhóm khác: chuyển sang nhóm đó, vẫn giữ đường quay lại.
  if (!inRound.value && (searching.value || !results.value.some((s) => s.id === id))) {
    query.value = ''
    tab.value = home(id)?.id ?? 'focus'
  }
  select(entryById(id))
  nextTick(() => {
    list.value?.querySelector('[aria-pressed=true]')?.scrollIntoView({ block: 'nearest' })
    if (card.value && getComputedStyle(card.value).overflowY === 'visible')
      card.value.scrollIntoView({ block: 'start' })
  })
}
function previous() {
  const id = trail.value.pop()
  if (id) follow(id, true)
}
function restart() {
  trail.value = []
  done.value.clear()
  reveal.value = false
  example.value = false
  expanded.value = false
  variant.value = 0
  stop()
  follow('self', true)
}
function showSample() {
  reveal.value = true
  stop()
}
function toggleRehearsal() {
  stop()
  rehearsal.value = !rehearsal.value
  reveal.value = false
  example.value = false
  expanded.value = false
  variant.value = 0
}
watch(query, (value) => {
  if (!value) return
  trail.value = []
  rehearsal.value = false
})
const savedCount = computed(() => progress.saved.length)
function resetFilters() {
  section.value = ''
  filter.value = 'all'
  onlyHot.value = false
}
watch([query, tab, filter, onlyHot], () => {
  section.value = ''
})
watch([query, tab, filter, onlyHot, section], () => {
  help.value = false
  if (searching.value || !results.value.some((s) => s.id === openId.value))
    openId.value = results.value[0]?.id ?? ''
  list.value?.scrollTo(0, 0)
})
watch([current, help], () => {
  reveal.value = false
  stop()
  example.value = false
  expanded.value = false
  variant.value = 0
  copied.value = false
  card.value?.scrollTo(0, 0)
})
watch(reading, stop)
onMounted(() => {
  list.value?.querySelector('[aria-pressed=true]')?.scrollIntoView({ block: 'nearest' })
})
function clearSearch() {
  query.value = ''
  search.value?.focus()
}
function topic(id: string) {
  query.value = ''
  trail.value = []
  rehearsal.value = false
  tab.value = id
  if (id === 'focus') restart()
  help.value = false
  resetFilters()
}
function select(item: Entry) {
  help.value = false
  openId.value = item.id
  done.value.add(item.id)
}
const exampleTitles: Record<string, string> = {
  ai: 'Xem prompt',
  ciFail: 'Ví dụ 401',
  noUI: 'Test case',
  logincases: '7 ca kiểm thử',
  bugsample: 'Mẫu Jira',
  casesample: 'Mẫu test case',
  retest: 'Ví dụ Login',
  severity: 'Ví dụ',
  form: '10 ca kiểm thử',
  anyfeature: 'Ví dụ tìm kiếm',
}
const exampleTitle = computed(() => current.value?.code && exampleTitles[current.value.id])
function changeVariant(i: number) {
  variant.value = i
  example.value = false
  expanded.value = false
}
function step(delta: number) {
  const items = results.value
  if (!items.length) return
  const item = items[(items.indexOf(current.value) + delta + items.length) % items.length]
  if (inRound.value) return follow(item.id)
  select(item)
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
    if (event.key !== '/' && target.closest('select')) return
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
        <button :aria-pressed="showVi" @click="showVi = !showVi">Dịch Việt</button>
        <button :aria-pressed="help" @click="help = !help">Khi bí</button>
        <RouterLink :to="{ path: '/phong-van/life-cycle', query: { step: current?.step } }"
          >Life Cycle</RouterLink
        >
        <RouterLink :to="current ? practicePath(current.progressId) : '/phong-van/qa'">Luyện nói</RouterLink>
        <RouterLink to="/phong-van/saved"><i class="pi pi-bookmark"></i> Đã lưu {{ savedCount }}</RouterLink>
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
          <div v-if="inRound" class="info round-tools">
            <button @click="restart" title="Về câu giới thiệu"><i class="pi pi-refresh"></i> Từ đầu</button>
            <button :disabled="!trail.length" @click="previous">
              <i class="pi pi-arrow-left"></i> Quay lại
            </button>
            <button :aria-pressed="rehearsal" @click="toggleRehearsal">
              <i class="pi pi-microphone"></i> Tự nói
            </button>
          </div>
          <div v-else class="info">
            <select v-model="filter" aria-label="Lọc câu hỏi">
              <option value="all">Tất cả</option>
              <option value="scenario">Tình huống</option>
              <option value="weak">Chưa nhớ</option>
              <option value="known">Đã nhớ</option>
              <option value="saved">Đã lưu</option>
            </select>
            <button :aria-pressed="onlyHot" @click="onlyHot = !onlyHot">
              <i class="pi pi-star"></i> Hay hỏi
            </button>
            <span role="status">{{ results.length }} câu</span>
            <span class="keys" title="Phím lên và xuống để đổi câu">↑ ↓</span>
          </div>
          <div v-if="!searching && active.id !== 'focus' && (shown.length > 1 || section)" class="jump-group">
            <select aria-label="Chọn nhóm nhỏ" v-model="section">
              <option value="">Tất cả nhóm · {{ active.title }}</option>
              <option v-for="g in shown" :key="g.title" :value="g.title">
                {{ g.title }} ({{ g.items.length }})
              </option>
            </select>
            <button v-if="section" @click="section = ''">Bỏ nhóm</button>
          </div>
          <div ref="list" class="list">
            <section v-for="g in sections" :key="g.title">
              <h3>{{ g.title }}</h3>
              <div class="chips">
                <button
                  v-for="s in g.items"
                  :key="s.id"
                  :aria-pressed="current?.id === s.id && !help"
                  :class="{ seen: done.has(s.id) }"
                  :title="s.q"
                  @click="inRound ? follow(s.id) : select(s)"
                >
                  <i
                    v-if="progress.reviews['itv-' + s.progressId]?.streak"
                    class="pi pi-check"
                    aria-label="Đã nhớ"
                  ></i>
                  <span>{{ s.tag }}</span>
                  <i
                    v-if="progress.saved.includes(s.progressId)"
                    class="pi pi-bookmark-fill"
                    aria-label="Đã lưu"
                  ></i>
                  <i v-else-if="s.hot && !onlyHot && active.id !== 'focus'" class="pi pi-star-fill"></i>
                </button>
              </div>
            </section>
            <button v-if="done.size && !inRound" class="clear" @click="done.clear()">
              Xóa dấu đã xem ({{ done.size }})
            </button>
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
          <template v-else-if="current && summary && tr">
            <div class="head">
              <h2 lang="en">{{ alt?.en ?? current.q }}</h2>
              <button v-if="canSpeak" @click="listen(hidden ? current.q : reading)">
                <i :class="speaking ? 'pi pi-stop' : 'pi pi-volume-up'"></i>
                {{ speaking ? 'Dừng' : hidden ? 'Nghe câu hỏi' : 'Nghe' }}
              </button>
            </div>
            <small v-if="showVi">{{ alt?.vi ?? tr.q }}</small>
            <div class="words">
              <b
                v-for="cue in summary.keywords"
                :key="cue"
                lang="en"
                :title="tr.words.find(([word]) => word === cue)?.[1]"
                >{{ cue }}</b
              >
              <button v-if="hidden" @click="showSample">Xem câu mẫu</button>
              <button
                v-else-if="!inRound && inlineCode && !variant && current.code"
                @click="copy(current.code)"
              >
                {{ copied ? 'Đã chép' : 'Chép code' }}
              </button>
              <button v-else-if="current.code" :aria-pressed="example" @click="example = !example">
                {{ example ? 'Trả lời' : (exampleTitle ?? 'Code') }}
              </button>
              <button v-if="!hidden && summary.hasMore && !variant && !example" @click="expanded = !expanded">
                {{ expanded ? 'Nói ngắn' : 'Đầy đủ' }}
              </button>
            </div>
            <p v-if="hidden" class="hint">
              Thử nói trong 30 giây với ba từ khóa. Chọn câu hỏi tiếp dựa trên ý bạn vừa nói.
            </p>
            <div v-else-if="example && current.code">
              <div class="snippet">
                <strong>Ví dụ</strong
                ><button @click="copy(current.code)">{{ copied ? 'Đã chép' : 'Sao chép' }}</button>
              </div>
              <pre><code>{{current.code}}</code></pre>
            </div>
            <ol v-else>
              <li v-for="([en, meaning], i) in lines" :key="i">
                <span lang="en">{{ en }}</span><small v-if="showVi">{{ meaning }}</small>
              </li>
            </ol>
            <pre
              v-if="!inRound && !example && !variant && current.code && inlineCode"
              class="inline-example"
            ><code>{{current.code}}</code></pre>
            <div v-if="!example && branches.length" class="follow-ups">
              <h3>{{ current.id === 'ask' ? 'Kết thúc buổi tập' : 'Có thể được hỏi tiếp' }}</h3>
              <button
                v-for="item in branches"
                :key="item.id"
                :title="localized[item.id].q"
                @click="inRound && item.id === 'self' ? restart() : follow(item.id)"
              >
                <span v-if="showVi">{{ item.tag }}</span><span lang="en">{{ item.q }}</span
                ><i class="pi pi-angle-right"></i>
              </button>
              <button v-if="!inRound && trail.length" @click="previous">
                <i class="pi pi-arrow-left"></i> Quay lại câu trước
              </button>
            </div>
            <div class="answer-actions">
              <RecallActions :id="current.progressId" />
              <RouterLink
                v-if="current.step"
                :to="{ path: '/phong-van/life-cycle', query: { step: current.step } }"
                ><i class="pi pi-sitemap"></i> Sơ đồ</RouterLink
              >
              <RouterLink v-if="current.lesson" :to="current.lesson">Bài học</RouterLink>
            </div>
            <div v-if="!hidden && current.variants.length" class="variants">
              <span>Cách hỏi khác</span>
              <button
                v-for="(q, i) in [current.q, ...current.variants.map((v) => v.en)]"
                :key="i"
                :title="q"
                :aria-pressed="variant === i"
                @click="changeVariant(i)"
              >
                {{ i === 0 ? 'Gốc' : current.variants[i - 1].key ? 'Phỏng vấn' : 'Tình huống' }}
              </button>
            </div>
            <details :key="current.id" v-if="showVi && !hidden">
              <summary>Từ vựng và gợi ý</summary>
              <p v-for="[word, meaning] in tr.words" :key="word">
                <b>{{ word }}</b> {{ meaning }}
              </p>
              <p>{{ current.vi }}</p>
            </details>
          </template>
          <div v-else>
            <h2>Chưa có câu phù hợp</h2>
            <p>Thử “Save”, “Jira” hoặc “hồi quy”.</p>
            <button v-if="onlyHot || section || filter !== 'all'" @click="resetFilters">Bỏ bộ lọc</button>
            <button v-if="query" @click="clearSearch">Xóa tìm kiếm</button>
          </div>
        </article>
      </div>
    </div>
  </div>
</template>
<style scoped src="./quickScript.css"></style>
