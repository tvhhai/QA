<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { useEventListener } from '@vueuse/core'
import { RouterLink, useRoute, type RouteLocationRaw } from 'vue-router'
import { getChapters, getPages } from '@/content'
import { PAGE_GROUPS } from '@/content/nav'
import { useProgress } from '@/stores/progress'
import { normalizeSearch } from '@/lib/search'

const props = defineProps<{ collapsed: boolean }>()
const emit = defineEmits<{ navigate: []; expand: [] }>()

interface Item { key: string; label: string; to: RouteLocationRaw; num?: number; pct?: number; badge?: string; done?: boolean }
interface Group { id: string; label: string; icon: string; items: Item[]; meta?: string }

const route = useRoute()
const progress = useProgress()
const chapters = getChapters()
const pages = getPages()
const filter = ref('')
const term = computed(() => normalizeSearch(filter.value))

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
      { key: 'home', label: 'Tổng quan', to: { name: 'home' } },
      { key: 'roadmap', label: 'Roadmap QA & FDE', to: { name: 'roadmap' } },
      { key:'bm',label:'Đánh dấu và ghi chú',to:{name:'bookmarks'}, badge:progress.bookmarkCount?String(progress.bookmarkCount):undefined },
    ]
  },
  {id:'practice',label:'Luyện tập',icon:'pi pi-microphone',items:[
      { key: 'interview', label: 'Phỏng vấn Anh – Việt', to: { name: 'interview' } },
      { key: 'review', label: 'Ôn nhanh', to: { name: 'review' } },
      { key: 'cheat', label: 'Cheatsheet', to: { name: 'cheatsheet' } },
    ],
  },
  chapterGroup('java-basic', 'Java cơ bản', 'pi pi-code', chapters.filter((c) => c.group !== 'Nâng cao')),
  chapterGroup('java-adv', 'Java nâng cao (21)', 'pi pi-star', chapters.filter((c) => c.group === 'Nâng cao')),
  ...PAGE_GROUPS.map((g) => {
    const list = pages.filter((p) => p.group === g.id)
    const items: Item[] = list.map((p) => {
      const pr = progress.sectionsProgress(p.sections.map((s) => s.id))
      return { key: 'pg-' + p.id, label: p.navTitle, to: { name: 'page', params: { id: p.id } }, done: pr.percent === 100, pct: pr.percent }
    })
    return { ...g, items }
  }).filter((g) => g.items.length),
])

const isActive = (it: Item) => {
  const to = it.to as { name: string; params?: { id: string } }
  return route.name === to.name && (!to.params || route.params.id === to.params.id)
}
const activeGroup = computed(() => groups.value.find((g) => g.items.some(isActive))?.id)

// Nhóm của trang hiện tại luôn mở. Chỉ một nhóm khác được xem trước.
const preview = ref<string>()
const isOpen = (id: string) => !!term.value || id === activeGroup.value || id === preview.value
// Chỉ đóng phần xem trước khi người đọc thực sự tương tác với nội dung.
useEventListener(document, ['pointerdown', 'focusin', 'wheel', 'keydown'], event => {
  if (preview.value && event.target instanceof Element && event.target.closest('main')) {
    preview.value = undefined
  }
}, { capture: true, passive: true })

function togglePreview(id: string) {
  preview.value = id === preview.value || id === activeGroup.value ? undefined : id
}

watch(() => route.fullPath, () => {
  preview.value = undefined
  filter.value = ''
  emit('navigate')
})

const shown = computed(() => {
  const q = term.value
  if (!q) return groups.value
  return groups.value
    .map((g) => ({ ...g, items: g.items.filter((i) => normalizeSearch(i.label).includes(q) || normalizeSearch(g.label).includes(q)) }))
    .filter((g) => g.items.length)
})

// Giữ liên kết đang được bấm cho đến khi router xác nhận trang đích.
function onLinkClick(event: MouseEvent, item: Item) {
  if (event.ctrlKey || event.metaKey || event.shiftKey || event.altKey) return
  if (isActive(item)) {
    preview.value = undefined
    filter.value = ''
    emit('navigate')
  }
}

function openFromRail(id: string) {
  preview.value = id === activeGroup.value ? undefined : id
  filter.value = ''
  emit('expand')
}
</script>

<template>
  <!-- Thanh điều hướng thu nhỏ -->
  <nav v-if="props.collapsed" class="nav-rail" aria-label="Menu thu nhỏ">
    <button v-for="g in groups" :key="g.id" type="button" class="rail-btn" :class="{ 'is-active': activeGroup === g.id }"
      v-tooltip.right="g.label" :aria-label="g.label" @click="openFromRail(g.id)">
      <i :class="g.icon"></i>
    </button>
  </nav>

  <nav v-else class="nav-list" aria-label="Menu">
    <input v-model="filter" class="nav-filter" type="search" placeholder="Lọc mục lục" aria-label="Lọc mục lục" />
    <section v-for="g in shown" :key="g.id" class="nav-group">
      <h3 v-if="term">{{ g.label }}</h3>
      <button v-else type="button" class="nav-group-head" :aria-expanded="isOpen(g.id)"
        :aria-disabled="activeGroup === g.id && !preview"
        :class="{ current: activeGroup === g.id }" @click="togglePreview(g.id)">
        <i :class="g.icon" aria-hidden="true"></i>
        <span>{{ g.label }}</span>
        <small v-if="g.meta">{{ g.meta }}</small>
        <i class="pi pi-chevron-right" aria-hidden="true"></i>
      </button>
      <div class="nav-panel" :class="{ open: isOpen(g.id) }" :inert="!isOpen(g.id)">
        <div class="nav-links">
          <RouterLink v-for="it in g.items" :key="it.key" :to="it.to" class="nav-item" :class="{ current: isActive(it) }"
            @click="onLinkClick($event, it)">
            <span v-if="it.num" class="number">{{ String(it.num).padStart(2, '0') }}</span>
            <span>{{ it.label }}</span>
            <i v-if="it.done" class="pi pi-check" aria-label="Hoàn thành"></i>
            <small v-else-if="it.badge || it.pct">{{ it.badge || it.pct + '%' }}</small>
          </RouterLink>
        </div>
      </div>
    </section>
    <p v-if="!shown.length" role="status">Không tìm thấy mục phù hợp.</p>
  </nav>
</template>

<style scoped>
nav { font-size: 14px; color: var(--text); }
.nav-filter { width: 100%; padding: 8px 10px; margin-bottom: 12px; background: var(--bg); color: inherit; border: 1px solid var(--line); border-radius: 6px; font: inherit; }
.nav-filter::placeholder { color: var(--secondary); }
.nav-group + .nav-group { border-top: 1px solid var(--line); }
.nav-group-head, .nav-item { display: flex; align-items: center; gap: 10px; width: 100%; padding: 10px; border: none; background: transparent; color: inherit; font: inherit; line-height: 1.45; text-align: left; cursor: pointer; text-decoration: none; }
.nav-group-head, h3 { font-size:14px;font-weight:600;min-height:48px; }
h3 { margin: 0; padding: 10px; }
.nav-group-head span, .nav-item span:last-of-type { flex: 1; }
small, .number { font-size: 12px; color: var(--secondary); font-variant-numeric: tabular-nums; font-weight: 400; }
.number { font-family: var(--font-mono); }
i {font-size:15px} .pi-chevron-right {font-size:11px}
[aria-expanded="true"] .pi-chevron-right { transform: rotate(90deg); }
.nav-list { overflow-anchor: none; }
.nav-panel { display: grid; grid-template-rows: 0fr; opacity: 0; }
.nav-panel.open { grid-template-rows: 1fr; opacity: 1; }
.nav-links { min-height: 0; overflow: hidden; margin-left: 17px; }
.nav-links a:last-child { margin-bottom: 10px; }
.nav-links a:focus-visible { outline-offset: -2px; }
.nav-group-head[aria-disabled="true"] { cursor: default; }
@media (prefers-reduced-motion: no-preference) {
  .nav-panel { transition: grid-template-rows 220ms ease, opacity 160ms ease; }
  .nav-group-head i { transition: transform 220ms ease; }
}
.nav-item { padding: 10px 12px;border-radius:0 7px 7px 0; border-left: 2px solid var(--line); color: var(--secondary); }
.nav-group-head:hover, .nav-item:hover, .rail-btn:hover { color: var(--text); background: var(--bg); }
.nav-group-head.current, .nav-item.current, .rail-btn.is-active { color: var(--primary); }
.nav-item.current { font-weight: 600; background: var(--primary-soft); border-color: currentColor; }
.nav-rail { display: grid; justify-items: center; gap: 6px; }
.rail-btn { cursor: pointer; width: 40px; height: 40px; background: transparent; color: var(--secondary); border: none; border-radius: 6px; }
.rail-btn i { font-size: 16px; }
.rail-btn.is-active { background: var(--primary-soft); }
</style>
