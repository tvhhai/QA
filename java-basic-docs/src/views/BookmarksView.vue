<script setup>
import { computed } from 'vue'
import { RouterLink } from 'vue-router'
import Button from 'primevue/button'
import { getChapters } from '../content'
import { useProgress } from '../stores/progress'

const progress = useProgress()
const items = computed(() =>
  getChapters().flatMap((c) =>
    c.sections.filter((s) => progress.isBookmarked(s.id)).map((s) => ({ c, s, note: progress.getNote(s.id) })),
  ),
)
const notes = computed(() =>
  getChapters().flatMap((c) =>
    c.sections.flatMap((s) => [
      ...(progress.getNote(s.id) && !progress.isBookmarked(s.id) ? [{ c, id: s.id, title: s.title, note: progress.getNote(s.id), sec: s.id }] : []),
      ...s.exercises.filter((e) => progress.getNote(e.id)).map((e) => ({ c, id: e.id, title: e.title, note: progress.getNote(e.id), sec: s.id })),
    ]),
  ),
)
</script>

<template>
  <div style="max-width:860px">
    <h1 style="letter-spacing:-.02em;margin-top:0"><i class="pi pi-bookmark-fill" style="color:var(--accent)"></i> Đã đánh dấu</h1>
    <p style="color:var(--muted)">Bấm biểu tượng <i class="pi pi-bookmark"></i> ở đầu mỗi mục để lưu vào đây. Dữ liệu lưu ngay trong trình duyệt của bạn.</p>

    <div v-if="!items.length" class="empty"><i class="pi pi-bookmark"></i>Chưa có mục nào được đánh dấu.</div>
    <RouterLink v-for="{ c, s, note } in items" :key="s.id" class="bm-item" :to="{ name: 'chapter', params: { id: c.id }, hash: '#' + s.id }">
      <i class="pi pi-bookmark-fill" style="color:#f59e0b"></i>
      <div class="t"><b>{{ s.title }}</b><small>Chương {{ c.order }} · {{ c.title }}</small><small v-if="note" style="color:var(--text);margin-top:4px">📝 {{ note }}</small></div>
      <i class="pi pi-chevron-right"></i>
    </RouterLink>

    <h2 v-if="notes.length" style="margin-top:34px">Ghi chú của bạn</h2>
    <RouterLink v-for="n in notes" :key="n.id" class="bm-item" :to="{ name: 'chapter', params: { id: n.c.id }, hash: '#' + n.sec }">
      <i class="pi pi-pencil" style="color:var(--accent)"></i>
      <div class="t"><b>{{ n.title }}</b><small>Chương {{ n.c.order }} · {{ n.c.title }}</small><small style="color:var(--text);margin-top:4px;white-space:pre-wrap">{{ n.note }}</small></div>
    </RouterLink>

    <div style="margin-top:40px"><Button label="Xóa toàn bộ tiến độ & ghi chú" icon="pi pi-trash" severity="danger" text @click="confirm('Xóa toàn bộ tiến độ, đánh dấu và ghi chú?') && progress.reset()" /></div>
  </div>
</template>

<script>
const confirm = (m) => window.confirm(m)
</script>
