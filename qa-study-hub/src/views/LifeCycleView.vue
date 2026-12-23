<script setup lang="ts">
import { computed, nextTick, ref } from 'vue'
import { lessons, type Step } from '@/content/lifecycle'
import { useRoute } from 'vue-router'
import { cycleIds, entryById, practicePath } from '@/features/interview/catalog'
import RecallActions from '@/features/interview/RecallActions.vue'
import SpeakingPractice from '@/features/interview/SpeakingPractice.vue'

const lanes = [
  { id: 'sdlc', hint: 'Sản phẩm thay đổi thế nào?', steps: ['need', 'design', 'build', 'test', 'release'] },
  { id: 'stlc', hint: 'QA làm gì trong dự án?', steps: ['ticket', 'plan', 'cases', 'execute', 'finish'] },
  { id: 'bug', hint: 'Khi test không đạt', steps: ['report', 'triage', 'fix', 'retest'] },
] as const
const step = String(useRoute().query.step)
const selected = ref<Step>(Object.prototype.hasOwnProperty.call(lessons, step) ? (step as Step) : 'overview')
const entry = computed(() => entryById(cycleIds[selected.value]))
const current = computed(() => lessons[selected.value])
const answer = computed(() => current.value.lines.map((line) => line[1]).join(' '))
const recall = ref(false)
const peek = ref(false)
const showVi = ref(true)
const visible = computed(() => !recall.value || peek.value)
const map = ref<HTMLElement>()
const detail = ref<HTMLElement>()
const history = ref<Step[]>([])
function previous() {
  const id = history.value.pop()
  if (id) choose(id, true)
}
function choose(id: Step, back = false) {
  if (selected.value !== id && !back) history.value.push(selected.value)
  selected.value = id
  peek.value = false
  nextTick(() => {
    detail.value?.scrollTo(0, 0)
    if (detail.value && map.value && detail.value.offsetTop > map.value.offsetTop + 50)
      detail.value.scrollIntoView({ block: 'start' })
  })
}
function toggle() {
  recall.value = !recall.value
  peek.value = false
}
</script>

<template>
  <div class="cycle">
    <header>
      <h1>Life Cycle</h1>
      <RouterLink :to="{ path: '/phong-van', query: { q: entry.id } }">Tra nhanh</RouterLink>
      <RouterLink :to="practicePath(entry.progressId)">Luyện nói</RouterLink>
      <RouterLink to="/phong-van/saved">Đã lưu</RouterLink>
      <div class="actions">
        <button :aria-pressed="showVi" @click="showVi = !showVi">Dịch Việt</button>
        <button :aria-pressed="recall" @click="toggle"><i class="pi pi-microphone"></i> Tự kể</button>
      </div>
    </header>
    <div class="board">
      <div class="map" ref="map">
        <div class="map-top">
          <button :aria-pressed="selected === 'overview'" @click="choose('overview')">Tổng quan</button>
          <span>Chọn một bước để tập trả lời</span>
        </div>
        <section v-for="lane in lanes" :key="lane.id" :class="lane.id">
          <div class="row">
            <button class="name" :aria-pressed="selected === lane.id" @click="choose(lane.id)">
              {{ lessons[lane.id].label }}
            </button>
            <span>{{ lane.hint }}</span>
            <button
              v-if="lane.id === 'sdlc'"
              class="extra"
              :aria-pressed="selected === 'agile'"
              @click="choose('agile')"
            >
              Agile / Scrum
            </button>
            <button
              v-if="lane.id === 'bug'"
              class="extra"
              :aria-pressed="selected === 'repro'"
              @click="choose('repro')"
            >
              Khó tái hiện?
            </button>
          </div>
          <div class="flow" :class="{ five: lane.steps.length === 5 }">
            <button v-for="id in lane.steps" :key="id" :aria-pressed="selected === id" @click="choose(id)">
              <b lang="en">{{ lessons[id].label }}</b><span>{{ lessons[id].vi }}</span>
            </button>
          </div>
          <p v-if="lane.id === 'sdlc'">
            QA tham gia từ lúc làm rõ yêu cầu. Sau phát hành, nhóm theo dõi và bảo trì.
          </p>
          <p v-if="lane.id === 'stlc'">
            Khi chạy test, nếu thấy lỗi thì theo dõi trên Jira trước khi tổng kết.
          </p>
          <template v-if="lane.id === 'bug'">
            <div class="fork">
              <svg viewBox="0 0 400 50" preserveAspectRatio="none" aria-hidden="true">
                <path class="pass" d="M355 0 V12 H145 V47 M141 42 L145 47 L149 42" />
                <path
                  class="fail"
                  d="M355 12 V47 M351 42 L355 47 L359 42 M290 50 V29 H250 V2 M246 7 L250 2 L254 7"
                />
              </svg>
              <button class="pass" @click="choose('regression')">Đã sửa</button
              ><button class="fail" @click="choose('reopen')">Vẫn lỗi</button>
            </div>
            <div class="flow outcomes">
              <button
                v-for="id in ['close', 'regression', 'reopen'] as const"
                :key="id"
                :aria-pressed="selected === id"
                @click="choose(id)"
              >
                <b lang="en">{{ lessons[id].label }}</b><span>{{ lessons[id].vi }}</span>
              </button>
            </div>
            <p>Ví dụ trên Jira. Nếu hồi quy phát hiện lỗi khác, tạo bug riêng và liên kết với thay đổi.</p>
          </template>
        </section>
        <button class="compare" :aria-pressed="selected === 'checks'" @click="choose('checks')">
          <b>Retest</b> Lỗi cũ hết chưa? <b>Regression</b> Luồng khác còn chạy đúng?
          <i class="pi pi-angle-right"></i>
        </button>
      </div>

      <article ref="detail">
        <div class="row">
          <button v-if="history.length" class="previous" aria-label="Câu trước" @click="previous">
            <i class="pi pi-arrow-left"></i>
          </button>
          <strong>{{ current.label }}</strong>
          <span>{{ current.vi }}</span>
          <button class="return" @click="map?.scrollIntoView({ block: 'start' })">Sơ đồ ↑</button>
        </div>
        <div aria-live="polite">
          <h2 lang="en">{{ current.question }}</h2>
          <p v-if="showVi">{{ current.translated }}</p>
          <div class="cues">
            <b v-for="[cue] in current.lines" :key="cue" lang="en">{{ cue }}</b>
          </div>
        </div>
        <template v-if="visible">
          <ol>
            <li v-for="[cue, en, vi] in current.lines" :key="cue">
              <span lang="en">{{ en }}</span><small v-if="showVi">{{ vi }}</small>
            </li>
          </ol>
          <aside v-if="showVi">{{ current.example }}</aside>
        </template>
        <div v-else class="prompt">
          <strong>Thử nói một câu cho mỗi từ khóa.</strong>
          <p lang="en">First, I’d … &nbsp; Then, I’d … &nbsp; Finally, I’d …</p>
          <p>Nếu chưa làm QA chuyên trách, hãy nói cách bạn sẽ xử lý.</p>
        </div>
        <button v-if="recall" class="reveal" @click="peek = !peek">
          {{ peek ? 'Ẩn đáp án' : 'Xem câu mẫu' }}
        </button>
        <RecallActions :id="entry.progressId" />
        <SpeakingPractice :key="selected" :question="current.question" :answer="answer" :revealed="visible" />
        <footer>
          <button v-for="[label, id] in current.next" :key="id" @click="choose(id)">
            {{ label }} <i class="pi pi-angle-right"></i>
          </button>
        </footer>
      </article>
    </div>
  </div>
</template>
<style scoped src="../features/interview/lifeCycle.css"></style>
