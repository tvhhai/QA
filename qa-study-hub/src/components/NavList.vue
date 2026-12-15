<script setup lang="ts">
// Sidebar chia nhóm: mỗi nhóm thu gọn/mở được, trạng thái lưu localStorage (prefs.navOpen).
// Nhóm chứa trang đang xem tự mở. Khi sidebar thu nhỏ: chỉ hiện icon nhóm, bấm vào thì mở rộng sidebar và mở nhóm đó.
import { computed, ref, watch } from 'vue'
import { RouterLink, useRoute, type RouteLocationRaw } from 'vue-router'
import { getChapters, getPages } from '@/content'
import { PAGE_GROUPS } from '@/content/nav'
import { useProgress } from '@/stores/progress'
import { usePrefs } from '@/stores/prefs'

const props = defineProps<{ collapsed: boolean }>()
const emit = defineEmits<{ navigate: []; expand: [] }>()

interface Item { key: string; label: string; to: RouteLocationRaw; icon?: string; num?: number; pct?: number; badge?: string; done?: boolean }
interface Group { id: string; label: string; icon: string; items: Item[]; meta?: string }

const route = useRoute()
const progress = useProgress()
const prefs = usePrefs()
const chapters = getChapters()
const pages = getPages()
const filter = ref('')

const chapterItem = (c: (typeof chapters)[number]): Item => {
  const p = progress.chapterProgress(c)
  return { key: 'ch-' + c.id, label: c.title, num: c.order, pct: p.percent, done: p.percent === 100, to: { name: 'chapter', params: { id: c.id } } }
}
const chapterGroup = (id: string, label: string, icon: string, list: typeof chapters): Group => {
  const items = list.map(chapterItem)
  return { id, label, icon, items, meta: `${items.filter((i) => i.done).length}/${items.length}` }
}

const groups = computed<Group[]>(() => [
  {
    id: 'start', label: 'Bắt đầu', icon: 'pi pi-home',
    items: [
      { key: 'home', label: 'Tổng quan & lộ trình', icon: 'pi pi-home', to: { name: 'home' } },
      { key: 'cheat', label: 'Cheatsheet', icon: 'pi pi-bolt', to: { name: 'cheatsheet' } },
      { key: 'bm', label: 'Đã đánh dấu', icon: 'pi pi-bookmark', to: { name: 'bookmarks' }, badge: progress.bookmarkCount ? String(progress.bookmarkCount) : undefined },
    ],
  },
  chapterGroup('java-basic', 'Java cơ bản', 'pi pi-code', chapters.filter((c) => c.group !== 'Nâng cao')),
  chapterGroup('java-adv', 'Java nâng cao (21)', 'pi pi-star', chapters.filter((c) => c.group === 'Nâng cao')),
  ...PAGE_GROUPS.map((g) => {
    const list = pages.filter((p) => p.group === g.id)
    const items: Item[] = list.map((p) => {
      const pr = progress.sectionsProgress(p.sections.map((s) => s.id))
      return { key: 'pg-' + p.id, label: p.navTitle, icon: p.icon, to: { name: 'page', params: { id: p.id } }, done: pr.percent === 100, pct: pr.percent }
    })
    return { ...g, items }
  }).filter((g) => g.items.length),
])

const isActive = (it: Item) => {
  const to = it.to as { name: string; params?: { id: string } }
  return route.name === to.name && (!to.params || route.params.id === to.params.id)
}
const activeGroup = computed(() => groups.value.find((g) => g.items.some(isActive))?.id)

const isOpen = (id: string) => prefs.navOpen[id] ?? (id === 'start' || id === activeGroup.value)
const toggle = (id: string) => { prefs.navOpen[id] = !isOpen(id) }
const setAll = (v: boolean) => groups.value.forEach((g) => { prefs.navOpen[g.id] = v })
const allOpen = computed(() => groups.value.every((g) => isOpen(g.id)))

// Sang trang thuộc nhóm đang đóng → tự mở nhóm đó.
watch(activeGroup, (g) => { if (g && prefs.navOpen[g] === false) prefs.navOpen[g] = true }, { immediate: true })

const shown = computed(() => {
  const q = filter.value.trim().toLowerCase()
  if (!q) return groups.value
  return groups.value
    .map((g) => ({ ...g, items: g.items.filter((i) => i.label.toLowerCase().includes(q) || g.label.toLowerCase().includes(q)) }))
    .filter((g) => g.items.length)
})

function openFromRail(id: string) {
  prefs.navOpen[id] = true
  emit('expand')
}
</script>

<template>
  <!-- Thu nhỏ: thanh icon theo nhóm -->
  <nav v-if="props.collapsed" class="nav-rail" aria-label="Menu thu nhỏ">
    <button v-for="g in groups" :key="g.id" type="button" class="rail-btn" :class="{ 'is-active': activeGroup === g.id }"
      v-tooltip.right="g.label" :aria-label="g.label" @click="openFromRail(g.id)">
      <i :class="g.icon"></i>
    </button>
  </nav>

  <nav v-else class="nav-list" aria-label="Menu">
    <div class="nav-tools">
      <span class="nav-filter">
        <i class="pi pi-filter"></i>
        <input v-model="filter" type="search" placeholder="Lọc menu…" aria-label="Lọc menu" />
      </span>
      <button type="button" class="nav-tool-btn" v-tooltip.bottom="allOpen ? 'Thu gọn tất cả' : 'Mở tất cả'" :aria-label="allOpen ? 'Thu gọn tất cả' : 'Mở tất cả'" @click="setAll(!allOpen)">
        <i :class="allOpen ? 'pi pi-angle-double-up' : 'pi pi-angle-double-down'"></i>
      </button>
    </div>

    <section v-for="g in shown" :key="g.id" class="nav-group" :class="{ 'has-active': activeGroup === g.id }">
      <button type="button" class="nav-group-head" :aria-expanded="filter ? true : isOpen(g.id)" @click="toggle(g.id)">
        <i :class="g.icon" class="ng-icon"></i>
        <span class="ng-label">{{ g.label }}</span>
        <span v-if="g.meta" class="ng-meta">{{ g.meta }}</span>
        <span v-else class="ng-meta">{{ g.items.length }}</span>
        <i class="pi pi-chevron-down ng-chev" :class="{ closed: !filter && !isOpen(g.id) }"></i>
      </button>
      <div class="nav-group-body" :class="{ closed: !filter && !isOpen(g.id) }">
        <div class="nav-group-inner">
          <RouterLink v-for="it in g.items" :key="it.key" :to="it.to" class="nav-item" :class="{ 'is-active': isActive(it) }" @click="emit('navigate')">
            <span class="nav-num" :class="{ done: it.done }">
              <i v-if="it.done" class="pi pi-check" style="font-size:11px"></i>
              <template v-else-if="it.num">{{ it.num }}</template>
              <i v-else :class="it.icon" style="font-size:12px"></i>
            </span>
            <span class="nav-label">{{ it.label }}</span>
            <span v-if="it.badge" class="nav-badge">{{ it.badge }}</span>
            <span v-else-if="it.num && it.pct" class="nav-pct">{{ it.pct }}%</span>
          </RouterLink>
        </div>
      </div>
    </section>
    <p v-if="!shown.length" class="nav-empty">Không có mục nào khớp.</p>
  </nav>
</template>
