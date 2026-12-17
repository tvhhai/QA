<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink } from 'vue-router'
import { getChapters, getPages } from '@/content'
import { PAGE_GROUPS } from '@/content/nav'
import { useProgress } from '@/stores/progress'

import TodayPanel from '@/features/dashboard/TodayPanel.vue'
const progress = useProgress()
const chapters = getChapters()
const lessons = computed(() => chapters.map(c => ({ ...c, ...progress.chapterProgress(c) })))
const completed = computed(() => lessons.value.filter(c => c.done === c.total).length)
const pages = getPages()
const coach = PAGE_GROUPS.map(g => ({
  ...g, pages: pages.filter(p => p.group === g.id),
})).filter(g => g.pages.length)
</script>

<template>
  <div class="course">
    <TodayPanel />
    <div class="heading" id="java">
      <h2>Lộ trình Java</h2>
      <small>Đã xong {{ completed }}/{{ chapters.length }} chương</small>
    </div>
    <ol>
      <li v-for="c in lessons" :key="c.id">
        <RouterLink class="lesson" :to="{ name: 'chapter', params: { id: c.id } }">
          <span class="number">{{ String(c.order).padStart(2, '0') }}</span>
          <div>
            <strong>{{ c.title }}</strong>
            <p>{{ c.summary }}</p>
          </div>
          <small>{{ c.time }} · {{ c.exerciseCount }} bài tập
            <b v-if="c.done">{{ c.done === c.total ? 'Hoàn thành' : c.percent + '%' }}</b>
          </small>
        </RouterLink>
      </li>
    </ol>

    <h2 id="resources" tabindex="-1">Tài liệu Automation</h2>
    <div class="coach-grid">
      <div v-for="g in coach" :key="g.id" class="coach-card">
        <h3><i :class="g.icon"></i> {{ g.label }}</h3>
        <RouterLink v-for="p in g.pages" :key="p.id" :to="{ name: 'page', params: { id: p.id } }" class="coach-link">
          <i :class="p.icon"></i><span>{{ p.navTitle }}</span><small>{{ p.minutes }} phút</small>
        </RouterLink>
      </div>
    </div>

  </div>
</template>

<style scoped>
.course { container-type:inline-size;max-width:1360px;margin:auto; line-height: 1.5; }

h2 { font-size: 18px; margin: 0; }
p { margin: 1px 0 0; color: var(--secondary); }
.heading { display: flex; align-items: center; gap: 12px 22px; flex-wrap: wrap; }
.heading { justify-content: space-between; }
ol { list-style: none; padding: 0; margin: 6px 0 20px; border-top: 1px solid var(--line); }
.lesson { display: grid; grid-template-columns: 3ch 1fr auto; align-items: baseline; gap: 16px; padding: 8px 6px; border-bottom: 1px solid var(--line); color: inherit; text-decoration: none; }
.lesson:hover, .lesson:focus-visible { background: var(--primary-soft); }
.number { color: var(--primary); font: 600 15px var(--font-mono); }
.lesson p { font-size: 14px; }
small { color: var(--secondary); font-size: 14px; }
b { display: block; color: var(--primary); text-align: right; }
@media (max-width: 700px) {
  .lesson { grid-template-columns: 3ch 1fr; gap: 6px; padding: 10px 0; }
  .lesson small { grid-column: 2; }
  b { display: inline; margin-left: 8px; }
}
.coach-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(min(100%, 260px), 1fr)); gap: 14px; margin-top: 14px; align-items: start; }
.coach-card { background: var(--card); border: 1px solid var(--line); border-radius: var(--radius); padding: 14px 16px; }
.coach-card h3 { margin: 0 0 8px; font-size: 15px; display: flex; gap: 8px; align-items: center; }
.coach-card h3 i { color: var(--primary); }
.coach-link { display: flex; gap: 10px; align-items: center; padding: 6px 8px; border-radius: 8px; text-decoration: none; color: var(--text); font-size: 14px; }
.coach-link:hover { background: var(--primary-soft); }
.coach-link i { color: var(--secondary); font-size: 12px; }
.coach-link span { flex: 1; }
.coach-link small { color: var(--secondary); font-variant-numeric: tabular-nums; }

</style>
