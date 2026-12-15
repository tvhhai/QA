<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink, useRouter } from 'vue-router'
import ProgressBar from 'primevue/progressbar'
import Button from 'primevue/button'
import Tag from 'primevue/tag'
import G6Diagram from '@/components/G6Diagram.vue'
import { getChapters, getPages } from '@/content'
import { PAGE_GROUPS } from '@/content/nav'
import type { DiagramSpec } from '@/lib/diagrams'
import { useProgress } from '@/stores/progress'

const router = useRouter()
const progress = useProgress()
const chapters = getChapters()

const sums = computed(() => {
  let done = 0, total = 0, exs = 0
  for (const c of chapters) {
    const p = progress.chapterProgress(c)
    done += p.done; total += p.total; exs += c.exerciseCount
  }
  return { done, total, exs, pct: total ? Math.round((done / total) * 100) : 0 }
})
const coach = PAGE_GROUPS.map((g) => ({ ...g, pages: getPages().filter((p) => p.group === g.id) })).filter((g) => g.pages.length)
const resume = computed(() => chapters.find((c) => progress.chapterProgress(c).percent < 100) || chapters[0])

// Lộ trình = đồ thị G6 bố cục "rắn" 3 hàng, tô màu theo tiến độ; bấm vào ô để mở chương.
const POS: Record<string, [number, number]> = { ch01: [0, 0], ch02: [1, 0], ch03: [2, 0], ch04: [3, 0], ch05: [3, 1], ch06: [2, 1], ch07: [1, 1], ch08: [0, 1], ch09: [0, 2], ch10: [1, 2], ch11: [2, 2], ch12: [3, 2], ch13: [3, 3], ch14: [2, 3], ch15: [1, 3] }
const roadmap = computed<DiagramSpec>(() => ({
  height: 445, interactive: true,
  nodes: chapters.map((c) => {
    const p = progress.chapterProgress(c).percent
    const [col, row] = POS[c.id] || [0, 0]
    return { id: c.id, label: `${c.order}. ${c.short || c.title}\n${p}%`, kind: p === 100 ? ('green' as const) : p > 0 ? ('main' as const) : ('blue' as const), w: 190, x: 110 + col * 235, y: 50 + row * 115 }
  }),
  edges: chapters.slice(1).map((c, i) => ({ s: chapters[i].id, t: c.id, label: '' })),
}))
const open = (id: string) => router.push({ name: 'chapter', params: { id } })
</script>

<template>
  <div>
    <section class="hero">
      <h1>Ôn Java trong {{ chapters.length }} chương</h1>
      <p>Tài liệu ngắn gọn + bài tập chạy code thật (in kết quả ra màn hình) + output từng ví dụ, viết cho người học QA (Automation) — đọc vừa đủ để cầm được Playwright + JUnit.</p>
      <div class="hero-stats">
        <div class="stat"><b>{{ chapters.length }}</b><span>chương</span></div>
        <div class="stat"><b>{{ sums.exs }}</b><span>bài tập chạy thử</span></div>
        <div class="stat"><b>{{ sums.pct }}%</b><span>tiến độ của bạn</span></div>
      </div>
      <div class="hero-actions">
        <Button :label="sums.done ? `Tiếp tục: ${resume.title}` : 'Bắt đầu chương 1'" icon="pi pi-play" severity="contrast" raised @click="open(resume.id)" />
        <RouterLink to="/cheatsheet" style="text-decoration:none"><Button label="Cheatsheet" icon="pi pi-bolt" variant="outlined" severity="contrast" /></RouterLink>
      </div>
    </section>

    <section class="panel">
      <h2>Lộ trình học</h2>
      <p class="sub">Mỗi ô là một chương, mũi tên là thứ tự nên học. <b>Bấm vào ô</b> để mở chương. Màu: <Tag value="chưa học" severity="info" /> <Tag value="đang học" severity="warn" /> <Tag value="hoàn thành" severity="success" /></p>
      <G6Diagram :data="roadmap" caption="Lộ trình chương học (tự cập nhật theo tiến độ)" @node-click="open" />
    </section>

    <h2 class="home-h2">Tài liệu Automation Coach</h2>
    <div class="coach-grid">
      <div v-for="g in coach" :key="g.id" class="coach-card">
        <h3><i :class="g.icon"></i> {{ g.label }}</h3>
        <RouterLink v-for="p in g.pages" :key="p.id" :to="{ name: 'page', params: { id: p.id } }" class="coach-link">
          <i :class="p.icon"></i><span>{{ p.navTitle }}</span><small>{{ p.minutes }}'</small>
        </RouterLink>
      </div>
    </div>

    <h2 class="home-h2">Tất cả chương Java</h2>
    <div class="chapter-grid">
      <RouterLink v-for="c in chapters" :key="c.id" :to="{ name: 'chapter', params: { id: c.id } }" class="ch-card">
        <div style="display:flex;gap:12px;align-items:center">
          <span class="ch-icon"><i :class="c.icon"></i></span>
          <div><small style="color:var(--accent);font-weight:800">CHƯƠNG {{ c.order }}</small><h3>{{ c.title }}</h3></div>
        </div>
        <p>{{ c.summary }}</p>
        <div class="meta"><span><i class="pi pi-clock"></i> {{ c.time }}</span><span><i class="pi pi-list-check"></i> {{ c.exerciseCount }} bài</span></div>
        <ProgressBar :value="progress.chapterProgress(c).percent" :showValue="false" style="height:6px" />
      </RouterLink>
    </div>
  </div>
</template>
