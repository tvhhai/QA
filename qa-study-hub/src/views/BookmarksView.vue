<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink, type RouteLocationRaw } from 'vue-router'
import { paused, syncEnabled } from '@/stores/gitSync'
import BackupPanel from '@/components/BackupPanel.vue'
import bank from '@/content/interview.json'
import Button from 'primevue/button'
import { getChapters, getPages } from '@/content'
import { useProgress } from '@/stores/progress'

const progress = useProgress()
interface Entry {
  id: string
  title: string
  where: string
  to: RouteLocationRaw
  note: string
}

// Gom mọi section của chương và trang tài liệu.
const all = computed(() => [
  // Giữ ghi chú cũ sau khi chuyển trang đối chiếu vào các chương Java.
  ...['Bức tranh lớn', 'Cú pháp tương đương', 'Khác biệt dễ vấp', 'Điểm giống nhau', 'Hệ sinh thái QA'].map(
    (title, i) => ({
      s: { id: 'jsts-s' + (i + 1), title, exercises: [] },
      where: 'Đối chiếu JS/TS · đã chuyển vào bài học',
      to: { name: 'chapter', params: { id: ['ch01', 'ch01', 'ch02', 'ch04', 'ch11'][i] } },
    }),
  ),
  ...getChapters().flatMap((c) =>
    c.sections.map((s) => ({
      s,
      where: `Chương ${c.order} · ${c.title}`,
      to: { name: 'chapter', params: { id: c.id }, hash: '#' + s.id },
    })),
  ),
  ...getPages().flatMap((p) =>
    p.sections.map((s) => ({
      s,
      where: p.title,
      to: { name: 'page', params: { id: p.id }, hash: '#' + s.id },
    })),
  ),
])
const items = computed<Entry[]>(() =>
  all.value
    .filter(({ s }) => progress.isBookmarked(s.id))
    .map(({ s, where, to }) => ({ id: s.id, title: s.title, where, to, note: progress.getNote(s.id) })),
)
const notes = computed<Entry[]>(() =>
  all.value.flatMap(({ s, where, to }) => [
    ...(progress.getNote(s.id) && !progress.isBookmarked(s.id)
      ? [{ id: s.id, title: s.title, where, to, note: progress.getNote(s.id) }]
      : []),
    ...s.exercises
      .filter((e) => progress.getNote(e.id))
      .map((e) => ({
        id: e.id,
        title: e.title,
        where,
        to: { ...to, hash: '#' + e.id },
        note: progress.getNote(e.id),
      })),
  ]),
)
const groups = computed(() => [
  { title: 'Đã đánh dấu', entries: items.value },
  { title: items.value.length ? 'Ghi chú khác' : 'Ghi chú', entries: notes.value },
])
const prompts = computed(() =>
  bank
    .flatMap((t) => t.questions.map((q) => ({ ...q, topic: t.id, id: t.id + '-' + q.key })))
    .filter((q) => progress.saved.includes(q.id)),
)
const resetAll = () => {
  if (window.confirm('Xóa tiến độ, Roadmap, câu đã lưu và ghi chú trên máy này?')) {
    if (syncEnabled) paused.value = true
    localStorage.removeItem('qa-git-base')
    progress.reset()
    localStorage.removeItem('qa-sync-base')
  }
}
</script>

<template>
  <div class="library">
    <h1 class="page-title">Đánh dấu và ghi chú</h1>
    <p class="page-sub">Các mục bạn lưu trên trình duyệt này.</p>
    <section v-for="group in groups" :key="group.title">
      <template v-if="group.entries.length">
        <h2>
          {{ group.title }} <small>{{ group.entries.length }}</small>
        </h2>
        <div v-for="it in group.entries" :key="it.id" class="saved-row">
          <RouterLink :to="it.to">
            <strong>{{ it.title }}</strong>
            <small>{{ it.where }}</small>
            <p v-if="it.note">{{ it.note }}</p>
          </RouterLink>
          <Button
            v-if="progress.isBookmarked(it.id)"
            text
            icon="pi pi-bookmark-fill"
            :aria-label="'Bỏ đánh dấu ' + it.title"
            v-tooltip.top="'Bỏ đánh dấu'"
            @click="progress.toggleBookmark(it.id)"
          />
        </div>
      </template>
    </section>
    <section v-if="prompts.length">
      <h2>Phỏng vấn · Luyện lại</h2>
      <div class="saved-row" v-for="q in prompts" :key="q.id">
        <RouterLink :to="'/phong-van/' + q.topic + '/' + q.id"
          ><strong>{{ q.en }}</strong
          ><small>{{ q.vi }}</small></RouterLink
        >
        <Button
          text
          icon="pi pi-bookmark-fill"
          :aria-label="'Bỏ lưu ' + q.vi"
          @click="progress.saved = progress.saved.filter((id) => id !== q.id)"
        />
      </div>
    </section>
    <div v-if="!items.length && !notes.length && !prompts.length" class="intro">
      <h2>Chưa có mục nào được lưu</h2>
      <p>
        Chọn biểu tượng dấu trang cạnh tiêu đề để lưu một phần bài học. Ghi chú trong bài tập cũng sẽ xuất
        hiện ở đây.
      </p>
      <RouterLink to="/">Xem lộ trình học</RouterLink>
    </div>
    <BackupPanel />
    <details
      v-if="
        progress.saved.length ||
        Object.keys(progress.roadmap).length ||
        Object.keys(progress.reviews).length ||
        Object.values(progress.data).some((bucket) => Object.keys(bucket).length)
      "
    >
      <summary>Dữ liệu học tập</summary>
      <Button
        label="Xóa tiến độ, Roadmap, câu đã lưu và ghi chú trên máy này"
        severity="danger"
        text
        @click="resetAll"
      />
    </details>
  </div>
</template>

<style scoped>
.library {
  width: 100%;
}
h2 {
  margin: 32px 0 0;
  padding-bottom: 10px;
  font-size: 21px;
  border-bottom: 2px solid var(--text);
}
small,
details {
  color: var(--secondary);
  font-size: 14px;
  font-weight: 400;
}
h2 small {
  margin-left: 6px;
}
.saved-row {
  display: flex;
  align-items: center;
  border-bottom: 1px solid var(--line);
}
.saved-row:hover {
  background: var(--primary-soft);
}
.saved-row a {
  color: inherit;
  flex: 1;
  padding: 16px 8px;
  text-decoration: none;
  overflow-wrap: anywhere;
}
.saved-row small {
  display: block;
}
.saved-row p {
  margin: 6px 0 0;
  white-space: pre-wrap;
}
details {
  margin-top: 48px;
}
summary {
  cursor: pointer;
}
</style>
