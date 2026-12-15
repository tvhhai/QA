import { defineStore } from 'pinia'
import { useStorage } from '@vueuse/core'

export type FontSize = 'sm' | 'md' | 'lg'
export type ReadWidth = 'narrow' | 'normal' | 'wide'

// Tùy chọn giao diện của người đọc, lưu localStorage: nhóm sidebar đang mở, cỡ chữ, bề ngang đọc, section đang thu gọn.
export const usePrefs = defineStore('prefs', () => {
  const navOpen = useStorage<Record<string, boolean>>('jbd-nav-open', {})
  const font = useStorage<FontSize>('jbd-doc-font', 'md')
  const width = useStorage<ReadWidth>('jbd-doc-width', 'normal')
  const showToc = useStorage('jbd-doc-toc', true)
  const folded = useStorage<Record<string, true>>('jbd-doc-folded', {})

  const isFolded = (id: string) => !!folded.value[id]
  const setFolded = (id: string, v: boolean) => {
    if (v) folded.value[id] = true
    else delete folded.value[id]
  }
  const setAllFolded = (ids: string[], v: boolean) => ids.forEach((id) => setFolded(id, v))

  return { navOpen, font, width, showToc, folded, isFolded, setFolded, setAllFolded }
})
