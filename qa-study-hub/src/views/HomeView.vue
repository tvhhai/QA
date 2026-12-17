<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink } from 'vue-router'
import { getChapters, getPages } from '@/content'
import { PAGE_GROUPS } from '@/content/nav'
import { useProgress } from '@/stores/progress'

const progress = useProgress()
const chapters = getChapters()
const lessons = computed(() => chapters.map(c => ({ ...c, ...progress.chapterProgress(c) })))
const resume = computed(() => lessons.value.find(c => c.done < c.total))
const completed = computed(() => lessons.value.filter(c => c.done === c.total).length)
const pages = getPages()
const coach = PAGE_GROUPS.map(g => ({
  ...g, pages: pages.filter(p => p.group === g.id),
})).filter(g => g.pages.length)
</script>

<template>
  <div class="course">
    <h1>QA Automation và FDE</h1>
    <p>Luyện Java, XPath và Playwright. Dùng bài kiểm thử để đánh giá sản phẩm trước khi triển khai cho người dùng.</p>
    <div class="actions">
      <RouterLink v-if="resume" class="start" :to="{ name: 'chapter', params: { id: resume.id } }">
        {{ completed || resume.done ? 'Tiếp tục' : 'Bắt đầu' }} chương {{ resume.order }}
        <i class="pi pi-arrow-right" aria-hidden="true"></i>
      </RouterLink>
      <strong v-else>Bạn đã hoàn thành tất cả các chương.</strong>
      <RouterLink to="/phong-van">Phỏng vấn Anh – Việt</RouterLink>
      <RouterLink to="/tai-lieu/m2-tra-nhanh">Thử XPath</RouterLink>
      <RouterLink to="/on-nhanh">Ôn nhanh 5 câu</RouterLink>
      <RouterLink to="/cheatsheet">Tra cứu nhanh</RouterLink>
      <RouterLink :to="{ hash: '#resources' }">Tài liệu Automation</RouterLink>
    </div>

    <nav class="paths" aria-label="Lộ trình học">
      <RouterLink to="/roadmap"><strong>Roadmap QA</strong><span>Từ frontend đến kiểm thử tự động, CI và đánh giá AI.</span></RouterLink>
      <RouterLink to="/roadmap/fde"><strong>Học FDE song song</strong><span>Làm rõ nhu cầu, tích hợp dữ liệu, triển khai và đo hiệu quả.</span></RouterLink>
    </nav>
    <div class="heading">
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
.paths { display: grid; grid-template-columns: repeat(auto-fit, minmax(min(100%, 280px), 1fr)); gap: 16px; margin-bottom: 32px; }
.paths a { display: grid; gap: 4px; text-decoration: none; color: var(--primary); padding: 16px; border-radius: var(--radius); border: 1px solid var(--line); background: var(--card); }
.paths a:hover { border-color: var(--primary); }
.paths span { color: var(--secondary); font-size: 14px; }
.course { width: 100%; line-height: 1.5; }
h1 { font-size: clamp(28px, 4vw, 38px); letter-spacing: -.03em; margin: 0; }
h2 { font-size: 21px; margin: 0; }
p { margin: 4px 0 0; color: var(--secondary); }
.actions, .heading { display: flex; align-items: center; gap: 12px 22px; flex-wrap: wrap; }
.actions { margin: 22px 0 36px; font-size: 15px; font-weight: 600; text-underline-offset: 4px; }
.start { background: var(--brand); color: var(--on-brand); border-radius: 7px; padding: 11px 17px; text-decoration: none; }
.start:hover { background: var(--brand-hover); }
.start i { margin-left: 8px; font-size: 13px; }
.heading { justify-content: space-between; }
ol { list-style: none; padding: 0; margin: 12px 0 40px; border-top: 2px solid var(--text); }
.lesson { display: grid; grid-template-columns: 3ch 1fr auto; align-items: baseline; gap: 16px; padding: 18px 8px; border-bottom: 1px solid var(--line); color: inherit; text-decoration: none; }
.lesson:hover, .lesson:focus-visible { background: var(--primary-soft); }
.number { color: var(--primary); font: 600 15px var(--font-mono); }
.lesson p { font-size: 14px; }
small { color: var(--secondary); font-size: 14px; }
b { display: block; color: var(--primary); text-align: right; }
@media (max-width: 700px) {
  .lesson { grid-template-columns: 3ch 1fr; gap: 6px; padding: 16px 0; }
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
