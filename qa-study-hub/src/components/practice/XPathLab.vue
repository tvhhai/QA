<script setup lang="ts">
// Phòng thử XPath: cây DOM thật + chạy XPath 1.0 của trình duyệt, tô kết quả, tách từng bước, viết đầy đủ, nhận xét và gợi ý Playwright.
import { computed, ref, shallowRef, watch } from 'vue'
import PracticePanel from './PracticePanel.vue'
import { highlightXPath as hl } from '@/lib/xpathHighlight'
import { LABS, splitSteps, expandPath, prefixOf, nodeLabel, showWs, lint, suggestPlaywright, type LabPreset } from '@/lib/xpathLab'

const mirror = ref<HTMLPreElement | null>(null)
function syncScroll(e: Event) { if (mirror.value) mirror.value.scrollLeft = (e.target as HTMLInputElement).scrollLeft }
const props = defineProps<{ preset: string; title: string }>()
const lab = computed<LabPreset>(() => LABS[props.preset] ?? LABS.dom)

const html = ref(lab.value.html)
const expr = ref(lab.value.start ?? lab.value.chips[0] ?? '//*')
const showText = ref(!!lab.value.showText)
const showRel = ref(!!lab.value.relations)
const editHtml = ref(false)
const doc = shallowRef<Document>(parse(html.value))
const ctx = shallowRef<Node>(doc.value)

function parse(src: string): Document { return new DOMParser().parseFromString(src, 'text/html') }
function pick(d: Document, path: string | undefined, from: Node = d): Node {
  if (!path) return d
  try { return d.evaluate(path, from, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue ?? d } catch { return d }
}
function reset() {
  html.value = lab.value.html
  doc.value = parse(html.value)
  ctx.value = pick(doc.value, lab.value.context)
  expr.value = lab.value.start ?? lab.value.chips[0] ?? '//*'
  task.value = -1
  verdict.value = null
}
watch(html, (v) => { doc.value = parse(v); ctx.value = pick(doc.value, lab.value.context) })
ctx.value = pick(doc.value, lab.value.context)

/* ── Chạy XPath ── */
type Run =
  | { kind: 'nodes'; nodes: Node[] }
  | { kind: 'value'; type: 'number' | 'string' | 'boolean'; value: string }
  | { kind: 'error'; message: string }

function run(d: Document, e: string, from: Node): Run {
  if (!e.trim()) return { kind: 'error', message: 'Nhập một biểu thức XPath.' }
  try {
    const any = d.evaluate(e, from, null, XPathResult.ANY_TYPE, null)
    if (any.resultType === XPathResult.NUMBER_TYPE) return { kind: 'value', type: 'number', value: String(any.numberValue) }
    if (any.resultType === XPathResult.STRING_TYPE) return { kind: 'value', type: 'string', value: any.stringValue }
    if (any.resultType === XPathResult.BOOLEAN_TYPE) return { kind: 'value', type: 'boolean', value: String(any.booleanValue) }
    const snap = d.evaluate(e, from, null, XPathResult.ORDERED_NODE_SNAPSHOT_TYPE, null)
    const nodes: Node[] = []
    for (let i = 0; i < snap.snapshotLength; i++) nodes.push(snap.snapshotItem(i)!)
    return { kind: 'nodes', nodes }
  } catch (err) {
    const msg = err instanceof Error ? err.message.replace(/^.*?:\s*/, '') : String(err)
    return { kind: 'error', message: 'Biểu thức không hợp lệ: ' + msg }
  }
}

const result = computed(() => run(doc.value, expr.value, ctx.value))
const matched = computed(() => {
  const m = new Map<Node, number>()
  if (result.value.kind === 'nodes') result.value.nodes.forEach((n, i) => m.set(n, i + 1))
  return m
})
watch(result, (r) => {
  if (r.kind === 'nodes' && r.nodes.some((n) => n.nodeType === Node.TEXT_NODE || n.nodeType === Node.COMMENT_NODE)) showText.value = true
})

/* ── Cây DOM dạng hàng ── */
interface Row { node: Node; depth: number; kind: 'el' | 'text' | 'comment'; attrs: Attr[]; inline: string }
const rows = computed<Row[]>(() => {
  const out: Row[] = []
  const walk = (n: Node, depth: number) => {
    for (const c of Array.from(n.childNodes)) {
      if (c.nodeType === Node.ELEMENT_NODE) {
        const el = c as Element
        const direct = Array.from(el.childNodes).filter((x) => x.nodeType === Node.TEXT_NODE).map((x) => x.nodeValue || '').join('').replace(/\s+/g, ' ').trim()
        out.push({ node: el, depth, kind: 'el', attrs: Array.from(el.attributes), inline: direct })
        walk(el, depth + 1)
      } else if (showText.value && c.nodeType === Node.TEXT_NODE) {
        out.push({ node: c, depth, kind: 'text', attrs: [], inline: c.nodeValue || '' })
      } else if (showText.value && c.nodeType === Node.COMMENT_NODE) {
        out.push({ node: c, depth, kind: 'comment', attrs: [], inline: (c.nodeValue || '').trim() })
      }
    }
  }
  const root = doc.value.documentElement
  out.push({ node: root, depth: 0, kind: 'el', attrs: Array.from(root.attributes), inline: '' })
  out.push({ node: doc.value.body, depth: 1, kind: 'el', attrs: Array.from(doc.value.body.attributes), inline: '' })
  walk(doc.value.body, 2)
  return out
})

/* ── Quan hệ với node đang đứng ── */
const REL: [string, string][] = [
  ['parent', 'cha'], ['ancestor', 'tổ tiên'], ['child', 'con'], ['descendant', 'cháu'],
  ['preceding-sibling', 'anh trước'], ['following-sibling', 'em sau'], ['preceding', 'phía trước'], ['following', 'phía sau'],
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

function setCtx(n: Node) { ctx.value = ctx.value === n ? doc.value : n }
const ctxIsDoc = computed(() => ctx.value === doc.value)

/* ── Phân tích ── */
const steps = computed(() => splitSteps(expr.value))
const breakdown = computed(() => {
  const s = steps.value
  if (!s || s.length < 2) return []
  return s.map((st, i) => {
    const r = run(doc.value, prefixOf(s, i), ctx.value)
    return { step: st.sep + st.text, count: r.kind === 'nodes' ? r.nodes.length : null }
  })
})
const full = computed(() => {
  const s = steps.value
  if (!s) return ''
  const f = expandPath(s)
  return f === expr.value.trim() ? '' : f
})
const tips = computed(() => lint(expr.value, ctxIsDoc.value, result.value.kind === 'nodes' ? result.value.nodes.length : null))
const pw = computed(() => {
  const r = result.value
  if (r.kind !== 'nodes' || r.nodes.length !== 1 || r.nodes[0].nodeType !== Node.ELEMENT_NODE) return []
  return suggestPlaywright(r.nodes[0] as Element)
})

/* ── Thử thách ── */
const task = ref(-1)
const verdict = ref<{ ok: boolean; text: string } | null>(null)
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
  if (want.kind !== 'nodes') return
  if (got.kind !== 'nodes') { verdict.value = { ok: false, text: 'Kết quả cần là một tập node.' }; return }
  const same = got.nodes.length === want.nodes.length && got.nodes.every((n, i) => n === want.nodes[i])
  const extra = got.nodes.filter((n) => !want.nodes.includes(n)).length
  const miss = want.nodes.filter((n) => !got.nodes.includes(n)).length
  verdict.value = same
    ? { ok: true, text: `Đúng: chọn đúng ${want.nodes.length} node cần lấy.` }
    : { ok: false, text: `Chưa đúng: ${miss ? `thiếu ${miss} node` : ''}${miss && extra ? ', ' : ''}${extra ? `thừa ${extra} node` : ''}. Cần ${want.nodes.length} node: ${want.nodes.map(nodeLabel).join(', ')}.` }
}
function reveal() { expr.value = lab.value.tasks![task.value].answer; check() }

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

    <div class="xpwrap">
      <pre ref="mirror" class="mirror" aria-hidden="true" v-html="hl(expr) + ' '"></pre>
      <input v-model="expr" class="xp" spellcheck="false" autocomplete="off" aria-label="Biểu thức XPath" placeholder="Gõ XPath, ví dụ //input[@name = &quot;username&quot;]" @input="syncScroll" @scroll="syncScroll" @keyup="syncScroll" @click="syncScroll" />
    </div>

    <div class="chips">
      <button v-for="c in lab.chips" :key="c" type="button" class="chip" :class="{ on: c === expr }" @click="expr = c" v-html="hl(c)"></button>
    </div>

    <div class="toggles">
      <label><input v-model="showText" type="checkbox" /> Hiện text node và comment</label>
      <label><input v-model="showRel" type="checkbox" /> Tô quan hệ với node đang đứng</label>
      <label><input v-model="editHtml" type="checkbox" /> Sửa HTML</label>
    </div>
    <textarea v-if="editHtml" v-model.lazy="html" class="src" rows="8" spellcheck="false" aria-label="HTML của lab"></textarea>

    <div class="grid">
      <div class="tree" role="tree" aria-label="Cây DOM">
        <div class="row doc" :class="{ ctxrow: ctxIsDoc, hit: result.kind === 'nodes' && matched.has(doc) }" @click="ctx = doc">document (gốc, viết là /)</div>
        <div
          v-for="(r, i) in rows" :key="i" class="row" role="treeitem"
          :class="[r.kind, { hit: elHit(r), ctxrow: r.node === ctx }]"
          :style="{ paddingLeft: 8 + r.depth * 16 + 'px' }"
          @click="r.kind === 'el' && setCtx(r.node)"
        >
          <template v-if="r.kind === 'el'">
            <span class="tag">&lt;{{ (r.node as Element).localName }}</span><span v-for="a in r.attrs" :key="a.name" class="attr" :class="{ hitattr: attrHit(a) }">{{ a.name }}="{{ a.value }}"<sup v-if="attrHit(a)">{{ attrHit(a) }}</sup></span><span class="tag">&gt;</span>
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
          Kết quả là <b>{{ result.type === 'number' ? 'số' : result.type === 'string' ? 'chuỗi' : 'true/false' }}</b>:
          <output>{{ result.type === 'string' ? `"${showWs(result.value)}"` : result.value }}</output>
          <small>Không phải tập node nên không tô trên cây. Số đặt trong [ ] được hiểu là vị trí.</small>
        </div>
        <div v-else>
          <div class="count"><output>{{ result.nodes.length }}</output> node khớp</div>
          <ol class="list">
            <li v-for="(n, i) in result.nodes.slice(0, 12)" :key="i"><code>{{ nodeLabel(n) }}</code></li>
            <li v-if="result.nodes.length > 12" class="more">… và {{ result.nodes.length - 12 }} node nữa</li>
          </ol>
        </div>

        <div v-if="breakdown.length" class="box">
          <div class="h">Chạy từng bước</div>
          <div v-for="(b, i) in breakdown" :key="i" class="stp">
            <code v-html="hl(b.step)"></code><span>{{ b.count === null ? '—' : b.count + ' node' }}</span>
          </div>
        </div>

        <div v-if="full" class="box">
          <div class="h">Viết đầy đủ</div>
          <code class="full" v-html="hl(full)"></code>
        </div>

        <div v-if="tips.length" class="box">
          <div class="h">Nhận xét</div>
          <ul class="tips"><li v-for="t in tips" :key="t">{{ t }}</li></ul>
        </div>

        <div v-if="pw.length" class="box">
          <div class="h">Cách viết Playwright thay thế (Java)</div>
          <div v-for="p in pw" :key="p.code" class="pw">
            <code>{{ p.code }}</code>
            <small>{{ p.note }} · <b :class="p.count === 1 ? 'ok' : 'bad'">{{ p.count === 1 ? 'khớp duy nhất' : `khớp ${p.count} phần tử` }}</b></small>
          </div>
          <small class="muted">Gợi ý tính theo luật vai trò ngầm định của HTML, nên kiểm lại bằng Playwright Inspector (codegen) trên trang thật.</small>
        </div>
      </div>
    </div>

    <div v-if="lab.tasks?.length" class="tasks">
      <div class="h">Thử thách</div>
      <div class="tlist">
        <button v-for="(t, i) in lab.tasks" :key="i" type="button" :title="t.q" :class="{ on: i === task }" @click="openTask(i)">Câu {{ i + 1 }}</button>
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
.ctxbar { display: flex; flex-wrap: wrap; align-items: center; gap: 6px 10px; font-size: 14px; margin-bottom: 10px; }
.ctxbar small { color: var(--secondary); }
.ctx { background: var(--primary-soft); color: var(--primary); padding: 2px 8px; border-radius: 4px; }
.mini { padding: 2px 8px !important; font-size: 13px !important; }
.xpwrap { position: relative; }
.xp, .mirror { width: 100%; box-sizing: border-box; font: 15px/1.5 var(--font-mono); font-feature-settings: "liga" 0, "calt" 0; padding: 10px 12px; border: 1px solid var(--line); border-radius: 6px; margin: 0; letter-spacing: 0; }
.mirror { position: absolute; inset: 0; background: var(--code-chip); white-space: pre; overflow: hidden; pointer-events: none; }
.xp { position: relative; background: transparent; color: transparent; caret-color: var(--text); }
.xp::placeholder { color: var(--secondary); }
.xp::selection { color: transparent; background: color-mix(in srgb, var(--primary) 30%, transparent); }
.xp:focus { outline: 2px solid var(--primary); outline-offset: -1px; }
.chips { display: flex; flex-wrap: wrap; gap: 6px; margin: 10px 0; }
.chip { font: 12.5px var(--font-mono) !important; padding: 4px 8px !important; color: var(--text) !important; background: var(--code-chip) !important; }
.chip, .tree { font-feature-settings: "liga" 0, "calt" 0 !important; }
.chip.on, .tlist .on { border-color: var(--primary) !important; color: var(--primary) !important; background: var(--primary-soft) !important; }
.toggles { display: flex; flex-wrap: wrap; gap: 6px 18px; font-size: 14px; color: var(--secondary); margin-bottom: 10px; }
.toggles label { display: flex; gap: 6px; align-items: center; cursor: pointer; }
.toggles input { accent-color: var(--primary); }
.src { width: 100%; box-sizing: border-box; font: 13px/1.5 var(--font-mono); background: var(--bg); color: inherit; border: 1px solid var(--line); border-radius: 6px; padding: 10px; margin-bottom: 10px; }
.grid { display: grid; grid-template-columns: minmax(0, 1.15fr) minmax(0, 1fr); gap: 14px; }
.tree { background: var(--code-bg); border: 1px solid var(--line); border-radius: 6px; padding: 8px 0; font: 13px/1.5 var(--font-mono); overflow-x: auto; max-height: 460px; overflow-y: auto; }
.row { position: relative; padding: 2px 8px; white-space: nowrap; border-left: 3px solid transparent; }
.row.el { cursor: pointer; }
.row.el:hover { background: var(--bg); }
.row.doc { color: var(--secondary); font-style: italic; cursor: pointer; }
.tag { color: var(--primary); }
.attr { color: var(--secondary); margin-left: 1ch; }
.inl { margin-left: 6px; color: var(--text); opacity: .75; }
.txt { color: var(--success); }
.cmt { color: var(--secondary); font-style: italic; }
.hit { background: color-mix(in srgb, var(--success) 18%, transparent); border-left-color: var(--success); }
.hitattr { background: color-mix(in srgb, var(--success) 30%, transparent); color: var(--text); border-radius: 3px; }
.ctxrow { outline: 2px dashed var(--primary); outline-offset: -2px; }
.badge { display: inline-block; margin-left: 8px; min-width: 18px; text-align: center; font-size: 11px; background: var(--success); color: var(--card); border-radius: 9px; padding: 0 5px; }
sup { color: var(--success); font-weight: 700; }
.rel { margin-left: 8px; font-size: 11px; color: var(--primary); border: 1px solid var(--primary); border-radius: 9px; padding: 0 6px; font-family: inherit; }
.side { display: grid; gap: 10px; align-content: start; font-size: 14px; min-width: 0; }
.count { font-size: 15px; }
.count output, .val output { font-size: 18px; margin-right: 4px; }
.val small { display: block; color: var(--secondary); margin-top: 4px; }
.err { color: var(--danger); border-left: 3px solid var(--danger); padding: 8px 10px; background: var(--bg); }
.list { margin: 6px 0 0; padding-left: 22px; max-height: 180px; overflow: auto; }
.list code { font-size: 12.5px !important; word-break: break-all; }
.more { color: var(--secondary); list-style: none; }
.box { border-top: 1px solid var(--line); padding-top: 8px; }
.h { font-weight: 600; font-size: 13px; color: var(--secondary); text-transform: uppercase; letter-spacing: .03em; margin-bottom: 6px; }
.stp { display: flex; justify-content: space-between; gap: 10px; padding: 2px 0; }
.stp code { font-size: 12.5px !important; word-break: break-all; }
.stp span { white-space: nowrap; color: var(--primary); font-weight: 600; }
.full { display: block; font-size: 12.5px !important; word-break: break-all; }
.tips { margin: 0; padding-left: 18px; }
.tips li { margin: 3px 0; }
.pw { margin-bottom: 8px; }
.pw code { display: block; font-size: 12.5px !important; word-break: break-all; }
.pw small { color: var(--secondary); }
.ok { color: var(--success); }
.bad { color: var(--danger); }
.muted { color: var(--secondary); font-size: 12.5px; }
.tasks { margin-top: 16px; border-top: 1px solid var(--line); padding-top: 12px; }
.tlist, .tact { display: flex; flex-wrap: wrap; gap: 6px; }
.q { margin: 10px 0; font-weight: 500; }
.good { border-left-color: var(--success) !important; }
.nope { border-left-color: var(--danger) !important; }
@media (max-width: 820px) { .grid { grid-template-columns: minmax(0, 1fr); } }
</style>
