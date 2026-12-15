<script setup lang="ts">
import { computed, ref } from 'vue'
import Button from 'primevue/button'
import Tag from 'primevue/tag'
import Textarea from 'primevue/textarea'
import { useProgress } from '@/stores/progress'
import type { ExerciseBlock, Level } from '@/types'

const props = defineProps<{ ex: ExerciseBlock }>()
const progress = useProgress()
const shown = ref(0)
const showNote = ref(!!progress.getNote(props.ex.id))
const LEVELS: Record<Level, [string, 'success' | 'warn' | 'danger']> = { easy: ['Dễ', 'success'], medium: ['Vừa', 'warn'], hard: ['Khó', 'danger'] }
const level = computed(() => LEVELS[props.ex.level] || LEVELS.easy)
const done = computed(() => progress.isExerciseDone(props.ex.id))
</script>

<template>
  <div class="exercise" :class="{ 'is-done': done }">
    <div class="ex-head">
      <i class="pi" :class="done ? 'pi-check-circle' : 'pi-code'" :style="{ color: done ? '#22c55e' : 'var(--accent)', fontSize: '20px' }"></i>
      <h3>{{ ex.title }}</h3>
      <Tag :value="level[0]" :severity="level[1]" rounded />
    </div>
    <div class="prose" v-html="ex.html"></div>
    <ul v-if="shown" class="hint-list">
      <li v-for="(h, i) in ex.hints.slice(0, shown)" :key="i"><b>Gợi ý {{ i + 1 }}:</b><span v-html="h"></span></li>
    </ul>
    <div class="ex-actions">
      <Button v-if="shown < ex.hints.length" size="small" severity="secondary" outlined icon="pi pi-lightbulb" :label="`Gợi ý (${shown}/${ex.hints.length})`" @click="shown++" />
      <Button size="small" :severity="done ? 'success' : 'primary'" :outlined="!done" :icon="done ? 'pi pi-check' : 'pi pi-circle'"
        :label="done ? 'Đã làm xong' : 'Đánh dấu đã làm xong'" @click="progress.toggleExercise(ex.id)" />
      <Button size="small" text icon="pi pi-pencil" :label="showNote ? 'Ẩn ghi chú' : 'Ghi chú'" @click="showNote = !showNote" />
    </div>
    <div v-if="showNote" class="note-box">
      <Textarea :modelValue="progress.getNote(ex.id)" @update:modelValue="progress.setNote(ex.id, $event ?? '')" autoResize rows="3"
        placeholder="Ghi chú của bạn: lỗi hay gặp, cách nhớ…" fluid />
    </div>
  </div>
</template>
