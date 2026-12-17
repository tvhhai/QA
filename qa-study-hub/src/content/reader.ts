import { getChapters, getPages } from './index'
import { initHighlighter, parseDoc } from '@/lib/markdown'
import type { Chapter, DocPage, JavaKind } from '@/types'

const raw = import.meta.glob<string>(['./chapters/*.md', './pages/*.md'], {
  query: '?raw',
  import: 'default',
})
const cache = new Map<string, ReturnType<typeof parseDoc>>()
export async function prepare(id: string) {
  const entry = [...getChapters(), ...getPages()].find((item) => item.id === id)
  if (!entry || cache.has(id)) return
  const [source] = await Promise.all([raw[entry.path](), initHighlighter()])
  cache.set(id, parseDoc(source))
}
export function getChapter(id: string): Chapter | undefined {
  const item = getChapters().find((c) => c.id === id)
  const doc = cache.get(id)
  if (!item || !doc) return
  const base = 'src/main/java/javabasic/' + id + '/' + item.cls
  return {
    ...item,
    sections: doc.sections,
    files: {
      stub: base + '.java',
      chay: base + 'Chay.java',
      solution: 'dap-an/' + id + '/' + item.cls + '.java',
    },
  }
}
export function getPage(id: string): DocPage | undefined {
  const item = getPages().find((p) => p.id === id)
  const doc = cache.get(id)
  if (item && doc) return { ...item, sections: doc.sections, intro: doc.intro }
}
// File Java thật của project ../02-java-basic: web hiển thị đúng code mà bạn sẽ mở trong IDE.
const stubFiles = import.meta.glob<string>('../../../02-java-basic/src/main/java/javabasic/ch*/*.java', {
  query: '?raw',
  import: 'default',
})
const solutionFiles = import.meta.glob<string>('../../../02-java-basic/dap-an/ch*/*.java', {
  query: '?raw',
  import: 'default',
})

/** Đọc nội dung file Java (stub | chay | solution) của một chương. */
export async function loadJava(chapter: Chapter, kind: JavaKind): Promise<string> {
  const table = kind === 'solution' ? solutionFiles : stubFiles
  const rel = chapter.files[kind]
  const key = Object.keys(table).find((k) => k.endsWith('/' + rel))
  if (!key) return `// Không tìm thấy ${rel}`
  return table[key]()
}
