<script setup lang="ts">
import { ref, useId } from 'vue'
import type { QuizBlock } from '@/types'
import PracticePanel from './PracticePanel.vue'

defineProps<{ quiz: QuizBlock }>()
const name = useId()
const answer = ref<number>()
</script>

<template>
  <PracticePanel kind="Tự kiểm tra" :title="quiz.title">
    <template #actions><button type="button" @click="answer = undefined">Làm lại</button></template>
    <label v-for="(option, i) in quiz.options" :key="i" :class="{ chosen: answer === i }">
      <input v-model="answer" type="radio" :name="name" :value="i" />
      <span v-html="option.label"></span>
    </label>
    <div aria-live="polite">
      <p v-if="answer !== undefined" class="feedback">
        <strong>{{ quiz.options[answer].correct ? 'Chính xác.' : 'Chưa đúng.' }}</strong>
        <span v-html="quiz.options[answer].feedback"></span>
      </p>
    </div>
  </PracticePanel>
</template>

<style scoped>
label { display: flex; align-items: baseline; gap: 10px; cursor: pointer; padding: 10px 12px; margin-top: 6px; border: 1px solid var(--line); border-radius: 6px; }
label:hover { background: var(--bg); }
.chosen { border-color: var(--primary); }
input { accent-color: var(--primary); margin: 0; }
strong { margin-right: 5px; }
</style>
