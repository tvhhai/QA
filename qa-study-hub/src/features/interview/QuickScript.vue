<script setup lang="ts">
import { computed, nextTick, onBeforeUnmount, ref } from 'vue'
import { useStorage, onKeyStroke } from '@vueuse/core'
import { groups, rescue, type Script } from '@/content/dryrun'
import { vi } from '@/content/dryrun.vi'
import { layout } from '@/content/dryrun.layout'

const all = groups.flatMap((g) => g.items)
const openId = useStorage('qa-dryrun-open', '')
const onlyHot = useStorage('qa-dryrun-hot', false)
const showVi = useStorage('qa-dryrun-vi', true)
const current = computed(() => all.find((s) => s.id === openId.value))
const tr = computed(() => (showVi.value && current.value ? vi[current.value.id] : undefined))
const byId = new Map(all.map((s) => [s.id, s]))
const tab = useStorage('qa-dryrun-tab', 'start')
const active = computed(() => layout.find((g) => g.id === tab.value) ?? layout[0])
// "Chỉ câu hay hỏi" lọc trong tab đang mở
const shown = computed(() =>
  active.value.sections
    .map(([title, ids]) => ({
      title,
      items: ids.map((id) => byId.get(id)!).filter((s) => !onlyHot.value || s.hot),
    }))
    .filter((g) => g.items.length),
)

// Câu đã trả lời trong buổi này, để khỏi lạc
const done = ref<string[]>([])
const card = ref<HTMLElement>()
async function open(s: Script) {
  stop()
  openId.value = s.id
  if (!done.value.includes(s.id)) done.value.push(s.id)
  await nextTick()
  card.value?.scrollIntoView({ block: 'start' })
}
function close() {
  stop()
  openId.value = ''
}
onKeyStroke('Escape', close)
const list = ref<HTMLElement>()
const toList = () => list.value?.scrollIntoView({ block: 'start', behavior: 'smooth' })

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
  <div class="quick" :class="{ open: current }">
    <details class="rescue">
      <summary>Cứu nguy · Chưa làm, chưa biết</summary>
      <div class="cols">
        <section v-for="col in rescue" :key="col.title">
          <h3>{{ col.title }}</h3>
          <ul>
            <li v-for="[en, vi] in col.items" :key="en">
              <strong lang="en">{{ en }}</strong> <span>{{ vi }}</span>
            </li>
          </ul>
        </section>
      </div>
    </details>

    <article v-if="current" ref="card" class="card" aria-live="polite">
      <div class="head">
        <h2 lang="en">{{ current.q }}</h2>
        <button class="x" aria-label="Đóng câu trả lời" @click="close">✕</button>
      </div>
      <p v-if="tr" class="vi">{{ tr.q }}</p>
      <p v-if="showVi" class="vi">💡 {{ current.vi }}</p>
      <ul class="say">
        <li v-for="(line, i) in current.say" :key="line">
          <span lang="en">{{ line }}</span>
          <small v-if="tr">{{ tr.say[i] }}</small>
        </li>
      </ul>
      <p v-if="current.end" class="end">
        <span lang="en">{{ current.end }}</span>
        <small v-if="tr">{{ tr.end }}</small>
      </p>
      <dl v-if="tr" class="words">
        <div v-for="[en, meaning] in tr.words" :key="en">
          <dt lang="en">{{ en }}</dt>
          <dd>{{ meaning }}</dd>
        </div>
      </dl>
      <div class="tools">
        <button v-if="canSpeak" @click="listen(current.say.join(' ') + ' ' + (current.end ?? ''))">
          {{ speaking ? 'Dừng đọc' : '🔊 Nghe đọc' }}
        </button>
        <button v-if="current.code" @click="copy(current.code!)">{{ copied ? 'Đã chép' : 'Chép code' }}</button>
      </div>
      <pre v-if="current.code"><code>{{ current.code }}</code></pre>
    </article>

    <div ref="list" class="list">
    <div class="tabs" role="group" aria-label="Nhóm câu hỏi">
      <button v-for="g in layout" :key="g.id" :aria-pressed="active.id === g.id" @click="tab = g.id">
        {{ g.title }}
      </button>
    </div>
    <div class="opts">
      <button :aria-pressed="onlyHot" @click="onlyHot = !onlyHot">★ Chỉ câu hay hỏi</button>
      <button :aria-pressed="showVi" @click="showVi = !showVi">Dịch tiếng Việt</button>
      <button v-if="done.length" @click="done = []">Xóa dấu đã hỏi</button>
    </div>

    <section v-for="g in shown" :key="g.title">
      <h3>{{ g.title }}</h3>
      <div class="chips">
        <button
          v-for="s in g.items"
          :key="s.id"
          :title="s.q"
          :aria-pressed="openId === s.id"
          :class="{ done: done.includes(s.id) }"
          @click="open(s)"
        >
          <span v-if="s.hot && !onlyHot" aria-label="hay hỏi">★</span> {{ s.tag }}
        </button>
      </div>
    </section>
    </div>
    <button v-if="current" class="jump" @click="toList">☰ Câu khác</button>
  </div>
  </div>
</template>

<style scoped>
.wrap { container-type: inline-size; }
.quick, .list { display: flex; flex-direction: column; gap: 10px; }
.list { scroll-margin-top: calc(var(--top-h) + 8px); }
.jump {
  position: fixed;
  right: 14px;
  bottom: 14px;
  z-index: 5;
  background: var(--primary);
  border-color: var(--primary);
  color: var(--on-primary);
  box-shadow: 0 4px 14px var(--overlay);
}
.jump:hover { color: var(--on-primary); }
/* Đủ rộng: danh sách bên trái, câu trả lời đứng yên bên phải */
@container (min-width: 820px) {
  .quick.open { display: grid; grid-template-columns: 300px minmax(0, 1fr); align-items: start; }
  .quick.open .rescue { grid-column: 1 / -1; }
  .quick.open .list { grid-column: 1; grid-row: 2; }
  .quick.open .card {
    grid-column: 2;
    grid-row: 2;
    position: sticky;
    top: calc(var(--top-h) + 8px);
    max-height: calc(100vh - var(--top-h) - 20px);
    overflow-y: auto;
  }
  .jump { display: none; }
}
ul, h2, h3, p { margin: 0; }
button {
  font: 600 14px var(--font-sans);
  color: var(--text);
  background: var(--card);
  border: 1px solid var(--line);
  border-radius: 8px;
  min-height: 36px;
  padding: 5px 11px;
  cursor: pointer;
}
button:hover { border-color: var(--primary); color: var(--primary); }
button[aria-pressed='true'] { background: var(--primary); border-color: var(--primary); color: var(--on-primary); }
.rescue { border: 1px solid var(--line); border-radius: 8px; padding: 8px 12px; background: var(--code-chip); }
.rescue summary { cursor: pointer; font-weight: 600; color: var(--primary); }
.rescue .cols { display: grid; gap: 12px 20px; padding-top: 8px; }
.rescue section + section { border-top: 2px solid var(--line); padding-top: 10px; }
.rescue ul { list-style: none; padding: 0; display: grid; gap: 8px; }
.rescue strong, .rescue span { display: block; }
.rescue span, .vi { color: var(--secondary); font-size: 13px; }
@container (min-width: 480px) {
  .rescue .cols { grid-template-columns: repeat(2, minmax(0, 1fr)); align-items: start; }
  .rescue section + section { border-top: 0; border-left: 2px solid var(--line); padding: 0 0 0 20px; }
}
.card {
  border: 2px solid var(--primary);
  border-radius: 12px;
  background: var(--card);
  padding: 10px var(--space) 14px;
  scroll-margin-top: calc(var(--top-h) + 8px);
}
.head { display: flex; gap: 8px; align-items: flex-start; justify-content: space-between; }
h2 { font-size: 17px; line-height: 1.35; color: var(--primary); }
.x { flex: none; min-width: 36px; }
.say { margin: 10px 0 0; padding-left: 20px; font-size: 19px; line-height: 1.55; }
.say li { margin-bottom: 5px; }
.end { margin-top: 8px; padding: 8px 12px; border-left: 4px solid var(--success); background: var(--code-chip); font-size: 19px; font-weight: 600; }
.say small, .end small { display: block; font: 400 14px/1.45 var(--font-sans); color: var(--secondary); }
.words { display: flex; flex-wrap: wrap; gap: 6px; margin: 10px 0 0; }
.words div { padding: 4px 10px; border-left: 3px solid var(--tk-tag); background: var(--code-chip); }
.words dt { font-weight: 700; color: var(--tk-tag); }
.words dd { margin: 0; font-size: 13px; color: var(--secondary); }
.tabs { display: grid; grid-template-columns: repeat(auto-fit, minmax(108px, 1fr)); gap: 4px; }
.tools, .opts, .chips { display: flex; flex-wrap: wrap; gap: 6px; }
.tools { margin-top: 10px; }
pre { margin: 10px 0 0; padding: 10px; overflow-x: auto; border-radius: 8px; background: var(--code-bg); font: 13px/1.5 var(--font-mono); }
h3 { font-size: 13px; color: var(--secondary); margin-bottom: 5px; }
.chips button span { color: var(--warning); }
.chips button[aria-pressed='true'] span { color: inherit; }
.chips button.done:not([aria-pressed='true']) { opacity: 0.5; }
</style>
