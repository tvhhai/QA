import interview from './interview.json'
import { roadmapSearch } from './roadmap'
import { parseBlocks, parseDoc, parseFrontMatter, plain } from '@/lib/markdown'
import type { Chapter, CheatItem, DocPage, JavaKind, SearchHit } from '@/types'

// Mỗi chương / trang / mục cheatsheet = 1 file markdown. Parse lười vì cần Shiki khởi tạo xong trước.
const rawChapters = import.meta.glob<string>('./chapters/*.md', { query: '?raw', import: 'default', eager: true })
const rawPages = import.meta.glob<string>('./pages/*.md', { query: '?raw', import: 'default', eager: true })
const rawCheats = import.meta.glob<string>('./cheatsheet/*.md', { query: '?raw', import: 'default', eager: true })

// File Java thật của project ../02-java-basic: web hiển thị đúng code mà bạn sẽ mở trong IDE.
const stubFiles = import.meta.glob<string>('../../../02-java-basic/src/main/java/javabasic/ch*/*.java', { query: '?raw', import: 'default' })
const solutionFiles = import.meta.glob<string>('../../../02-java-basic/dap-an/ch*/*.java', { query: '?raw', import: 'default' })

let chapterCache: Chapter[] | null = null
let pageCache: DocPage[] | null = null
let cheatCache: CheatItem[] | null = null

const byFileName = <T>(rec: Record<string, T>) => Object.keys(rec).sort().map((k) => rec[k])

export function getChapters(): Chapter[] {
  if (chapterCache) return chapterCache
  chapterCache = byFileName(rawChapters)
    .map((raw) => parseDoc(raw))
    .map(({ meta, sections }) => ({
      id: meta.id, title: meta.title, short: meta.short, icon: meta.icon, summary: meta.summary,
      time: meta.time, cls: meta.cls, group: meta.group,
      order: Number(meta.order),
      sections,
      exerciseCount: sections.reduce((n, s) => n + s.exercises.length, 0),
      files: {
        stub: `src/main/java/javabasic/${meta.id}/${meta.cls}.java`,
        chay: `src/main/java/javabasic/${meta.id}/${meta.cls}Chay.java`,
        solution: `dap-an/${meta.id}/${meta.cls}.java`,
      },
    }))
    .sort((a, b) => a.order - b.order)
  return chapterCache
}
export const getChapter = (id: string) => getChapters().find((c) => c.id === id)

/** Trang tài liệu: Coach M1, M2, M3, tham khảo. Thứ tự = tên file. */
export function getPages(): DocPage[] {
  if (pageCache) return pageCache
  pageCache = byFileName(rawPages).map((raw, i) => {
    const { meta, intro, sections } = parseDoc(raw)
    const words = sections.reduce((n, s) => n + s.text.split(' ').length, 0)
    return {
      id: meta.id, title: meta.title, icon: meta.icon, summary: meta.summary,
      navTitle: meta.nav || meta.title.replace(/^M\d\s*·\s*/, ''),
      group: meta.group || 'ref', order: i, intro, sections,
      minutes: Math.max(1, Math.round(words / 200)),
    }
  })
  return pageCache
}
export const getPage = (id: string) => getPages().find((p) => p.id === id)
export const pagesInGroup = (group: string) => getPages().filter((p) => p.group === group)

export function getCheats(): CheatItem[] {
  if (cheatCache) return cheatCache
  cheatCache = Object.keys(rawCheats).sort().map((k) => {
    const { meta, body } = parseFrontMatter(rawCheats[k])
    const blocks = parseBlocks(body)
    const key = k.split('/').pop()!.replace(/\.md$/, '')
    return { key, group: meta.group, icon: meta.icon, title: meta.title, blocks, text: plain(blocks.map((b) => ('html' in b ? b.html : '')).join(' ')) }
  })
  return cheatCache
}

/** Đọc nội dung file Java (stub | chay | solution) của một chương. */
export async function loadJava(chapter: Chapter, kind: JavaKind): Promise<string> {
  const table = kind === 'solution' ? solutionFiles : stubFiles
  const rel = chapter.files[kind]
  const key = Object.keys(table).find((k) => k.endsWith('/' + rel))
  if (!key) return `// Không tìm thấy ${rel}`
  return table[key]()
}

/** Chỉ mục tìm kiếm toàn văn: mỗi section (chương, trang) và mỗi mục cheatsheet là một mục. */
export function searchIndex(): SearchHit[] {
  return [
    ...roadmapSearch(),
    ...interview.flatMap(t => t.questions.map(q => ({
      kind:'interview' as const, parentId:t.id, parentTitle:'Phỏng vấn · ' + t.title,
      sectionId:t.id + '-' + q.key, title:q.en, text:[q.vi, q.answer, q.translation, ...q.words.flat()].join(' '),
    }))),
    ...getChapters().flatMap((c) => c.sections.map((s) => ({ kind: 'chapter' as const, parentId: c.id, parentTitle: `Chương ${c.order} · ${c.title}`, sectionId: s.id, title: s.title, text: s.text }))),
    ...getPages().flatMap((p) => p.sections.map((s) => ({ kind: 'page' as const, parentId: p.id, parentTitle: p.title, sectionId: s.id, title: s.title, text: s.text }))),
    ...getCheats().map((c) => ({ kind: 'cheat' as const, parentId: c.group, parentTitle: 'Cheatsheet', sectionId: 'cheat-' + c.key, title: c.title, text: c.text })),
  ]
}
