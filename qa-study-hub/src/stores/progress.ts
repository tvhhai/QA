import { defineStore } from 'pinia'
import { computed } from 'vue'
import { useStorage } from '@vueuse/core'
import type { Backup } from '@/lib/backup'
import type { ChapterInfo as Chapter } from '@/content'

type Bucket = 'sections' | 'exercises' | 'bookmarks'
interface ProgressData {
  sections: Record<string, true>
  exercises: Record<string, true>
  bookmarks: Record<string, true>
  notes: Record<string, string>
}
const empty = (): ProgressData => ({ sections: {}, exercises: {}, bookmarks: {}, notes: {} })

// Mọi tiến độ lưu trong localStorage của trình duyệt (không cần server).
export const useProgress = defineStore('progress', () => {
  const data = useStorage<ProgressData>('java-basic-progress-v1', empty(), undefined, { mergeDefaults: true })

  const toggle = (bucket: Bucket, id: string) => {
    if (data.value[bucket][id]) delete data.value[bucket][id]
    else data.value[bucket][id] = true
  }
  const isSectionDone = (id: string) => !!data.value.sections[id]
  const isExerciseDone = (id: string) => !!data.value.exercises[id]
  const isBookmarked = (id: string) => !!data.value.bookmarks[id]
  const getNote = (id: string) => data.value.notes[id] || ''
  const setNote = (id: string, text: string) => {
    if (text.trim()) data.value.notes[id] = text
    else delete data.value.notes[id]
  }

  /** Tiến độ một chương: tính trên (số section + số bài tập). */
  function chapterProgress(chapter: Pick<Chapter, 'sections'>) {
    const sectionIds = chapter.sections.map((s) => s.id)
    const exIds = chapter.sections.flatMap((s) => s.exercises.map((e) => e.id))
    const total = sectionIds.length + exIds.length
    const done = sectionIds.filter(isSectionDone).length + exIds.filter(isExerciseDone).length
    return { done, total, percent: total ? Math.round((done / total) * 100) : 0 }
  }
  /** Tiến độ đọc một danh sách section (dùng cho trang tài liệu). */
  function sectionsProgress(ids: string[]) {
    const done = ids.filter(isSectionDone).length
    return { done, total: ids.length, percent: ids.length ? Math.round((done / ids.length) * 100) : 0 }
  }

  const saved = useStorage<string[]>('qa-interview-saved', [])
  const roadmap = useStorage<Record<string, boolean | number>>('qa-hub-roadmap-v1', {})
  const resume = useStorage('qa-last-lesson', '')
  const bookmarkCount = computed(() => Object.keys(data.value.bookmarks).length + saved.value.length)
  const reviews = useStorage<Record<string, { due: number; streak: number }>>('qa-review-v1', {})
  function grade(id: string, recalled: boolean) {
    const streak = recalled ? (reviews.value[id]?.streak ?? 0) + 1 : 0
    const days = [0, 1, 3, 7, 14][Math.min(streak, 4)]
    const due = new Date()
    due.setDate(due.getDate() + days)
    reviews.value[id] = { streak, due: recalled ? due.getTime() : 0 }
  }
  const snapshot = (): Backup =>
    JSON.parse(
      JSON.stringify({
        version: 1,
        resume: resume.value,
        data: data.value,
        reviews: reviews.value,
        roadmap: roadmap.value,
        saved: saved.value,
      }),
    )
  function restore(value: Backup) {
    data.value = value.data
    reviews.value = value.reviews
    roadmap.value = value.roadmap
    saved.value = value.saved
    resume.value = value.resume
  }
  const reset = () => {
    data.value = empty()
    reviews.value = {}
    saved.value = []
    roadmap.value = {}
    resume.value = ''
  }

  return {
    data,
    reviews,
    grade,
    saved,
    roadmap,
    resume,
    snapshot,
    restore,
    bookmarkCount,
    reset,
    chapterProgress,
    sectionsProgress,
    isSectionDone,
    isExerciseDone,
    isBookmarked,
    getNote,
    setNote,
    toggleSection: (id: string) => toggle('sections', id),
    toggleExercise: (id: string) => toggle('exercises', id),
    toggleBookmark: (id: string) => toggle('bookmarks', id),
  }
})
