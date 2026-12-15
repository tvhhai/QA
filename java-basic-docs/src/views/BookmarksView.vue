<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink, type RouteLocationRaw } from 'vue-router'
import Button from 'primevue/button'
import { getChapters, getPages } from '@/content'
import { useProgress } from '@/stores/progress'

const progress = useProgress()
interface Entry { id: string; title: string; where: string; to: RouteLocationRaw; note: string }

// Gom mọi section của chương và trang tài liệu.
const all = computed(() => [
  ...getChapters().flatMap((c) => c.sections.map((s) => ({ s, where: `Chương ${c.order} · ${c.title}`, to: { name: 'chapter', params: { id: c.id }, hash: '#' + s.id } }))),
  ...getPages().flatMap((p) => p.sections.map((s) => ({ s, where: p.title, to: { name: 'page', params: { id: p.id }, hash: '#' + s.id } }))),
])
const items = computed<Entry[]>(() =>
  all.value.filter(({ s }) => progress.isBookmarked(s.id)).map(({ s, where, to }) => ({ id: s.id, title: s.title, where, to, note: progress.getNote(s.id) })),
)
const notes = computed<Entry[]>(() =>
  all.value.flatMap(({ s, where, to }) => [
    ...(progress.getNote(s.id) && !progress.isBookmarked(s.id) ? [{ id: s.id, title: s.title, where, to, note: progress.getNote(s.id) }] : []),
    ...s.exercises.filter((e) => progress.getNote(e.id)).map((e) => ({ id: e.id, title: e.title, where, to, note: progress.getNote(e.id) })),
  ]),
)
const resetAll = () => { if (window.confirm('Xóa toàn bộ tiến độ, đánh dấu và ghi chú?')) progress.reset() }
</script>

<template>
  <div style="max-width:860px">
    <h1 class="page-title"><i class="pi pi-bookmark-fill"></i> Đã đánh dấu</h1>
    <p class="page-sub">Bấm <i class="pi pi-bookmark"></i> ở đầu mỗi section (chương hoặc trang tài liệu) để lưu vào đây. Dữ liệu lưu ngay trong trình duyệt.</p>

    <div v-if="!items.length" class="empty"><i class="pi pi-bookmark"></i>Chưa có mục nào được đánh dấu.</div>
    <RouterLink v-for="it in items" :key="it.id" class="bm-item" :to="it.to">
      <i class="pi pi-bookmark-fill" style="color:#f59e0b"></i>
      <div class="t"><b>{{ it.title }}</b><small>{{ it.where }}</small><small v-if="it.note" class="bm-note">📝 {{ it.note }}</small></div>
      <i class="pi pi-chevron-right"></i>
    </RouterLink>

    <h2 v-if="notes.length" style="margin-top:34px">Ghi chú của bạn</h2>
    <RouterLink v-for="n in notes" :key="n.id" class="bm-item" :to="n.to">
      <i class="pi pi-pencil" style="color:var(--accent)"></i>
      <div class="t"><b>{{ n.title }}</b><small>{{ n.where }}</small><small class="bm-note" style="white-space:pre-wrap">{{ n.note }}</small></div>
    </RouterLink>

    <div style="margin-top:40px"><Button label="Xóa toàn bộ tiến độ & ghi chú" icon="pi pi-trash" severity="danger" text @click="resetAll" /></div>
  </div>
</template>
