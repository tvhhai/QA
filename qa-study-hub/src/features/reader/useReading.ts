import { computed, nextTick, ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useEventListener, onKeyStroke } from '@vueuse/core'
import { usePrefs } from '@/stores/prefs'
import { useProgress } from '@/stores/progress'
import type { Section } from '@/types'
export function useReading(props: { sections: Section[] }) {
  const router = useRouter()
  const route = useRoute()
  const initialPath = route.path
  const prefs = usePrefs()
  const progress = useProgress()
  const ids = computed(() => props.sections.map((s) => s.id))
  const allFolded = computed(() => ids.value.every((id) => prefs.isFolded(id)))
  /* ---- theo dõi vị trí cuộn: section và mục con đang đọc ---- */
  const activeSec = ref('')
  const activeHead = ref('')
  const scrollPct = ref(0)
  const showTop = ref(false)
  let ticking = false
  function onScroll() {
    if (ticking) return
    ticking = true
    requestAnimationFrame(() => {
      ticking = false
      const line = 155
      let sec = ''
      let head = ''
      document
        .querySelectorAll<HTMLElement>('.doc-body section.section, .doc-body .toc-target')
        .forEach((el) => {
          if (el.getBoundingClientRect().top < line) sec = el.id
        })
      document.querySelectorAll<HTMLElement>('.doc-body .anchor-h').forEach((el) => {
        if (el.offsetParent && el.getBoundingClientRect().top < line) head = el.id
      })
      if (route.path === initialPath && (route.name === 'chapter' || route.name === 'page'))
        progress.resume = route.path + (sec ? '#' + sec : '')
      activeSec.value = sec || ids.value[0] || ''
      activeHead.value = props.sections
        .find((s) => s.id === activeSec.value)
        ?.headings.some((h) => h.id === head)
        ? head
        : ''
      const max = document.documentElement.scrollHeight - window.innerHeight
      scrollPct.value = max > 0 ? Math.min(100, (window.scrollY / max) * 100) : 0
      showTop.value = window.scrollY > 600
    })
  }
  useEventListener(window, 'scroll', onScroll, { passive: true })

  /** Cuộn tới section hoặc mục con; tự mở section nếu đang thu gọn. */
  async function go(id: string) {
    if (route.hash !== '#' + id) {
      await router.replace({ hash: '#' + id })
      return
    }
    const sec = props.sections.find(
      (s) => id === s.id || s.headings.some((h) => h.id === id) || s.exercises.some((e) => e.id === id),
    )
    if (sec && prefs.isFolded(sec.id)) {
      prefs.setFolded(sec.id, false)
      await nextTick()
    }
    document.getElementById(id)?.scrollIntoView({ behavior: 'auto', block: 'start' })
  }

  watch(
    () => route.hash,
    (hash) => {
      if (hash) go(hash.slice(1))
    },
  )

  onMounted(async () => {
    const hash = route.hash.slice(1)
    if (hash) {
      await nextTick()
      await go(hash)
    }
    onScroll()
  })

  /* ---- phím tắt: [ ] = phần trước/sau, f = thu gọn/mở tất cả, t = mục lục ---- */
  const typing = (e: KeyboardEvent) =>
    !!(e.target as HTMLElement)?.closest?.('input, textarea, select, dialog, [contenteditable]')
  function step(d: number) {
    const i = ids.value.indexOf(activeSec.value)
    const next = ids.value[Math.min(ids.value.length - 1, Math.max(0, (i < 0 ? 0 : i) + d))]
    if (next) go(next)
  }
  onKeyStroke(']', (e) => {
    if (!typing(e)) step(1)
  })
  onKeyStroke('[', (e) => {
    if (!typing(e)) step(-1)
  })
  onKeyStroke('f', (e) => {
    if (!typing(e) && !e.ctrlKey && !e.metaKey) prefs.setAllFolded(ids.value, !allFolded.value)
  })
  const toTop = () => window.scrollTo({ top: 0, behavior: 'auto' })
  onKeyStroke('t', (e) => {
    if (!typing(e) && !e.ctrlKey && !e.metaKey) prefs.showToc = !prefs.showToc
  })
  return { activeSec, activeHead, scrollPct, showTop, go, toTop, allFolded, ids }
}
