<script setup lang="ts">
import { computed } from 'vue'
import { useProgress } from '@/stores/progress'
const props = defineProps<{ id: string; hideSave?: boolean }>()
const progress = useProgress()
const saved = computed(() => progress.saved.includes(props.id))
const review = computed(() => progress.reviews['itv-' + props.id])
function toggle() {
  if (saved.value) progress.saved = progress.saved.filter((s) => s !== props.id)
  else progress.saved.push(props.id)
}
</script>
<template>
  <div class="recall">
    <button v-if="!hideSave" :aria-pressed="saved" @click="toggle">
      <i :class="saved ? 'pi pi-bookmark-fill' : 'pi pi-bookmark'"></i> {{ saved ? 'Đã lưu' : 'Lưu' }}
    </button>
    <button :aria-pressed="review?.streak === 0" @click="progress.grade('itv-' + id, false)">Chưa nhớ</button>
    <button :aria-pressed="!!review?.streak" @click="!review?.streak && progress.grade('itv-' + id, true)">
      <i class="pi pi-check"></i> Đã nhớ
    </button>
  </div>
</template>
<style scoped>
.recall {
  display: flex;
  gap: 4px;
  flex-wrap: wrap;
}
button {
  font: 500 12px var(--font-sans);
  padding: 6px 8px;
  background: var(--card);
  border-radius: 6px;
  color: var(--secondary);
  border: 1px solid var(--line);
  cursor: pointer;
}
button:hover,
button[aria-pressed='true'] {
  color: var(--primary);
  border-color: var(--primary);
  background: var(--primary-soft);
}
button:last-child[aria-pressed='true'] {
  color: var(--success);
  border-color: currentColor;
  background: var(--card);
}
.pi {
  font-size: 11px;
}
</style>
