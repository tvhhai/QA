<script setup lang="ts">
defineProps<{ title: string; kind: string }>()
</script>

<template>
  <div class="practice" role="group" :aria-label="title">
    <div class="bar">
      <strong>{{ kind }}</strong>
      <slot name="actions" />
    </div>
    <h3>{{ title }}</h3>
    <slot />
  </div>
</template>

<style scoped>
.practice { margin: 24px 0; padding: clamp(14px, 2vw, 22px); background: var(--card); border: 1px solid var(--line); border-radius: var(--radius); line-height: 1.55; }
.bar { display: flex; align-items: center; justify-content: space-between; gap: 8px; font-size: 14px; color: var(--primary); }
h3 { margin: 6px 0 16px; font-size: 19px; line-height: 1.4; }
.practice :deep(button) { color: var(--primary); background: transparent; border: 1px solid var(--line); padding: 7px 12px; border-radius: 6px; font: inherit; font-size: 14px; cursor: pointer; }
.practice :deep(button:hover) { background: var(--primary-soft); }
.bar :deep(button) { border: 0; color: var(--secondary); }
.practice :deep(.controls) { display: flex; align-items: end; flex-wrap: wrap; gap: 10px 14px; margin-bottom: 16px; }
.practice :deep(.controls label) { display: grid; gap: 5px; font-size: 14px; flex: 1; min-width: 90px; }
.practice :deep(input[type=number]) { width: 100%; min-width: 0; font: 16px var(--font-mono); background: var(--bg); color: inherit; padding: 10px; border: 1px solid var(--line); border-radius: 6px; }
.practice :deep(.result) { display: grid; grid-template-columns: minmax(0, 1fr) auto; gap: 4px 12px; align-items: baseline; padding: 12px 0; border-top: 1px solid var(--line); }
.practice :deep(.result small) { grid-column: 1 / -1; font-size: 14px; color: var(--secondary); }
.practice :deep(code) { font: 14px/1.6 var(--font-mono); }
.practice :deep(output) { color: var(--primary); font: 600 16px var(--font-mono); }
.practice :deep(.feedback) { margin: 10px 0 0; padding: 12px 14px; background: var(--bg); font-size: 15px; border-left: 3px solid var(--primary); }
@media(max-width: 520px) {
  .practice :deep(.result) { grid-template-columns: minmax(0, 1fr); }
}
</style>
