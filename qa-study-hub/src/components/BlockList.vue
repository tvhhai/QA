<script setup lang="ts">
// Vẽ danh sách khối nội dung (html, hộp lưu ý, biểu đồ, bài tập). Dùng chung cho chương, trang tài liệu, cheatsheet.
import { defineAsyncComponent } from 'vue'
import ExerciseCard from './ExerciseCard.vue'
import type { Block, CalloutVariant } from '@/types'

defineProps<{ blocks: Block[] }>()
// Biểu đồ G6 nặng (~1.4MB) nên chỉ tải khi trang có biểu đồ.
const G6Diagram = defineAsyncComponent(() => import('./G6Diagram.vue'))

const ICONS: Record<CalloutVariant, string> = { tip: 'pi-lightbulb', note: 'pi-info-circle', warn: 'pi-exclamation-triangle', danger: 'pi-times-circle', qa: 'pi-verified', js: 'pi-arrow-right-arrow-left' }
const TITLES: Record<CalloutVariant, string> = { tip: 'Mẹo', note: 'Ghi nhớ', warn: 'Cẩn thận', danger: 'Dễ sai', qa: 'Góc nhìn QA', js: 'So với JS/TS' }
</script>

<template>
  <template v-for="(b, i) in blocks" :key="i">
    <div v-if="b.type === 'html'" class="prose" v-html="b.html"></div>
    <div v-else-if="b.type === 'callout'" class="callout" :class="b.variant">
      <i class="pi" :class="ICONS[b.variant]"></i>
      <div>
        <div class="co-title">{{ b.title || TITLES[b.variant] }}</div>
        <div class="co-body prose" v-html="b.html"></div>
      </div>
    </div>
    <G6Diagram v-else-if="b.type === 'diagram'" :spec="b.key" :caption="b.caption" />
    <ExerciseCard v-else-if="b.type === 'exercise'" :ex="b" />
  </template>
</template>
