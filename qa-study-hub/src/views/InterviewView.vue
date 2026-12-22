<script setup lang="ts">
import { useProgress } from '@/stores/progress'
import { storeToRefs } from 'pinia'
import { computed, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { useStorage } from '@vueuse/core'
import SpeakingPractice from '@/features/interview/SpeakingPractice.vue'
import QuickScript from '@/features/interview/QuickScript.vue'
import bank from '@/content/interview.json'

const route = useRoute()
// /phong-van không có chủ đề = bảng tra nhanh
const quick = computed(() => !route.params.topic)
const language = useStorage('qa-interview-language', 'both')
const progress = useProgress()
const { saved } = storeToRefs(progress)
const modes = [
  ['en', 'English'],
  ['vi', 'Tiếng Việt'],
  ['both', 'Song ngữ'],
]
const topics = bank.map((t) => ({
  ...t,
  questions: t.questions.map((q) => ({ ...q, id: t.id + '-' + q.key, topic: t.title })),
}))
const all = topics.flatMap((t) => t.questions)
const marked = computed(() => all.filter((q) => saved.value.includes(q.id)))
const due = computed(() => all.filter((q) => (progress.reviews['itv-' + q.id]?.due ?? 0) <= Date.now()))
const session = ref<typeof all>([])
const turn = ref(0)
const practicing = ref(false)
function judge(ok: boolean) {
  const id = card.value.id
  progress.grade('itv-' + id, ok)
  if (!ok && !saved.value.includes(id)) toggle(id)
  turn.value++
}
function start() {
  const sample = due.value.slice()
  for (let i = sample.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1))
    ;[sample[i], sample[j]] = [sample[j], sample[i]]
  }
  session.value = sample
    .sort(
      (a, b) =>
        (progress.reviews['itv-' + a.id]?.due ?? Infinity) -
        (progress.reviews['itv-' + b.id]?.due ?? Infinity),
    )
    .slice(0, 5)
  turn.value = 0
  practicing.value = true
}
const group = computed(() =>
  route.params.topic === 'saved'
    ? { id: 'saved', title: 'Cần luyện thêm', questions: marked.value }
    : (topics.find((t) => t.id === route.params.topic) ?? topics[0]),
)
const pool = computed(() => group.value.questions)
const index = computed(() =>
  Math.max(
    0,
    pool.value.findIndex((q) => q.id === route.params.question),
  ),
)
const card = computed(() => (practicing.value ? session.value[turn.value] : pool.value[index.value]))
const revealed = ref(false)
const path = (i: number) => '/phong-van/' + group.value.id + '/' + pool.value[i].id
watch(card, () => {
  revealed.value = false
})
function toggle(id: string) {
  saved.value = saved.value.includes(id) ? saved.value.filter((x) => x !== id) : [...saved.value, id]
}
</script>

<template>
  <div class="desk">
    <header>
      <h1>Phỏng vấn QA</h1>
      <div v-if="!quick" class="switch" aria-label="Ngôn ngữ" role="group">
        <button
          v-for="[key, label] in modes"
          :key="key"
          :aria-pressed="language === key"
          @click="language = key"
        >
          {{ label }}
        </button>
      </div>
    </header>
    <p v-if="!quick">
      {{ all.length }} câu hỏi. Chọn một chủ đề, dùng ba từ khóa để nói thành câu rồi đối chiếu với câu mẫu.
    </p>
    <nav @click="practicing = false" aria-label="Chủ đề phỏng vấn">
      <RouterLink to="/phong-van" :class="{ active: quick }">⚡ Tra nhanh</RouterLink>
      <RouterLink v-if="quick" to="/phong-van/qa">Luyện nói theo chủ đề</RouterLink>
      <RouterLink
        v-for="t in quick ? [] : topics"
        :key="t.id"
        :to="'/phong-van/' + t.id"
        :class="{ active: !quick && group.id === t.id }"
        >{{ t.title }} <small>{{ t.questions.length }}</small></RouterLink
      >
      <RouterLink v-if="!quick" to="/phong-van/saved" :class="{ active: group.id === 'saved' }"
        ><i class="pi pi-bookmark"></i> Cần luyện thêm {{ marked.length }}</RouterLink
      >
    </nav>
    <QuickScript v-if="quick" />
    <div v-if="!quick" class="mock">
      <button v-if="!practicing && due.length" @click="start">
        Phỏng vấn thử · {{ Math.min(5, due.length) }} câu trộn
      </button>
      <button v-if="practicing" @click="practicing = false">Về chủ đề</button>
      <small>{{ due.length }} câu mới hoặc đến hạn</small>
    </div>
    <p v-if="!quick && practicing && !card" role="status">
      Đã luyện {{ session.length }} câu. Các câu chưa nhớ nằm trong Cần luyện thêm.
    </p>
    <template v-else-if="!quick && card">
      <article>
        <div class="line">
          <span
            >{{ card.topic }} · Câu {{ (practicing ? turn : index) + 1 }} /
            {{ practicing ? session.length : pool.length }}</span
          >
          <button :aria-pressed="saved.includes(card.id)" @click="toggle(card.id)">
            <i :class="saved.includes(card.id) ? 'pi pi-bookmark-fill' : 'pi pi-bookmark'"></i>
            {{ saved.includes(card.id) ? 'Bỏ lưu' : 'Luyện lại' }}
          </button>
        </div>
        <div aria-live="polite">
          <h2 :lang="language === 'vi' ? 'vi' : 'en'">{{ language === 'vi' ? card.vi : card.en }}</h2>
          <p v-if="language === 'both'">{{ card.vi }}</p>
        </div>
        <SpeakingPractice
          v-if="language !== 'vi'"
          :key="card.id"
          :question="card.en"
          :answer="card.answer"
          :revealed="revealed"
        />
        <div class="words" v-if="!practicing || revealed">
          <div v-for="[en, vi] in card.words" :key="en">
            <strong v-if="language !== 'vi'" lang="en">{{ en }}</strong>
            <span v-if="language !== 'en'">{{ vi }}</span>
          </div>
        </div>
        <div v-if="revealed" id="answer">
          <p v-if="language !== 'vi'" lang="en">{{ card.answer }}</p>
          <p v-if="language !== 'en'">{{ card.translation }}</p>
          <RouterLink :to="card.lesson"><i class="pi pi-book"></i> Xem lại kiến thức</RouterLink>
        </div>
        <footer>
          <button class="answer" :aria-expanded="revealed" @click="revealed = !revealed">
            {{ revealed ? 'Ẩn câu mẫu' : 'Xem câu mẫu' }}
          </button>
          <template v-if="practicing">
            <button v-if="revealed" @click="judge(false)">Chưa nhớ</button>
            <button v-if="revealed" @click="judge(true)">Đã nhớ</button>
          </template>
          <RouterLink v-if="!practicing && index" :to="path(index - 1)">Câu trước</RouterLink>
          <RouterLink v-if="!practicing && pool.length > 1" :to="path((index + 1) % pool.length)"
            >{{ index + 1 === pool.length ? 'Về câu đầu' : 'Câu tiếp' }} <i class="pi pi-angle-right"></i
          ></RouterLink>
        </footer>
      </article>
      <h3 v-if="!practicing">{{ group.title }}</h3>
      <ol v-if="!practicing">
        <li v-for="(q, i) in pool" :key="q.id">
          <RouterLink :to="path(i)" :aria-current="q.id === card.id ? 'step' : undefined">
            <span>{{ i + 1 }}</span>
            <div>
              <span v-if="language !== 'vi'" lang="en">{{ q.en }}</span
              ><span v-if="language !== 'en'">{{ q.vi }}</span>
            </div>
            <i v-if="saved.includes(q.id)" class="pi pi-bookmark-fill" aria-label="Đã lưu"></i>
          </RouterLink>
        </li>
      </ol>
    </template>
    <p v-else-if="!quick">
      Chưa có câu nào được lưu. Chọn <RouterLink to="/phong-van/qa">QA căn bản</RouterLink> rồi bấm “Luyện
      lại” trên câu bạn muốn ôn thêm.
    </p>
  </div>
</template>

<style scoped>
.mock {
  margin-bottom: 12px;
  color: var(--secondary);
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}
.mock button {
  background: var(--primary-soft);
  color: var(--primary);
}
.desk {
  line-height: 1.5;
  overflow-wrap: anywhere;
}
h1,
h2,
h3,
p,
ol {
  margin: 0;
}
h1 {
  font-size: var(--title-size);
  letter-spacing: -0.03em;
}
header,
footer,
.line,
.switch,
nav,
.words {
  display: flex;
  gap: 10px;
  align-items: center;
  flex-wrap: wrap;
}
header,
.line {
  justify-content: space-between;
}
p,
.line,
li span + span {
  color: var(--secondary);
}
p {
  margin-top: 6px;
}
button,
a {
  color: inherit;
  cursor: pointer;
  font: 600 15px var(--font-sans);
  text-decoration: none;
}
button {
  background: none;
  border: 0;
  min-height: 40px;
  padding: 6px 10px;
  border-radius: 6px;
}
.switch {
  gap: 0;
  background: var(--code-chip);
  padding: 3px;
  border-radius: 8px;
}
.switch button[aria-pressed='true'] {
  background: var(--card);
  color: var(--primary);
  box-shadow: 0 1px 3px var(--line);
}
nav {
  margin: 12px 0 8px;
  gap: 4px 8px;
}
nav a {
  padding: 9px;
  border-bottom: 3px solid transparent;
}
small {
  color: var(--secondary);
  font-weight: 400;
}
nav a.active {
  border-color: currentColor;
  color: var(--primary);
}
article {
  border: 1px solid var(--line);
  background: var(--card);
  border-radius: 12px;
  padding: 8px var(--space) 14px;
}
.line {
  font-size: 14px;
  border-bottom: 1px solid var(--line);
  padding-bottom: 8px;
}
.line button {
  color: var(--primary);
}
h2 {
  font-size: clamp(20px,2vw,24px);
  line-height: 1.24;
  letter-spacing: -0.02em;
  margin-top: 12px;
  text-wrap: balance;
}
.words {
  margin: 12px 0;
  align-items: stretch;
}
.words div {
  padding: 5px 14px;
  border-left: 3px solid var(--tk-tag);
  background: var(--code-chip);
  display: grid;
  align-content: center;
}
.words strong {
  color: var(--tk-tag);
  font-size: 17px;
}
.words strong + span,
li span + span {
  font-size: 14px;
  color: var(--secondary);
}
#answer {
  margin-bottom: 18px;
}
#answer p {
  font-size: 16px;
}
#answer p:first-child {
  color: var(--text);
}
#answer a {
  display: inline-block;
  margin-top: 14px;
  color: var(--primary);
}
footer {
  gap: 8px 18px;
}
footer a {
  padding: 10px 0;
}
button:hover,
a:hover {
  color: var(--primary);
  text-decoration: underline;
  text-underline-offset: 4px;
}
.answer {
  margin-right: auto;
  background: var(--primary);
  color: var(--on-primary);
  padding: 10px 16px;
}
.answer:hover {
  color: var(--on-primary);
  background: var(--primary-hover);
}
h3 {
  margin: 26px 0 10px;
}
ol {
  padding: 0;
  list-style: none;
}
li a {
  display: grid;
  grid-template-columns: 2ch 1fr auto;
  gap: 8px;
  padding: 8px;
  border-top: 1px solid var(--line);
  line-height: 1.5;
  font-weight: 500;
}
li span {
  display: block;
}
li [aria-current] {
  background: var(--primary-soft);
  color: var(--primary);
}
@media (max-width: 560px) {
  nav {
    gap: 2px;
    margin-top: 14px;
  }
  nav a {
    padding: 8px 6px;
    font-size: 14px;
  }
  .words div {
    display: flex;
    justify-content: space-between;
    gap: 12px;
    align-items: baseline;
    width: 100%;
  }
  .answer {
    width: 100%;
  }
  footer {
    justify-content: space-between;
  }
}
</style>
