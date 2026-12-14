import { defineStore } from 'pinia'
import { computed } from 'vue'
import { useStorage } from '@vueuse/core'

// Mọi tiến độ lưu trong localStorage của trình duyệt (không cần server).
export const useProgress = defineStore('progress', () => {
  const data = useStorage('java-basic-progress-v1', {
    sections: {}, // id section -> true (đã đọc xong)
    exercises: {}, // id bài tập -> true (đã làm xong)
    bookmarks: {}, // id section -> true (đánh dấu để xem lại)
    notes: {}, // id section/bài tập -> ghi chú cá nhân
  })

  const toggle = (bucket, id) => {
    if (data.value[bucket][id]) delete data.value[bucket][id]
    else data.value[bucket][id] = true
  }

  const isSectionDone = (id) => !!data.value.sections[id]
  const isExerciseDone = (id) => !!data.value.exercises[id]
  const isBookmarked = (id) => !!data.value.bookmarks[id]
  const getNote = (id) => data.value.notes[id] || ''
  const setNote = (id, text) => {
    if (text.trim()) data.value.notes[id] = text
    else delete data.value.notes[id]
  }

  /** Tiến độ một chương: tính trên (số section + số bài tập). */
  function chapterProgress(chapter) {
    const sectionIds = chapter.sections.map((s) => s.id)
    const exIds = chapter.sections.flatMap((s) => s.exercises.map((e) => e.id))
    const total = sectionIds.length + exIds.length
    const done = sectionIds.filter(isSectionDone).length + exIds.filter(isExerciseDone).length
    return { done, total, percent: total ? Math.round((done / total) * 100) : 0 }
  }

  const bookmarkCount = computed(() => Object.keys(data.value.bookmarks).length)

  function reset() {
    data.value = { sections: {}, exercises: {}, bookmarks: {}, notes: {} }
  }

  return {
    data, bookmarkCount, reset, chapterProgress,
    isSectionDone, isExerciseDone, isBookmarked, getNote, setNote,
    toggleSection: (id) => toggle('sections', id),
    toggleExercise: (id) => toggle('exercises', id),
    toggleBookmark: (id) => toggle('bookmarks', id),
  }
})
