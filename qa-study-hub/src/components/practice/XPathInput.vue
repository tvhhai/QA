<script setup lang="ts">
import { highlightXPath } from '@/lib/xpathHighlight'
defineProps<{ label: string }>()
const expr = defineModel<string>({ required: true })
</script>

<template>
  <div class="editor">
    <pre aria-hidden="true" v-html="highlightXPath(expr) + ' '"></pre>
    <textarea
      v-model="expr"
      rows="1"
      spellcheck="false"
      autocomplete="off"
      autocapitalize="off"
      :aria-label="label"
      placeholder="//button"
    />
  </div>
</template>

<style scoped>
.editor {
  display: grid;
  background: var(--code-chip);
  border: 1px solid var(--code-chip-line);
  border-radius: 6px;
  margin: 6px 0 10px;
}
pre,
textarea {
  grid-area: 1/1;
  min-width: 0;
  margin: 0;
  padding: 10px 12px;
  border: 0;
  font: 15px/1.5 var(--font-mono);
  white-space: pre-wrap;
  overflow-wrap: anywhere;
  letter-spacing: 0;
  tab-size: 2;
}
pre {
  pointer-events: none;
}
textarea {
  resize: none;
  overflow: hidden;
  color: transparent;
  caret-color: var(--text);
  background: transparent;
}
textarea::placeholder {
  color: var(--secondary);
}
.editor:focus-within pre {
  visibility: hidden;
}
textarea:focus {
  color: var(--text);
  outline: 2px solid var(--primary);
  border-radius: 6px;
}
@media (max-width: 640px) {
  pre,
  textarea {
    font-size: 16px;
  }
}
@media (forced-colors: active) {
  pre {
    visibility: hidden;
  }
  textarea {
    color: CanvasText;
  }
}
</style>
