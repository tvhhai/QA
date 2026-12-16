<script setup lang="ts">
import { computed, ref } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { useStorage } from '@vueuse/core'
import { sections, phases, skills, fdeSkills, checklists, roadmapPath } from '@/content/roadmap'
import { renderMd } from '@/lib/markdown'

const route = useRoute()
const current = computed(() => sections.find(s => s.id === route.params.tab) ?? sections[0])
const body = computed(() => renderMd(current.value.body))
const checklist = computed(() => checklists[current.value.id])
const state = useStorage<Record<string, boolean | number>>('qa-hub-roadmap-v1', {})
const tasks = phases.map(p => [...p.tasks, p.fde])
const completed = computed(() => tasks.map((list, i) =>
  list.filter((_, j) => state.value[phases[i].id + '_' + j]).length))
const total = tasks.flat().length
const done = computed(() => completed.value.reduce((a, b) => a + b, 0))
const initial = tasks.findIndex((list, i) => list.length !== completed.value[i])
const expanded = ref(initial < 0 ? 0 : initial)
const levels = ['Chưa học', 'Đang học', 'Dùng được', 'Thành thạo']
const priority: Record<string, string> = { must: 'Ưu tiên', should: 'Nên học', later: 'Học sau' }
const groups = computed(() => current.value.id === 'fde' ? fdeSkills : skills)
const ratingKey = (g: number, i: number) => current.value.id + '-' + g + '-' + i
const focusSkills = computed(() => groups.value.flatMap((group, g) =>
  group.items.flatMap((item, i) => current.value.id === 'fde' || item[1] === 'must' ? [ratingKey(g, i)] : [])))
const mastered = computed(() => focusSkills.value.filter(key => Number(state.value[key]) >= 2).length)
const links = [
  [['Cài đặt', '/roadmap/setup'], ['Dự án FDE', '/roadmap/fde']],
  [['Thiết kế test', '/roadmap/testing'], ['XPath', '/tai-lieu/m2-tra-nhanh'], ['Playwright', '/tai-lieu/m3-tong-quan']],
  [['Kỹ năng QA', '/roadmap/skills'], ['Ôn nhanh', '/on-nhanh']],
  [['Đánh giá AI và FDE', '/roadmap/fde']],
  [['So sánh các hướng', '/roadmap/directions']],
]
</script>

<template>
  <div class="roadmap">
    <h1 class="page-title">Roadmap QA &amp; FDE</h1>
    <p class="page-sub">Từ frontend đến QA Automation và đánh giá AI. Học FDE song song trên cùng một dự án.</p>
    <nav aria-label="Nội dung roadmap">
      <RouterLink v-for="s in sections" :key="s.id" :to="roadmapPath(s.id)"
        :class="{ selected: s.id === current.id }">{{ s.title }}</RouterLink>
    </nav>

    <template v-if="current.id === 'plan'">
      <div class="summary">
        <h2>Kế hoạch học tập</h2>
        <span>{{ done }} / {{ total }} việc đã xong</span>
      </div>
      <progress :max="total" :value="done" aria-label="Tiến độ lộ trình"></progress>
      <p class="muted">Các mốc thời gian là gợi ý. Chọn một giai đoạn để xem việc cần làm và tiêu chí hoàn thành.</p>
      <section v-for="(p, i) in phases" :key="p.id">
        <button class="phase" type="button" :aria-expanded="expanded === i" @click="expanded = expanded === i ? -1 : i">
          <span>{{ p.time }}</span><strong>{{ p.title }}</strong>
          <small>{{ completed[i] }}/{{ tasks[i].length }}</small>
          <i :class="expanded === i ? 'pi pi-chevron-down' : 'pi pi-chevron-right'" aria-hidden="true"></i>
        </button>
        <div v-if="expanded === i" class="detail">
          <p>{{ p.goal }}</p>
          <label v-for="(task, j) in tasks[i]" :key="j" :class="{ parallel: j === p.tasks.length }">
            <input type="checkbox" v-model="state[p.id + '_' + j]" />
            <span><b v-if="j === p.tasks.length">FDE · </b>{{ task }}</span>
          </label>
          <p><strong>Tiêu chí hoàn thành</strong><br />{{ p.done }}</p>
          <div class="links">
            <RouterLink v-for="[name, path] in links[i]" :key="path" :to="path">{{ name }}</RouterLink>
          </div>
        </div>
      </section>
    </template>
    <template v-else>
      <h2>{{ current.title }}</h2>
      <div v-if="body" class="prose" v-html="body"></div>
      <template v-if="current.id === 'skills' || current.id === 'fde'">
        <h3>Tự đánh giá</h3>
        <p v-if="current.id === 'skills'" class="muted">T1 là tháng đầu tiên trong kế hoạch. Ưu tiên các kỹ năng dùng được ngay trong dự án.</p>
        <p class="muted">{{ mastered }} / {{ focusSkills.length }} kỹ năng {{ current.id === 'fde' ? 'FDE' : 'ưu tiên' }} ở mức dùng được trở lên.</p>
        <details v-for="(group, g) in groups" :key="group.group" :open="g === 0">
          <summary>{{ group.group }}</summary>
          <label v-for="(item, i) in group.items" :key="item[0]" class="skill">
            <span>{{ item[0] }}<small>{{ item[2] ? priority[item[1]] + ' · ' + item[2] : item[1] }}</small></span>
            <select :value="state[ratingKey(g, i)] ?? 0" @change="state[ratingKey(g, i)] = Number(($event.target as HTMLSelectElement).value)">
              <option v-for="(level, n) in levels" :key="level" :value="n">{{ level }}</option>
            </select>
          </label>
        </details>
      </template>
      <section v-if="checklist">
        <h3>{{ checklist.title }}</h3>
        <label v-for="(task, i) in checklist.tasks" :key="task">
          <input type="checkbox" v-model="state[current.id + '_' + i]" />{{ task }}
        </label>
        <div class="links">
          <RouterLink v-if="current.id === 'setup'" to="/chuong/ch01">Mở chương Java đầu tiên</RouterLink>
          <RouterLink v-else to="/on-nhanh">Ôn thiết kế test</RouterLink>
        </div>
      </section>
    </template>
    <p class="muted">Tiến độ và mức tự đánh giá được lưu trên trình duyệt này.</p>
  </div>
</template>

<style scoped>
.roadmap { max-width: 960px; margin: auto; overflow-wrap: anywhere; }
nav, .links, .summary { display: flex; flex-wrap: wrap; align-items: baseline; gap: 6px 20px; }
nav { margin: 20px 0 26px; border-bottom: 1px solid var(--line); }
nav a { padding: 9px 0; color: var(--secondary); font-size: 15px; text-decoration: none; }
nav a.selected { box-shadow: inset 0 -2px; font-weight: 600; }
nav a:hover, nav a.selected, .phase span, b { color: var(--primary); }
.summary { justify-content: space-between; }
h2 { margin: 0; font-size: 23px; }
.summary span, .muted, small { font-size: 14px; color: var(--secondary); }
progress { width: 100%; height: 8px; accent-color: var(--primary); }
section, details { border-bottom: 1px solid var(--line); }
.phase { display: grid; width: 100%; grid-template-columns: 115px 1fr auto 16px; gap: 12px; align-items: center; text-align: left; padding: 16px 8px; background: transparent; color: inherit; font: inherit; border: 0; cursor: pointer; }
.phase:hover, summary:hover { background: var(--primary-soft); }
.phase span, .phase i { font-size: 14px; }
.detail { background: var(--card); border: 1px solid var(--line); border-radius: var(--radius); padding: 0 20px; margin-bottom: 18px; }
label { display: flex; gap: 12px; padding: 9px 0; align-items: flex-start; cursor: pointer; line-height: 1.55; }
input { margin: 4px 0 0; width: 17px; height: 17px; flex: none; accent-color: var(--primary); }
input:checked + span { color: var(--secondary); text-decoration: line-through; }
.parallel { border-top: 1px solid var(--line); margin-top: 8px; padding-top: 16px; }
.links { margin-bottom: 18px; font-size: 15px; text-underline-offset: 4px; }
summary { font-weight: 600; cursor: pointer; padding: 14px 4px; }
.skill { justify-content: space-between; align-items: center; border-top: 1px solid var(--line); }
small { display: block; }
select { font: inherit; font-size: 14px; padding: 8px; border-radius: 6px; border: 1px solid var(--line); color: inherit; background: var(--card); }
@media (max-width: 650px) {
  .phase { grid-template-columns: 1fr auto 16px; gap: 4px 10px; }
  .phase span { grid-column: 1 / -1; }
  .detail { padding: 0 12px; }
  .skill { display: grid; gap: 6px; }
  nav { gap: 0 16px; }
}
</style>
