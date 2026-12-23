import { computed } from 'vue'
import type { RouteLocationRaw } from 'vue-router'
import { getChapters, getPages } from '@/content'
import { PAGE_GROUPS } from '@/content/nav'
import { useProgress } from '@/stores/progress'
export interface Item {
  key: string
  label: string
  to: RouteLocationRaw
  num?: number
  pct?: number
  badge?: string
  done?: boolean
}
interface Group {
  id: string
  label: string
  icon: string
  items: Item[]
  meta?: string
}

export function useNavigation() {
  const progress = useProgress()
  const chapters = getChapters()
  const pages = getPages()

  const chapterItem = (c: (typeof chapters)[number]): Item => {
    const p = progress.chapterProgress(c)
    return {
      key: 'ch-' + c.id,
      label: c.title,
      num: c.order,
      pct: p.percent,
      done: p.percent === 100,
      to: { name: 'chapter', params: { id: c.id } },
    }
  }
  const chapterGroup = (id: string, label: string, icon: string, list: typeof chapters): Group => {
    const items = list.map(chapterItem)
    return { id, label, icon, items, meta: `${items.filter((i) => i.done).length}/${items.length}` }
  }

  const groups = computed<Group[]>(() => [
    {
      id: 'start',
      label: 'Bắt đầu',
      icon: 'pi pi-home',
      items: [
        { key: 'home', label: 'Tổng quan', to: { name: 'home' } },
        { key: 'roadmap', label: 'Roadmap QA & FDE', to: { name: 'roadmap' } },
        {
          key: 'bm',
          label: 'Đánh dấu và ghi chú',
          to: { name: 'bookmarks' },
          badge: progress.bookmarkCount ? String(progress.bookmarkCount) : undefined,
        },
      ],
    },
    {
      id: 'practice',
      label: 'Luyện tập',
      icon: 'pi pi-microphone',
      items: [
        { key: 'interview', label: 'Phỏng vấn Anh – Việt', to: { name: 'interview' } },
        { key: 'life-cycle', label: 'Life Cycle · QA', to: { name: 'life-cycle' } },
        { key: 'review', label: 'Ôn nhanh', to: { name: 'review' } },
        { key: 'cheat', label: 'Cheatsheet', to: { name: 'cheatsheet' } },
      ],
    },
    chapterGroup(
      'java-basic',
      'Java cơ bản',
      'pi pi-code',
      chapters.filter((c) => c.group !== 'Nâng cao'),
    ),
    chapterGroup(
      'java-adv',
      'Java nâng cao (21)',
      'pi pi-star',
      chapters.filter((c) => c.group === 'Nâng cao'),
    ),
    ...PAGE_GROUPS.map((g) => {
      const list = pages.filter((p) => p.group === g.id)
      const items: Item[] = list.map((p) => {
        const pr = progress.sectionsProgress(p.sections.map((s) => s.id))
        return {
          key: 'pg-' + p.id,
          label: p.navTitle,
          to: { name: 'page', params: { id: p.id } },
          done: pr.percent === 100,
          pct: pr.percent,
        }
      })
      return { ...g, items }
    }).filter((g) => g.items.length),
  ])

  return groups
}
