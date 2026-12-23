<script setup lang="ts">
import { computed, nextTick, ref } from 'vue'
import { useIntervalFn } from '@vueuse/core'
import { useProgress } from '@/stores/progress'
import { renderMd } from '@/lib/markdown'
import { cards, topics } from '@/features/review/cards'
const progress = useProgress()
const now = ref(Date.now())
useIntervalFn(() => {
  now.value = Date.now()
}, 30000)
const limit = ref(5)
const weakOnly = ref(false)
const weak = computed(() => cards.filter((c) => progress.reviews[c.id]?.due === 0))
const topic = ref('')
const available = computed(() =>
  cards.filter(
    (c) => (!weakOnly.value || weak.value.includes(c)) && (!topic.value || c.topic === topic.value),
  ),
)
const due = computed(() => available.value.filter((c) => (progress.reviews[c.id]?.due ?? 0) <= now.value))
const round = ref<typeof cards>([])
const missed = ref<typeof cards>([])
const index = ref(0)
const current = computed(() => round.value[index.value])
const revealed = ref(false)
const title = ref<HTMLElement>()

function start(pool: typeof cards) {
  const ordered = pool.slice()
  for (let i = ordered.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1))
    ;[ordered[i], ordered[j]] = [ordered[j], ordered[i]]
  }
  const priority = (id: string) => progress.reviews[id]?.due ?? Number.MAX_SAFE_INTEGER
  round.value = ordered.sort((a, b) => priority(a.id) - priority(b.id)).slice(0, limit.value)
  missed.value = []
  index.value = 0
  revealed.value = false
  nextTick(() => title.value?.focus())
}
function grade(recalled: boolean) {
  const card = current.value
  progress.grade(card.id, recalled)
  if (!recalled) missed.value.push(card)
  index.value++
  revealed.value = false
  nextTick(() => title.value?.focus())
}
</script>

<template>
  <div class="review">
    <div class="actions">
      <h1 class="page-title">Ôn nhanh</h1>
      <RouterLink class="round" to="/phong-van?round=start"
        >Phỏng vấn 30 phút · Bắt đầu từ giới thiệu →</RouterLink
      >
    </div>
    <p class="page-sub">
      Trả lời thành tiếng hoặc viết ra trước khi xem đáp án. Chọn thời lượng dự kiến cho lượt ôn.
    </p>
    <section v-if="!round.length">
      <label
        >Chủ đề
        <select v-model="topic">
          <option value="">Tất cả chủ đề</option>
          <option v-for="t in topics" :key="t">{{ t }}</option>
        </select>
      </label>
      <p>Mỗi câu dự kiến một phút. Lượt ôn sẽ ngắn hơn nếu còn ít câu.</p>
      <div class="actions">
        <button
          v-for="n in [5, 10, 15]"
          :key="n"
          :class="{ primary: limit === n }"
          :aria-pressed="limit === n"
          @click="limit = n"
        >
          {{ n }} phút
        </button>
        <label><input v-model="weakOnly" type="checkbox" /> Chỉ ôn câu chưa nhớ ({{ weak.length }})</label>
      </div>
      <h2>{{ due.length }} / {{ available.length }} câu mới hoặc đến hạn</h2>
      <p>
        Ưu tiên câu chưa nhớ. Sau mỗi lần nhớ đúng, bạn sẽ gặp lại câu đó sau 1, 3, 7 rồi 14 ngày. Lịch ôn lưu
        trên trình duyệt này.
      </p>
      <p v-if="!available.length">Không có câu phù hợp. Thử đổi chủ đề hoặc bỏ bộ lọc.</p>
      <button v-else class="primary" @click="start(due.length ? due : available)">
        {{ due.length ? 'Bắt đầu ôn' : 'Ôn thêm trước hạn' }}
      </button>
    </section>
    <section v-else-if="current">
      <small>{{ current.topic }} · Câu {{ index + 1 }} / {{ round.length }}</small>
      <h2 ref="title" tabindex="-1">{{ current.question }}</h2>
      <button v-if="!revealed" class="primary" @click="revealed = true">Xem đáp án</button>
      <template v-else>
        <div class="prose" role="status" v-html="renderMd(current.answer)"></div>
        <div class="actions">
          <button @click="grade(false)">Chưa nhớ</button>
          <button class="primary" @click="grade(true)">Đã nhớ</button>
        </div>
      </template>
    </section>
    <section v-else>
      <h2 ref="title" tabindex="-1">Đã nhớ {{ round.length - missed.length }} / {{ round.length }} câu</h2>
      <ul v-if="missed.length">
        <li v-for="card in missed" :key="card.id">{{ card.question }}</li>
      </ul>
      <button v-if="missed.length" class="primary" @click="start(missed)">
        Ôn lại {{ missed.length }} câu chưa nhớ
      </button>
      <p v-else>Lịch ôn đã được cập nhật.</p>
    </section>
    <button v-if="round.length" class="back" @click="round = []">Chọn lại chủ đề</button>
  </div>
</template>

<style scoped>
.round {
  color: var(--primary);
  font-weight: 600;
  font-size: 14px;
  padding: 7px 10px;
  background: var(--primary-soft);
  border-radius: 6px;
  text-decoration: none;
}
section {
  margin: 12px 0;
  padding: var(--space);
  background: var(--card);
  border: 1px solid var(--line);
  border-radius: var(--radius);
  overflow-wrap: anywhere;
}
h2 {
  font-size: clamp(20px, 3vw, 25px);
  line-height: 1.4;
  outline: none;
}
label,
.actions {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
}
small,
label {
  color: var(--secondary);
  font-size: 15px;
}
button,
select {
  cursor: pointer;
  max-width: 100%;
  padding: 10px 16px;
  color: var(--text);
  background: var(--card);
  border: 1px solid var(--line);
  border-radius: 7px;
  font: inherit;
}
button:hover {
  border-color: var(--primary);
}
.primary {
  color: var(--on-primary);
  background: var(--primary);
}
.primary:hover {
  background: var(--primary-hover);
}
.back {
  background: none;
  border: 0;
  color: var(--primary);
  padding-inline: 0;
}
.prose {
  margin-bottom: 20px;
  padding: 4px 16px;
  border-left: 3px solid var(--primary);
  background: var(--bg);
}
</style>
