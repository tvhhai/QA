import MarkdownIt from 'markdown-it'
import { createHighlighterCore } from 'shiki/core'
import { createJavaScriptRegexEngine } from 'shiki/engine/javascript'

let highlighter = null
const LANGS = ['java', 'xml', 'bash', 'powershell', 'json', 'text']

export async function initHighlighter() {
  // Chỉ nạp đúng ngôn ngữ/theme cần dùng (thay vì cả trăm ngôn ngữ) → bundle nhỏ.
  highlighter = await createHighlighterCore({
    themes: [import('@shikijs/themes/github-light'), import('@shikijs/themes/github-dark')],
    langs: [import('@shikijs/langs/java'), import('@shikijs/langs/xml'), import('@shikijs/langs/bash'), import('@shikijs/langs/powershell'), import('@shikijs/langs/json')],
    engine: createJavaScriptRegexEngine(),
  })
}

/** Tô màu code (Shiki). Dùng chung cho markdown và các tab xem file .java. CSS đổi light/dark qua biến --shiki-*. */
export function highlightCode(code, lang = 'java') {
  const l = LANGS.includes(lang) ? lang : 'text'
  return highlighter.codeToHtml(code, {
    lang: l,
    themes: { light: 'github-light', dark: 'github-dark' },
    defaultColor: false,
  })
}

const esc = (s) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;')

export function wrapCode(code, lang) {
  return (
    `<div class="code-block"><div class="code-head"><span class="code-lang">${esc(lang || 'text')}</span>` +
    `<button type="button" class="copy-btn" data-copy title="Sao chép"><i class="pi pi-copy"></i><span>Sao chép</span></button></div>` +
    highlightCode(code, lang) +
    `</div>`
  )
}

const md = new MarkdownIt({ html: false, linkify: true, breaks: false })
md.renderer.rules.fence = (tokens, idx) => {
  const t = tokens[idx]
  const lang = (t.info || '').trim().split(/\s+/)[0] || 'text'
  if (lang === 'output') {
    // khối "Kết quả": output thật khi chạy ví dụ (sinh bởi 02-java-basic/tools/lay-output)
    return `<div class="out-block"><div class="out-head"><i class="pi pi-play"></i><span>Kết quả khi chạy</span></div><pre>${esc(t.content.replace(/\n$/, ''))}</pre></div>`
  }
  return wrapCode(t.content.replace(/\n$/, ''), lang)
}
// bảng cuộn ngang được trên màn hình nhỏ
md.renderer.rules.table_open = () => '<div class="table-wrap"><table>'
md.renderer.rules.table_close = () => '</table></div>'

export const renderMd = (src) => md.render(src)
export const renderInline = (src) => md.renderInline(src)

/* ------------------------------------------------------------------ *
 * Cú pháp mở rộng của file chương (.md):
 *   --- front matter (id, title, icon, summary, time, cls, level) ---
 *   ## Tiêu đề section
 *   :::tip|note|warn|qa|danger [Tiêu đề]  ...  :::      (hộp lưu ý)
 *   ::diagram <key> | chú thích                           (biểu đồ G6)
 *   :::exercise <id> | <tên> | easy|medium|hard           (bài tập)
 *     đề bài...
 *     ---hint---
 *     - gợi ý 1
 *     - gợi ý 2
 *   :::
 * ------------------------------------------------------------------ */
const CALLOUT_RE = /^:::(tip|note|warn|qa|danger|js)\s*(.*)$/
const DIAGRAM_RE = /^::diagram\s+(\S+)\s*(?:\|\s*(.*))?$/
const EXERCISE_RE = /^:::exercise\s+(.+)$/

function parseFrontMatter(raw) {
  const m = raw.replace(/\r\n/g, '\n').match(/^---\n([\s\S]*?)\n---\n?([\s\S]*)$/)
  if (!m) return { meta: {}, body: raw }
  const meta = {}
  for (const line of m[1].split('\n')) {
    const i = line.indexOf(':')
    if (i > 0) meta[line.slice(0, i).trim()] = line.slice(i + 1).trim()
  }
  return { meta, body: m[2] }
}

export function parseChapter(raw) {
  const { meta, body } = parseFrontMatter(raw)
  const sections = []
  let section = null
  let buf = []
  let inFence = false
  let block = null // { kind: 'callout'|'exercise', ... , lines: [] }

  const flushMd = () => {
    const text = buf.join('\n').trim()
    if (text && section) section.blocks.push({ type: 'html', html: renderMd(text) })
    buf = []
  }

  for (const line of body.replace(/\r\n/g, '\n').split('\n')) {
    if (/^```/.test(line)) inFence = !inFence

    if (!inFence && !block) {
      const h = line.match(/^## (.+)$/)
      if (h) {
        flushMd()
        section = { id: `${meta.id}-s${sections.length + 1}`, title: h[1].trim(), blocks: [] }
        sections.push(section)
        continue
      }
      let m
      if ((m = line.match(DIAGRAM_RE))) {
        flushMd()
        section?.blocks.push({ type: 'diagram', key: m[1], caption: m[2] || '' })
        continue
      }
      if ((m = line.match(CALLOUT_RE))) {
        flushMd()
        block = { kind: 'callout', variant: m[1], title: m[2], lines: [] }
        continue
      }
      if ((m = line.match(EXERCISE_RE))) {
        flushMd()
        const [id, title, level] = m[1].split('|').map((s) => s.trim())
        block = { kind: 'exercise', id, title, level: level || 'easy', lines: [] }
        continue
      }
    } else if (!inFence && block && line.trim() === ':::') {
      if (block.kind === 'callout') {
        section?.blocks.push({
          type: 'callout',
          variant: block.variant,
          title: block.title,
          html: renderMd(block.lines.join('\n')),
        })
      } else {
        const text = block.lines.join('\n')
        const [statement, hintPart = ''] = text.split(/^---hint---$/m)
        const hints = hintPart
          .split('\n')
          .filter((l) => /^\s*-\s+/.test(l))
          .map((l) => renderInline(l.replace(/^\s*-\s+/, '')))
        section?.blocks.push({
          type: 'exercise',
          id: block.id,
          title: block.title,
          level: block.level,
          html: renderMd(statement.trim()),
          hints,
        })
      }
      block = null
      continue
    }

    if (block) block.lines.push(line)
    else buf.push(line)
  }
  flushMd()

  const plain = (s) => s.replace(/<[^>]+>/g, ' ').replace(/\s+/g, ' ')
  for (const s of sections) {
    s.text = plain(s.blocks.map((b) => b.html || '').join(' '))
    s.exercises = s.blocks.filter((b) => b.type === 'exercise')
  }
  return { meta, sections }
}
