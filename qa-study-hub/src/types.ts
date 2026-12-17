// Kiểu dữ liệu dùng chung cho toàn bộ web tài liệu.
export type CalloutVariant = 'tip' | 'note' | 'warn' | 'qa' | 'danger' | 'js'
export type Level = 'easy' | 'medium' | 'hard'

export interface HtmlBlock { type: 'html'; html: string }
export interface CalloutBlock { type: 'callout'; variant: CalloutVariant; title: string; html: string }
export interface DiagramBlock { type: 'diagram'; key: string; caption: string }
export interface ExerciseBlock { type: 'exercise'; id: string; title: string; level: Level; html: string; hints: string[] }
export interface QuizBlock {
  anchor?: string
  type: 'quiz'
  title: string
  options: { label: string; correct: boolean; feedback: string }[]
}
export interface LabBlock { anchor?: string; type: 'division' | 'duration'; title: string }
export interface XPathLabBlock { anchor?: string; type: 'xpath-lab'; key: string; title: string }
export type Block = QuizBlock | LabBlock | XPathLabBlock | HtmlBlock | CalloutBlock | DiagramBlock | ExerciseBlock

/** Tiêu đề cấp 3 (###) trong một section, dùng cho mục lục lồng nhau. */
export interface Heading { id: string; title: string }

export interface Section {
  id: string
  title: string
  blocks: Block[]
  text: string
  exercises: ExerciseBlock[]
  headings: Heading[]
}

export type Meta = Record<string, string>

export interface Chapter {
  id: string
  order: number
  title: string
  short?: string
  icon: string
  summary: string
  time: string
  cls: string
  group?: string
  sections: Section[]
  exerciseCount: number
  files: Record<JavaKind, string>
}
export type JavaKind = 'stub' | 'chay' | 'solution'

export interface DocPage {
  id: string
  title: string
  /** Tên ngắn hiện ở sidebar (bỏ tiền tố "M2 · "). */
  navTitle: string
  icon: string
  summary: string
  group: string
  order: number
  /** Đoạn mở đầu trước ## đầu tiên. */
  intro: Block[]
  sections: Section[]
  minutes: number
}

export interface CheatItem {
  key: string
  group: string
  icon: string
  title: string
  blocks: Block[]
  text: string
}

export interface SearchHit {
  kind: 'chapter' | 'page' | 'cheat' | 'roadmap' | 'interview'
  parentId: string
  parentTitle: string
  sectionId: string
  title: string
  text: string
}
