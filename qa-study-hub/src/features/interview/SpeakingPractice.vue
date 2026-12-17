<script setup lang="ts">
import { ref, onBeforeUnmount } from 'vue'
import { useIntervalFn } from '@vueuse/core'
const props = defineProps<{ question: string; answer: string; revealed: boolean }>()
const available = 'speechSynthesis' in window
const error = ref('')
const remaining = ref(60)
const speaking = ref('')
const { pause, resume, isActive } = useIntervalFn(
  () => {
    if (--remaining.value <= 0) pause()
  },
  1000,
  { immediate: false },
)
function listen(text: string) {
  error.value = ''
  const stop = speaking.value === text
  window.speechSynthesis.cancel()
  speaking.value = ''
  if (stop) return
  const utterance = new SpeechSynthesisUtterance(text)
  utterance.lang = 'en-US'
  utterance.rate = 0.85
  speaking.value = text
  utterance.onend = () => {
    if (speaking.value === text) speaking.value = ''
  }
  utterance.onerror = (e) => {
    if (e.error !== 'canceled' && e.error !== 'interrupted') {
      error.value = 'Trình duyệt chưa có giọng đọc phù hợp.'
      speaking.value = ''
    }
  }
  window.speechSynthesis.speak(utterance)
}
onBeforeUnmount(() => {
  if (speaking.value) window.speechSynthesis.cancel()
})
</script>
<template>
  <div class="speech">
    <button v-if="available" @click="listen(props.question)">
      {{ speaking === question ? 'Dừng nghe' : 'Nghe câu hỏi' }}
    </button>
    <button v-if="available && revealed" @click="listen(answer)">
      {{ speaking === answer ? 'Dừng nghe' : 'Nghe câu mẫu' }}
    </button>
    <button @click="isActive ? pause() : ((remaining = 60), resume())">
      {{ isActive ? 'Dừng · ' + remaining + 's' : 'Tập nói 60 giây' }}
    </button>
    <small v-if="!remaining" role="status">Hết giờ. Đối chiếu với câu mẫu rồi tự đánh giá.</small>
    <small v-if="error" role="status">{{ error }}</small>
  </div>
</template>
<style scoped>
.speech {
  display: flex;
  flex-wrap: wrap;
  gap: 8px 18px;
  margin: 14px 0;
}
button {
  padding: 8px 0;
  color: var(--primary);
  cursor: pointer;
  border: none;
  background: none;
  font: 600 14px var(--font-sans);
}
</style>
