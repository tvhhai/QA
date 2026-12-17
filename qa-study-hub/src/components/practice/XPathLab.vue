<script setup lang="ts">
import XPathInput from './XPathInput.vue'
// Phòng thử XPath: cây DOM thật + chạy XPath 1.0 của trình duyệt, tô kết quả, tách từng bước, viết đầy đủ, nhận xét và gợi ý Playwright.
import { computed, ref, shallowRef, watch } from 'vue'
import { evaluateXPath as run } from '@/lib/evaluateXPath'
import PracticePanel from './PracticePanel.vue'
import { highlightXPath as hl } from '@/lib/xpathHighlight'
import {
  LABS,
  splitSteps,
  expandPath,
  prefixOf,
  nodeLabel,
  showWs,
  lint,
  suggestPlaywright,
  type LabPreset,
} from '@/lib/xpathLab'

const props = defineProps<{ preset: string; title: string }>()
const lab = computed<LabPreset>(() => LABS[props.preset] ?? LABS.dom)

const html = ref(lab.value.html)
const expr = ref(lab.value.start ?? lab.value.chips[0] ?? '//*')
const showText = ref(!!lab.value.showText)
const showRel = ref(!!lab.value.relations)
const editHtml = ref(false)
const doc = shallowRef<Document>(parse(html.value))
const ctx = shallowRef<Node>(doc.value)

function parse(src: string): Document {
  return new DOMParser().parseFromString(src, 'text/html')
}
function pick(d: Document, path: string | undefined, from: Node = d): Node {
  if (!path) return d
  try {
    return d.evaluate(path, from, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue ?? d
  } catch {
    return d
  }
}
function reset() {
  html.value = lab.value.html
  doc.value = parse(html.value)
  ctx.value = pick(doc.value, lab.value.context)
  expr.value = lab.value.start ?? lab.value.chips[0] ?? '//*'
  task.value = -1
  verdict.value = null
}
watch(html, (v) => {
  doc.value = parse(v)
  ctx.value = pick(doc.value, lab.value.context)
})
ctx.value = pick(doc.value, lab.value.context)

/* ── Chạy XPath ── */
const result = computed(() => run(doc.value, expr.value, ctx.value))
const preview = ref<number>()
watch(
  [expr, ctx, html],
  () => {
    preview.value = undefined
  },
  { flush: 'sync' },
)
const matched = computed(() => {
  const m = new Map<Node, number>()
  const selected = preview.value === undefined ? result.value : breakdown.value[preview.value]?.result
  if (selected?.kind === 'nodes') selected.nodes.forEach((n, i) => m.set(n, i + 1))
  return m
})
watch(result, (r) => {
  if (
    r.kind === 'nodes' &&
    r.nodes.some((n) => n.nodeType === Node.TEXT_NODE || n.nodeType === Node.COMMENT_NODE)
  )
    showText.value = true
})

/* ── Cây DOM dạng hàng ── */
import { buildRows, type Row } from '@/features/xpath/tree'
const rows = computed(() => buildRows(doc.value, showText.value))
/* ── Quan hệ với node đang đứng ── */
const REL: [string, string][] = [
  ['parent', 'cha'],
  ['ancestor', 'tổ tiên'],
  ['child', 'con'],
  ['descendant', 'con cháu'],
  ['preceding-sibling', 'anh trước'],
  ['following-sibling', 'em sau'],
  ['preceding', 'phía trước'],
  ['following', 'phía sau'],
]
const relations = computed(() => {
  const m = new Map<Node, string>()
  if (!showRel.value || ctx.value === doc.value) return m
  m.set(ctx.value, 'đang đứng')
  for (const [axis, label] of REL) {
    const r = run(doc.value, `${axis}::node()`, ctx.value)
    if (r.kind === 'nodes') for (const n of r.nodes) if (!m.has(n)) m.set(n, label)
  }
  return m
})

function setCtx(n: Node) {
  ctx.value = ctx.value === n ? doc.value : n
}
const ctxIsDoc = computed(() => ctx.value === doc.value)

/* ── Phân tích ── */
const steps = computed(() => splitSteps(expr.value))
const breakdown = computed(() => {
  const s = steps.value
  if (!s || s.length < 2) return []
  return s.map((st, i) => {
    const r = run(doc.value, prefixOf(s, i), ctx.value)
    return { result: r, step: st.sep + st.text, count: r.kind === 'nodes' ? r.nodes.length : null }
  })
})
const full = computed(() => {
  const s = steps.value
  if (!s) return ''
  const f = expandPath(s)
  return f === expr.value.trim() ? '' : f
})
const tips = computed(() =>
  lint(expr.value, ctxIsDoc.value, result.value.kind === 'nodes' ? result.value.nodes.length : null),
)
const pw = computed(() => {
  const r = result.value
  if (r.kind !== 'nodes' || r.nodes.length !== 1 || r.nodes[0].nodeType !== Node.ELEMENT_NODE) return []
  return suggestPlaywright(r.nodes[0] as Element)
})

/* ── Thử thách ── */
const task = ref(-1)
const verdict = ref<{ ok: boolean; text: string } | null>(null)
watch(
  [expr, ctx, html],
  () => {
    verdict.value = null
  },
  { flush: 'sync' },
)
function openTask(i: number) {
  task.value = i
  verdict.value = null
  const t = lab.value.tasks![i]
  ctx.value = pick(doc.value, t.context)
  expr.value = ''
}
function check() {
  const t = lab.value.tasks![task.value]
  const from = pick(doc.value, t.context)
  const want = run(doc.value, t.answer, from)
  const got = result.value
  if (want.kind !== 'nodes' || !want.nodes.length) {
    verdict.value = { ok: false, text: 'HTML thiếu phần tử đích. Đặt lại ví dụ trước khi thử tiếp.' }
    return
  }
  if (got.kind !== 'nodes') {
    verdict.value = { ok: false, text: 'Kết quả cần là một tập node.' }
    return
  }
  const same = got.nodes.length === want.nodes.length && got.nodes.every((n, i) => n === want.nodes[i])
  const extra = got.nodes.filter((n) => !want.nodes.includes(n)).length
  const miss = want.nodes.filter((n) => !got.nodes.includes(n)).length
  verdict.value = same
    ? { ok: true, text: `Đúng: chọn đúng ${want.nodes.length} node cần lấy.` }
    : {
        ok: false,
        text: `Chưa đúng: ${miss ? `thiếu ${miss} node` : ''}${miss && extra ? ', ' : ''}${extra ? `thừa ${extra} node` : ''}. Cần ${want.nodes.length} node: ${want.nodes.map(nodeLabel).join(', ')}.`,
      }
}
function reveal() {
  expr.value = lab.value.tasks![task.value].answer
  check()
}

const attrHit = (a: Attr) => matched.value.get(a)
const elHit = (r: Row) => matched.value.get(r.node)
</script>

<template>
  <PracticePanel kind="Phòng thử XPath" :title="title">
    <template #actions><button type="button" @click="reset">Đặt lại</button></template>

    <div class="ctxbar">
      <span>Đang đứng ở:</span>
      <code class="ctx">{{ nodeLabel(ctx) }}</code>
      <button v-if="!ctxIsDoc" type="button" class="mini" @click="ctx = doc">về document</button>
      <small>Bấm một thẻ trong cây để đứng ở đó (bấm lại để bỏ).</small>
    </div>

    <XPathInput v-model="expr" label="Biểu thức XPath" />

    <div class="chips">
      <button
        v-for="c in lab.chips"
        :key="c"
        type="button"
        class="chip"
        :class="{ on: c === expr }"
        @click="expr = c"
        v-html="hl(c)"
      ></button>
    </div>

    <div class="toggles">
      <label><input v-model="showText" type="checkbox" /> Hiện text node và comment</label>
      <label><input v-model="showRel" type="checkbox" /> Tô quan hệ với node đang đứng</label>
      <label><input v-model="editHtml" type="checkbox" /> Sửa HTML</label>
    </div>
    <textarea
      v-if="editHtml"
      v-model.lazy="html"
      class="src"
      rows="8"
      spellcheck="false"
      aria-label="HTML của lab"
    ></textarea>

    <div class="grid">
      <div v-if="preview !== undefined" class="preview">
        Cây đang hiện đến bước {{ preview + 1 }}.
        <button @click="preview = undefined">Xem kết quả cuối</button>
      </div>
      <div class="tree" role="group" aria-label="Cây DOM">
        <div
          class="row doc"
          role="button"
          tabindex="0"
          @keydown.enter.prevent="ctx = doc"
          @keydown.space.prevent="ctx = doc"
          :class="{ ctxrow: ctxIsDoc, hit: result.kind === 'nodes' && matched.has(doc) }"
          @click="ctx = doc"
        >
          document (gốc, viết là /)
        </div>
        <div
          v-for="(r, i) in rows"
          :key="i"
          class="row"
          :role="r.kind === 'el' ? 'button' : undefined"
          :tabindex="r.kind === 'el' ? 0 : undefined"
          :aria-pressed="r.kind === 'el' ? r.node === ctx : undefined"
          @keydown.enter.prevent="setCtx(r.node)"
          @keydown.space.prevent="setCtx(r.node)"
          :class="[r.kind, { hit: elHit(r), ctxrow: r.node === ctx }]"
          :style="{ paddingLeft: 8 + r.depth * 16 + 'px' }"
          @click="r.kind === 'el' && setCtx(r.node)"
        >
          <template v-if="r.kind === 'el'">
            <span class="tag">&lt;{{ (r.node as Element).localName }}</span
            ><span v-for="a in r.attrs" :key="a.name" class="attr" :class="{ hitattr: attrHit(a) }"
              >{{ a.name }}=<span class="tk-str">"{{ a.value }}"</span
              ><sup v-if="attrHit(a)">{{ attrHit(a) }}</sup></span
            ><span class="tag">&gt;</span>
            <span v-if="!showText && r.inline" class="inl">{{ r.inline }}</span>
          </template>
          <span v-else-if="r.kind === 'text'" class="txt">#text "{{ showWs(r.inline) }}"</span>
          <span v-else class="cmt">&lt;!-- {{ r.inline }} --&gt;</span>
          <span v-if="elHit(r)" class="badge">{{ elHit(r) }}</span>
          <span v-if="relations.get(r.node)" class="rel">{{ relations.get(r.node) }}</span>
        </div>
      </div>

      <div class="side" aria-live="polite">
        <div v-if="result.kind === 'error'" class="err">{{ result.message }}</div>
        <div v-else-if="result.kind === 'value'" class="val">
          Kết quả là
          <b>{{ result.type === 'number' ? 'số' : result.type === 'string' ? 'chuỗi' : 'true/false' }}</b>:
          <output>{{ result.type === 'string' ? `"${showWs(result.value)}"` : result.value }}</output>
          <small>Không phải tập node nên không tô trên cây. Số đặt trong [ ] được hiểu là vị trí.</small>
        </div>
        <div v-else>
          <div class="count">
            <output>{{ result.nodes.length }}</output> node khớp cuối cùng
          </div>
          <ol class="list">
            <li v-for="(n, i) in result.nodes.slice(0, 12)" :key="i">
              <code>{{ nodeLabel(n) }}</code>
            </li>
            <li v-if="result.nodes.length > 12" class="more">… và {{ result.nodes.length - 12 }} node nữa</li>
          </ol>
        </div>

        <div v-if="breakdown.length" class="box">
          <div class="h">Chọn bước để tô kết quả tới bước đó</div>
          <button
            v-for="(b, i) in breakdown"
            :key="i"
            class="stp"
            :disabled="b.count === null"
            :aria-pressed="preview === i"
            @click="preview = preview === i ? undefined : i"
          >
            <code v-html="hl(b.step)"></code><span>{{ b.count === null ? '—' : b.count + ' node' }}</span>
          </button>
        </div>

        <div v-if="full" class="box">
          <div class="h">Viết đầy đủ</div>
          <code class="full" v-html="hl(full)"></code>
        </div>

        <div v-if="tips.length" class="box">
          <div class="h">Nhận xét</div>
          <ul class="tips">
            <li v-for="t in tips" :key="t">{{ t }}</li>
          </ul>
        </div>

        <div v-if="pw.length" class="box">
          <div class="h">Cách viết Playwright thay thế (Java)</div>
          <div v-for="p in pw" :key="p.code" class="pw">
            <code>{{ p.code }}</code>
            <small
              >{{ p.note }} ·
              <b :class="p.count === 1 ? 'ok' : 'bad'">{{
                p.count === 1 ? 'khớp duy nhất' : `khớp ${p.count} phần tử`
              }}</b></small
            >
          </div>
          <small class="muted"
            >Gợi ý tính theo luật vai trò ngầm định của HTML, nên kiểm lại bằng Playwright Inspector (codegen)
            trên trang thật.</small
          >
        </div>
      </div>
    </div>

    <div v-if="lab.tasks?.length" class="tasks">
      <div class="h">Thử thách</div>
      <div class="tlist">
        <button
          v-for="(t, i) in lab.tasks"
          :key="i"
          type="button"
          :title="t.q"
          :class="{ on: i === task }"
          @click="openTask(i)"
        >
          Câu {{ i + 1 }}
        </button>
      </div>
      <template v-if="task >= 0">
        <p class="q">{{ lab.tasks[task].q }}</p>
        <div class="tact">
          <button type="button" @click="check">Kiểm</button>
          <button type="button" @click="reveal">Xem một đáp án</button>
        </div>
        <p v-if="verdict" class="feedback" :class="verdict.ok ? 'good' : 'nope'">{{ verdict.text }}</p>
        <small class="muted">Nhiều XPath khác nhau đều đúng, miễn chọn đúng cùng một tập node.</small>
      </template>
    </div>
  </PracticePanel>
</template>

<style scoped>
.ctxbar {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 6px 10px;
  font-size: 14px;
  margin-bottom: 10px;
}
.ctxbar small {
  color: var(--secondary);
}
.ctx {
  background: var(--primary-soft);
  color: var(--primary);
  padding: 2px 8px;
  border-radius: 4px;
}
.mini {
  padding: 2px 8px !important;
  font-size: 13px !important;
}
.chips {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin: 10px 0;
}
.chip {
  max-width: 100%;
  overflow-wrap: anywhere;
  text-align: left;
  font: 13px var(--font-mono) !important;
  padding: 4px 8px !important;
  color: var(--text) !important;
  background: var(--code-chip) !important;
}
.chip,
.tree {
  font-feature-settings:
    'liga' 0,
    'calt' 0 !important;
}
.chip.on,
.tlist .on {
  border-color: var(--primary) !important;
  color: var(--primary) !important;
  background: var(--primary-soft) !important;
}
.toggles {
  display: flex;
  flex-wrap: wrap;
  gap: 6px 18px;
  font-size: 14px;
  color: var(--secondary);
  margin-bottom: 10px;
}
.toggles label {
  display: flex;
  gap: 6px;
  align-items: center;
  cursor: pointer;
}
.toggles input {
  accent-color: var(--primary);
}
.src {
  width: 100%;
  box-sizing: border-box;
  font: 13px/1.5 var(--font-mono);
  background: var(--bg);
  color: inherit;
  border: 1px solid var(--line);
  border-radius: 6px;
  padding: 10px;
  margin-bottom: 10px;
}
.grid {
  display: grid;
  grid-template-columns: minmax(0, 1.15fr) minmax(0, 1fr);
  gap: 14px;
}
.tree {
  background: var(--code-bg);
  border: 1px solid var(--line);
  border-radius: 6px;
  padding: 8px 0;
  font: 13px/1.5 var(--font-mono);
  overflow-x: auto;
  max-height: 460px;
  overflow-y: auto;
}
.row {
  position: relative;
  padding: 2px 8px;
  white-space: nowrap;
  border-left: 3px solid transparent;
}
.row.el {
  cursor: pointer;
}
.row.el:hover {
  background: var(--bg);
}
.row.doc {
  color: var(--secondary);
  font-style: italic;
  cursor: pointer;
}
.tag {
  color: var(--tk-tag);
}
.attr {
  color: var(--tk-attr);
  margin-left: 1ch;
}
.inl {
  margin-left: 6px;
  color: var(--text);
  opacity: 0.75;
}
.txt {
  color: var(--success);
}
.cmt {
  color: var(--secondary);
  font-style: italic;
}
.hit {
  background: color-mix(in srgb, var(--success) 18%, transparent);
  border-left-color: var(--success);
}
.hitattr {
  background: color-mix(in srgb, var(--success) 30%, transparent);
  color: var(--text);
  border-radius: 3px;
}
.ctxrow {
  outline: 2px dashed var(--primary);
  outline-offset: -2px;
}
.badge {
  display: inline-block;
  margin-left: 8px;
  min-width: 18px;
  text-align: center;
  font-size: 11px;
  background: var(--success);
  color: var(--card);
  border-radius: 9px;
  padding: 0 5px;
}
sup {
  color: var(--success);
  font-weight: 700;
}
.rel {
  margin-left: 8px;
  font-size: 11px;
  color: var(--primary);
  border: 1px solid var(--primary);
  border-radius: 9px;
  padding: 0 6px;
  font-family: inherit;
}
.side {
  display: grid;
  gap: 10px;
  align-content: start;
  font-size: 14px;
  min-width: 0;
}
.count {
  font-size: 15px;
}
.count output,
.val output {
  font-size: 18px;
  margin-right: 4px;
}
.val small {
  display: block;
  color: var(--secondary);
  margin-top: 4px;
}
.err {
  color: var(--danger);
  border-left: 3px solid var(--danger);
  padding: 8px 10px;
  background: var(--bg);
}
.list {
  margin: 6px 0 0;
  padding-left: 22px;
  max-height: 180px;
  overflow: auto;
}
.list code {
  font-size: 12.5px !important;
  word-break: break-all;
}
.more {
  color: var(--secondary);
  list-style: none;
}
.box {
  border-top: 1px solid var(--line);
  padding-top: 8px;
}
.h {
  font-weight: 600;
  font-size: 13px;
  color: var(--secondary);
  margin-bottom: 6px;
}
.preview {
  grid-column: 1/-1;
  color: var(--primary);
}
.stp[aria-pressed='true'] {
  border-color: var(--primary);
  background: var(--primary-soft);
}
.stp {
  width: 100%;
  text-align: left;
  display: flex;
  justify-content: space-between;
  gap: 10px;
  padding: 2px 0;
}
.stp code {
  font-size: 12.5px !important;
  word-break: break-all;
}
.stp span {
  white-space: nowrap;
  color: var(--primary);
  font-weight: 600;
}
.full {
  display: block;
  font-size: 12.5px !important;
  word-break: break-all;
}
.tips {
  margin: 0;
  padding-left: 18px;
}
.tips li {
  margin: 3px 0;
}
.pw {
  margin-bottom: 8px;
}
.pw code {
  display: block;
  font-size: 12.5px !important;
  word-break: break-all;
}
.pw small {
  color: var(--secondary);
}
.ok {
  color: var(--success);
}
.bad {
  color: var(--danger);
}
.muted {
  color: var(--secondary);
  font-size: 12.5px;
}
.tasks {
  margin-top: 16px;
  border-top: 1px solid var(--line);
  padding-top: 12px;
}
.tlist,
.tact {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}
.q {
  margin: 10px 0;
  font-weight: 500;
}
.good {
  border-left-color: var(--success) !important;
}
.nope {
  border-left-color: var(--danger) !important;
}
@media (max-width: 820px) {
  .grid {
    grid-template-columns: minmax(0, 1fr);
  }
}
</style>
