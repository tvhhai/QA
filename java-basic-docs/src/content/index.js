import { parseChapter } from '../lib/markdown'

// Mỗi chương = 1 file markdown. Parse lười (lần gọi đầu) vì cần Shiki khởi tạo xong trước.
const rawChapters = import.meta.glob('./chapters/*.md', { query: '?raw', import: 'default', eager: true })

// File Java thật của project ../02-java-basic: web hiển thị đúng code mà bạn sẽ mở trong IDE.
const JAVA = '../../../02-java-basic/'
const stubFiles = import.meta.glob('../../../02-java-basic/src/main/java/javabasic/ch*/*.java', { query: '?raw', import: 'default' })
const testFiles = import.meta.glob('../../../02-java-basic/src/test/java/javabasic/ch*/*.java', { query: '?raw', import: 'default' })
const solutionFiles = import.meta.glob('../../../02-java-basic/dap-an/ch*/*.java', { query: '?raw', import: 'default' })

const rawPages = import.meta.glob('./pages/*.md', { query: '?raw', import: 'default', eager: true })
let cache = null
let pageCache = null

/** Trang tham khảo (so sánh JS/TS, Java 17 vs 21...): cùng định dạng markdown như chương. */
export function getPages() {
  if (pageCache) return pageCache
  pageCache = Object.values(rawPages).map((raw) => {
    const { meta, sections } = parseChapter(raw)
    return { ...meta, sections }
  })
  return pageCache
}
export const getPage = (id) => getPages().find((p) => p.id === id)


export function getChapters() {
  if (cache) return cache
  cache = Object.entries(rawChapters)
    .map(([, raw]) => parseChapter(raw))
    .map(({ meta, sections }) => ({
      ...meta,
      order: Number(meta.order),
      sections,
      exerciseCount: sections.reduce((n, s) => n + s.exercises.length, 0),
      files: {
        stub: `src/main/java/javabasic/${meta.id}/${meta.cls}.java`,
        test: `src/test/java/javabasic/${meta.id}/${meta.cls}Test.java`,
        solution: `dap-an/${meta.id}/${meta.cls}.java`,
      },
    }))
    .sort((a, b) => a.order - b.order)
  return cache
}

export const getChapter = (id) => getChapters().find((c) => c.id === id)

/** Đọc nội dung file Java (stub | test | solution) của một chương. */
export async function loadJava(chapter, kind) {
  const table = { stub: stubFiles, test: testFiles, solution: solutionFiles }[kind]
  const rel = chapter.files[kind]
  const key = Object.keys(table).find((k) => k.endsWith('/' + rel))
  if (!key) return `// Không tìm thấy ${rel}`
  return table[key]()
}

/** Chỉ mục tìm kiếm toàn văn: mỗi section là một mục. */
export function searchIndex() {
  return getChapters().flatMap((c) =>
    c.sections.map((s) => ({ chapterId: c.id, chapterTitle: c.title, sectionId: s.id, title: s.title, text: s.text })),
  )
}
