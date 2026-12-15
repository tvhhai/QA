<script setup lang="ts">
import { computed, ref } from 'vue'
import Button from 'primevue/button'
import Textarea from 'primevue/textarea'
import { useProgress } from '@/stores/progress'
import type { ExerciseBlock, Level } from '@/types'

const props = defineProps<{ ex: ExerciseBlock }>()
const progress = useProgress()
const shown = ref(0)
const showNote = ref(!!progress.getNote(props.ex.id))
const LEVELS: Record<Level, string> = { easy: 'Dễ', medium: 'Trung bình', hard: 'Khó' }
const level = computed(() => LEVELS[props.ex.level] || LEVELS.easy)
const done = computed(() => progress.isExerciseDone(props.ex.id))
</script>

<template>
  <div :id="ex.id" class="exercise">
    <div class="ex-head">
      <h3>{{ ex.title }}</h3>
      <small>{{ level }}</small>
    </div>
    <div class="prose" v-html="ex.html"></div>
    <ul v-if="shown" aria-live="polite" class="hint-list">
      <li v-for="(h, i) in ex.hints.slice(0, shown)" :key="i"><b>Gợi ý {{ i + 1 }}:</b><span v-html="h"></span></li>
    </ul>
    <div class="ex-actions">
      <label class="completion">
        <input type="checkbox" :checked="done" @change="progress.toggleExercise(ex.id)" />
        {{ done ? 'Đã hoàn thành' : 'Đánh dấu đã làm' }}
      </label>
      <Button v-if="shown < ex.hints.length" size="small" text severity="secondary"
        :label="shown ? `Gợi ý tiếp theo (${shown}/${ex.hints.length})` : 'Xem gợi ý'" @click="shown++" />
      <Button v-if="shown" size="small" text severity="secondary" label="Ẩn gợi ý" @click="shown = 0" />
      <Button size="small" text severity="secondary" :aria-expanded="showNote" :label="showNote ? 'Ẩn ghi chú' : 'Ghi chú'" @click="showNote = !showNote" />
    </div>
    <div v-if="showNote" class="note-box">
      <Textarea :modelValue="progress.getNote(ex.id)" @update:modelValue="progress.setNote(ex.id, $event ?? '')" autoResize rows="3"
        aria-label="Ghi chú bài tập" placeholder="Ghi chú được lưu trên trình duyệt này" fluid />
    </div>
  </div>
</template>
