import MarkdownIt from 'markdown-it'
import { createHighlighterCore, type HighlighterCore } from 'shiki/core'
import { createJavaScriptRegexEngine } from 'shiki/engine/javascript'
import { highlightXPath, looksXPath, looksXPathBlock } from './xpathHighlight.ts'
import type { Block, CalloutVariant, ExerciseBlock, Heading, Level, Meta, Section } from '@/types'

let highlighter: HighlighterCore | null = null
const LANGS = ['java', 'xml', 'bash', 'powershell', 'json', 'text']

export async function initHighlighter(): Promise<void> {
  if(highlighter)return
  // Chỉ nạp đúng ngôn ngữ/theme cần dùng (thay vì cả trăm ngôn ngữ) → bundle nhỏ.
  highlighter = await createHighlighterCore({
    themes: [import('@shikijs/themes/github-light'), import('@shikijs/themes/github-dark')],
    langs: [import('@shikijs/langs/java'), import('@shikijs/langs/xml'), import('@shikijs/langs/bash'), import('@shikijs/langs/powershell'), import('@shikijs/langs/json')],
    engine: createJavaScriptRegexEngine(),
  })
}

/** Tô màu code (Shiki). CSS đổi light/dark qua biến --shiki-*. */
export function highlightCode(code: string, lang = 'java'): string {
  const l = LANGS.includes(lang) ? lang : 'text'
  if (!highlighter) return `<pre class="shiki"><code>${esc(code)}</code></pre>`
  return highlighter.codeToHtml(code, { lang: l, themes: { light: 'github-light', dark: 'github-dark' }, defaultColor: false })
}

export const esc = (s: string): string =>
  s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;')

export function wrapCode(code: string, lang: string, label?: string): string {
  // XPath: tô bằng bộ tô riêng; HTML: mượn ngữ pháp XML của Shiki (đủ cho thẻ, thuộc tính, chuỗi)
  const isXPath = lang === 'xpath' || (lang === 'text' && looksXPathBlock(code))
  const body = isXPath
    ? `<pre class="xp-block"><code>${highlightXPath(code)}</code></pre>`
    : highlightCode(code, lang === 'html' ? 'xml' : lang)
  if (isXPath && !label) label = 'xpath'
  return (
    `<div class="code-block"><div class="code-head"><span class="code-lang">${esc(label || lang || 'text')}</span>` +
    `<button type="button" class="copy-btn" data-copy title="Sao chép"><i class="pi pi-copy"></i><span>Sao chép</span></button></div>` +
    body +
    `</div>`
  )
}

const md = new MarkdownIt({ html: false, linkify: true, breaks: false })
md.renderer.rules.fence = (tokens, idx) => {
  const t = tokens[idx]
  const lang = (t.info || '').trim().split(/\s+/)[0] || 'text'
  if (lang === 'output') {
    // khối "Kết quả": output thật khi chạy ví dụ (sinh bởi 02-java-basic/tools/lay-output)
    return `<div class="out-block"><div class="out-head"><i class="pi pi-play"></i><span>Kết quả từ chương trình ví dụ</span></div><pre>${esc(t.content.replace(/\n$/, ''))}</pre></div>`
  }
  return wrapCode(t.content.replace(/\n$/, ''), lang)
}
// code trong câu: XPath thì tô từng phần, còn lại giữ màu code chung
md.renderer.rules.code_inline = (tokens, idx) => {
  const c = tokens[idx].content
  return looksXPath(c) ? `<code class="xp">${highlightXPath(c)}</code>` : `<code>${esc(c)}</code>`
}
// bảng cuộn ngang được trên màn hình nhỏ
md.renderer.rules.table_open = () => '<div class="table-wrap"><table>'
md.renderer.rules.table_close = () => '</table></div>'

md.renderer.rules.td_open = (tokens,idx) => {
  let start=idx, column=0
  while(start>0 && tokens[start].type!=='tr_open') if(tokens[--start].type==='td_open')column++
  while(start>0 && tokens[start].type!=='thead_open')start--
  const label=tokens[start+3+column*3]?.content ?? ''
  return '<td data-label="'+esc(label)+'"><div>'
}
md.renderer.rules.td_close=()=>'</div></td>'
export const renderMd = (src: string): string => md.render(src)
export const renderInline = (src: string): string => md.renderInline(src)
export const plain = (html: string): string => html.replace(/<[^>]+>/g, ' ').replace(/&[a-z]+;/g, ' ').replace(/\s+/g, ' ').trim()

/* ------------------------------------------------------------------ *
 * Cú pháp mở rộng của file .md:
 *   --- front matter (key: value) ---
 *   ## Tiêu đề section          ### Tiêu đề con (vào mục lục)
 *   :::tip|note|warn|qa|danger|js [Tiêu đề]  ...  :::      (hộp lưu ý)
 *   ::diagram <key> | chú thích                              (biểu đồ G6)
 *   ::xpath-lab <preset> | tiêu đề                           (phòng thử XPath, xem lib/xpathLab.ts)
 *   :::exercise <id> | <tên> | easy|medium|hard  ... ---hint--- - gợi ý ... :::
 * ------------------------------------------------------------------ */
const CALLOUT_RE = /^:::(tip|note|warn|qa|danger|js)\s*(.*)$/
const DIAGRAM_RE = /^::diagram\s+(\S+)\s*(?:\|\s*(.*))?$/
const EXERCISE_RE = /^:::exercise\s+(.+)$/

export function parseFrontMatter(raw: string): { meta: Meta; body: string } {
  const m = raw.replace(/^\uFEFF/, '').replace(/\r\n/g, '\n').match(/^---\n([\s\S]*?)\n---\n?([\s\S]*)$/)
  if (!m) return { meta: {}, body: raw }
  const meta: Meta = {}
  for (const line of m[1].split('\n')) {
    const i = line.indexOf(':')
    if (i > 0) meta[line.slice(0, i).trim()] = line.slice(i + 1).trim()
  }
  return { meta, body: m[2] }
}

type Pending =
  | { kind: 'quiz'; title: string; lines: string[] }
  | { kind: 'callout'; variant: CalloutVariant; title: string; lines: string[] }
  | { kind: 'exercise'; id: string; title: string; level: Level; lines: string[] }

/** Tách phần thân markdown thành các khối (html, hộp lưu ý, biểu đồ, bài tập). Không tách theo ##. */
export function parseBlocks(body: string): Block[] {
  const blocks: Block[] = []
  let buf: string[] = []
  let inFence = false
  let block: Pending | null = null
  const flushMd = () => {
    const text = buf.join('\n').trim()
    if (text) blocks.push({ type: 'html', html: renderMd(text) })
    buf = []
  }
  for (const line of body.replace(/\r\n/g, '\n').split('\n')) {
    if (/^```/.test(line)) inFence = !inFence
    if (!inFence && !block) {
      let m: RegExpMatchArray | null
      if ((m = line.match(/^::(division|duration)\s+(.+)$/))) {
        flushMd()
        blocks.push({ type: m[1] === 'division' ? 'division' : 'duration', title: m[2] })
        continue
      }
      if ((m = line.match(/^:::quiz\s+(.+)$/))) {
        flushMd()
        block = { kind: 'quiz', title: m[1], lines: [] }
        continue
      }
      if ((m = line.match(/^::xpath-lab\s+(\S+)\s*(?:\|\s*(.*))?$/))) { flushMd(); blocks.push({ type: 'xpath-lab', key: m[1], title: m[2] || 'Thử XPath' }); continue }
      if ((m = line.match(DIAGRAM_RE))) { flushMd(); blocks.push({ type: 'diagram', key: m[1], caption: m[2] || '' }); continue }
      if ((m = line.match(CALLOUT_RE))) { flushMd(); block = { kind: 'callout', variant: m[1] as CalloutVariant, title: m[2], lines: [] }; continue }
      if ((m = line.match(EXERCISE_RE))) {
        flushMd()
        const [id, title, level] = m[1].split('|').map((s) => s.trim())
        block = { kind: 'exercise', id, title, level: (level || 'easy') as Level, lines: [] }
        continue
      }
    } else if (!inFence && block && line.trim() === ':::') {
      if (block.kind === 'quiz') {
        const options = block.lines.filter(line => line.trim()).map(line => {
          const match = line.match(/^- \[([ x])\] (.+?) \| (.+)$/)
          if (!match) throw new Error('Lựa chọn không hợp lệ: ' + line)
          return { correct: match[1] === 'x', label: renderInline(match[2]), feedback: renderInline(match[3]) }
        })
        if (options.length < 2 || options.filter(o => o.correct).length !== 1) {
          throw new Error('Câu hỏi cần ít nhất hai lựa chọn và một đáp án đúng: ' + block.title)
        }
        blocks.push({ type: 'quiz', title: block.title, options })
      } else if (block.kind === 'callout') {
        blocks.push({ type: 'callout', variant: block.variant, title: block.title, html: renderMd(block.lines.join('\n')) })
      } else {
        const [statement, hintPart = ''] = block.lines.join('\n').split(/^---hint---$/m)
        const hints = hintPart.split('\n').filter((l) => /^\s*-\s+/.test(l)).map((l) => renderInline(l.replace(/^\s*-\s+/, '')))
        blocks.push({ type: 'exercise', id: block.id, title: block.title, level: block.level, html: renderMd(statement.trim()), hints })
      }
      block = null
      continue
    }
    if (block) block.lines.push(line)
    else buf.push(line)
  }
  flushMd()
  return blocks
}

/** Gắn id cho các <h3> trong section để mục lục trỏ tới được. */
function indexHeadings(section: Section): Heading[] {
  const headings: Heading[] = []
  let practice = 0
  let heading = 0
  for (const b of section.blocks) {
    if (b.type === 'quiz' || b.type === 'division' || b.type === 'duration' || b.type === 'xpath-lab') {
      b.anchor = section.id + '-practice' + (++practice)
      headings.push({ id: b.anchor, title: b.title })
      continue
    }
    if (b.type !== 'html') continue
    b.html = b.html.replace(/<h3>([\s\S]*?)<\/h3>/g, (_all, inner: string) => {
      const id = `${section.id}-h${++heading}`
      headings.push({ id, title: plain(inner) })
      return `<h3 id="${id}" class="anchor-h">${inner}</h3>`
    })
  }
  return headings
}

/** Tách một file tài liệu thành front matter + danh sách section (mỗi ## là một section). */
export function parseDoc(raw: string): { meta: Meta; intro: Block[]; sections: Section[] } {
  const { meta, body } = parseFrontMatter(raw)
  const parts: { id:string; title: string; lines: string[] }[] = []
  const introLines: string[] = []
  let inFence = false
  for (const line of body.replace(/\r\n/g, '\n').split('\n')) {
    if (/^```/.test(line)) inFence = !inFence
    const h = !inFence && line.match(/^## (.+)$/)
    if (h) {
      const heading = h[1].match(/^(.+) \{#([a-zA-Z0-9_-]+)\}$/)
      if (!heading) throw new Error('Missing stable section ID: ' + h[1])
      parts.push({ id: heading[2], title: heading[1].trim(), lines: [] })
      continue
    }
    if (parts.length) parts[parts.length - 1].lines.push(line)
    else introLines.push(line) // đoạn mở đầu trước ## đầu tiên → đoạn dẫn dưới tiêu đề
  }
  const sections: Section[] = parts.map((p) => {
    const s: Section = { id: p.id, title: p.title, blocks: parseBlocks(p.lines.join('\n')), text: '', exercises: [], headings: [] }
    s.headings = indexHeadings(s)
    s.text = plain(s.blocks.map((b) => ('html' in b ? b.html : 'title' in b ? b.title : '')).join(' '))
    s.exercises = s.blocks.filter((b): b is ExerciseBlock => b.type === 'exercise')
    return s
  })
  return { meta, intro: parseBlocks(introLines.join('\n')), sections }
}
