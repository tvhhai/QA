import { defineStore } from 'pinia'
import { useStorage } from '@vueuse/core'

export type FontSize = 'sm' | 'md' | 'lg'

// Tùy chọn giao diện của người đọc, lưu localStorage: cỡ chữ, mục lục, section đang thu gọn. Nội dung luôn rộng hết khung.
export const usePrefs = defineStore('prefs', () => {
  const frontend=useStorage('qa-fe-mode',false)
  const font = useStorage<FontSize>('jbd-doc-font', 'md')
  const showToc = useStorage('jbd-doc-toc', true)
  const folded = useStorage<Record<string, true>>('jbd-doc-folded', {})

  const isFolded = (id: string) => !!folded.value[id]
  const setFolded = (id: string, v: boolean) => {
    if (v) folded.value[id] = true
    else delete folded.value[id]
  }
  const setAllFolded = (ids: string[], v: boolean) => ids.forEach((id) => setFolded(id, v))

  return { frontend,font, showToc, folded, isFolded, setFolded, setAllFolded }
})
