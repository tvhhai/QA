<script setup lang="ts">
import { computed, ref } from 'vue'
import { useIntervalFn } from '@vueuse/core'
import { getChapters, getPages } from '@/content'
import { useProgress } from '@/stores/progress'
import { usePrefs } from '@/stores/prefs'
import { cards } from '@/features/review/cards'

const progress = useProgress()
const prefs = usePrefs()
const now = ref(Date.now())
useIntervalFn(() => (now.value = Date.now()), 30000)
const chapters = getChapters()
const pages = getPages()
const lessons = [...chapters, ...pages]
const resume = computed(() => {
  const [path, hash] = progress.resume.split('#')
  const last = lessons.find((x) => x.id === path.split('/').pop())
  const item = last ?? chapters.find((c) => progress.chapterProgress(c).percent < 100) ?? pages[0]
  const section =
    item.sections.find((s) => s.id === hash) ?? item.sections.find((s) => !progress.isSectionDone(s.id))
  const url = (chapters.some((c) => c.id === item.id) ? '/chuong/' : '/tai-lieu/') + item.id
  return {
    title: item.title,
    section: section?.title,
    href:
      url +
      (section && (hash || (!last && progress.sectionsProgress(item.sections.map((s) => s.id)).done))
        ? '#' + section.id
        : ''),
    pct: progress.sectionsProgress(item.sections.map((s) => s.id)),
    started: !!last,
  }
})
const tracks = computed(() =>
  [
    { label: 'Java', to: '#java', ids: chapters.flatMap((c) => c.sections.map((s) => s.id)) },
    ...['XPath', 'Playwright', 'API Testing', 'QA căn bản'].map((label, i) => {
      const list = pages.filter((p) => p.group === ['m2', 'm3', 'm4', 'foundation'][i])
      return { label, to: '/tai-lieu/' + list[0].id, ids: list.flatMap((p) => p.sections.map((s) => s.id)) }
    }),
  ].map((t) => ({ ...t, ...progress.sectionsProgress(t.ids) })),
)
const due = computed(() => cards.filter((c) => (progress.reviews[c.id]?.due ?? 0) <= now.value))
const weak = computed(() => [
  ...new Set(due.value.filter((c) => progress.reviews[c.id]?.due === 0).map((c) => c.topic)),
])
</script>
<template>
  <header>
    <h1>Hôm nay học gì?</h1>
    <div class="mode" role="group" aria-label="Cách đọc bài">
      <button :aria-pressed="!prefs.frontend" @click="prefs.frontend = false">Mới bắt đầu</button>
      <button :aria-pressed="prefs.frontend" @click="prefs.frontend = true">Đã biết JS/TS</button>
    </div>
  </header>
  <div class="today">
    <section class="focus">
      <span>{{ resume.started ? 'Bài đang đọc' : 'Bài học đề xuất' }}</span>
      <h2>{{ resume.title }}</h2>
      <p>{{ resume.section }}</p>
      <div class="segments" aria-hidden="true">
        <i v-for="n in resume.pct.total" :key="n" :class="{ filled: n <= resume.pct.done }"></i>
      </div>
      <small>Đã đọc {{ resume.pct.done }} / {{ resume.pct.total }} phần</small>
      <RouterLink class="continue" :to="resume.href"
        >{{ resume.started ? 'Đọc tiếp' : 'Bắt đầu học' }} <i class="pi pi-arrow-right"></i
      ></RouterLink>
    </section>
    <div class="queue">
      <RouterLink to="/on-nhanh">
        <i class="pi pi-history"></i>
        <div>
          <b>Ôn nhanh</b>
          <p>{{ due.length }} câu mới hoặc đến hạn</p>
          <small v-if="weak.length">Cần ôn thêm · {{ weak.join(', ') }}</small>
        </div>
        <i class="pi pi-angle-right"></i>
      </RouterLink>
      <RouterLink :to="progress.saved.length ? '/phong-van/saved' : '/phong-van'">
        <i class="pi pi-microphone"></i>
        <div>
          <b>Phỏng vấn Anh – Việt</b>
          <p>
            {{
              progress.saved.length
                ? progress.saved.length + ' câu đã lưu để luyện lại'
                : 'Tập nói với ba từ khóa mỗi câu'
            }}
          </p>
        </div>
        <i class="pi pi-angle-right"></i>
      </RouterLink>
    </div>
    <section class="reading">
      <h2>Tiến độ đọc</h2>
      <div class="tracks">
        <RouterLink v-for="t in tracks" :key="t.label" :to="t.to">
          <b>{{ t.label }}</b><progress :aria-label="t.label" :value="t.done" :max="t.total"></progress>
          <span>{{ t.done }} / {{ t.total }}</span>
        </RouterLink>
      </div>
    </section>
  </div>
  <nav>
    <RouterLink to="/roadmap">Roadmap QA</RouterLink>
    <RouterLink to="/roadmap/fde">Học FDE</RouterLink>
    <RouterLink to="/cheatsheet">Cheatsheet</RouterLink>
    <RouterLink to="#resources">Automation Coach</RouterLink>
  </nav>
</template>
<style scoped>
header,
nav,
.mode {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 10px;
}
header {
  justify-content: space-between;
  margin-bottom: 12px;
}
h1,
h2,
p {
  margin: 0;
}
h1 {
  font-size: var(--title-size);
  letter-spacing: -0.045em;
}
h2 {
  font-size: 20px;
  letter-spacing: -0.025em;
}
.mode {
  background: var(--card);
  border: 1px solid var(--line);
  border-radius: 9px;
  gap: 0;
  padding: 3px;
}
button {
  background: none;
  color: var(--secondary);
  font: 600 14px var(--font-sans);
  border: 0;
  padding: 7px 10px;
  border-radius: 6px;
  cursor: pointer;
}
[aria-pressed='true'] {
  color: var(--primary);
  background: var(--primary-soft);
}
.today {
  display: grid;
  grid-template-columns: 1.3fr 1fr;
  border: 1px solid var(--line);
  border-radius: 9px;
  overflow: hidden;
  background: var(--card);
}
.focus {
  background: var(--primary-soft);
  padding: var(--space);
  display: flex;
  flex-direction: column;
  align-items: start;
}
.focus span {
  color: var(--primary);
  font-size: 14px;
  font-weight: 600;
}
.focus h2 {
  font-size: 20px;
  margin: 4px 0;
  line-height: 1.35;
}
p,
small,
.tracks span {
  color: var(--secondary);
  font-size: 14px;
}
.segments {
  display: flex;
  gap: 4px;
  width: 100%;
  margin: 12px 0 4px;
}
.segments i {
  flex: 1;
  height: 6px;
  background: color-mix(in srgb, var(--primary) 17%, var(--card));
  border-radius: 3px;
}
.segments .filled {
  background: var(--primary);
}
a {
  text-decoration: none;
  font-size: 15px;
  font-weight: 600;
}
a:hover {
  text-decoration: underline;
  text-underline-offset: 4px;
}
.continue {
  display: flex;
  align-items: center;
  gap: 14px;
  background: var(--primary);
  color: var(--on-primary);
  margin-top: 10px;
  border-radius: 8px;
  padding: 8px 14px;
}
.queue {
  display: grid;
  grid-template-rows: 1fr 1fr;
}
.queue a,
.tracks a {
  display: grid;
  align-items: center;
  gap: 16px;
  color: var(--text);
  grid-template-columns: auto 1fr auto;
  padding: var(--space);
  font-weight: 400;
}
.queue i {
  color: var(--primary);
  font-size: 19px;
}
.queue b {
  font-size: 15px;
}
.queue p {
  margin-top: 2px;
}
.queue a + a,
.tracks a + a {
  border-top: 1px solid var(--line);
}
.queue a:hover,
.tracks a:hover {
  background: var(--code-chip);
  text-decoration: none;
  color: var(--primary);
}
nav {
  gap: 12px 26px;
  margin: 10px 0 18px;
}
.tracks {
  margin-top: 3px;
  background: var(--card);
  overflow: hidden;
}
.tracks a {
  grid-template-columns: 100px 1fr 60px;
  padding: 5px 0;
  font-size: 14px;
}
.tracks span {
  text-align: right;
  font-variant-numeric: tabular-nums;
}
progress {
  width: 100%;
  height: 6px;
  accent-color: var(--primary);
  border: none;
  background: var(--line);
  border-radius: 9px;
  overflow: hidden;
}
progress::-webkit-progress-bar {
  background: var(--line);
}
progress::-webkit-progress-value {
  background: var(--primary);
}
.reading {
  grid-column: 1/-1;
  padding: 10px var(--space);
  border-top: 1px solid var(--line);
}
.reading h2 {
  font-size: 15px;
}
@container (min-width: 960px) {
  .today {
    grid-template-columns: 1.12fr 1fr 1.15fr;
  }
  .reading {
    grid-column: auto;
    border-top: none;
    border-left: 1px solid var(--line);
  }
  .focus {
    justify-content: center;
  }
  .continue {
    font-size: 14px;
  }
  .tracks a {
    gap: 8px;
  }
}
@media (max-width: 760px) {
  .today {
    grid-template-columns: 1fr;
  }
  .tracks a {
    grid-template-columns: 105px 1fr 60px;
    gap: 6px;
    padding: 12px;
    font-size: 14px;
  }
}
</style>
