<script setup lang="ts">
// Vẽ danh sách khối nội dung (html, hộp lưu ý, biểu đồ, bài tập). Dùng chung cho chương, trang tài liệu, cheatsheet.
import QuickQuiz from './practice/QuickQuiz.vue'
import DivisionLab from './practice/DivisionLab.vue'
import DurationLab from './practice/DurationLab.vue'
import XPathIntro from './practice/XPathIntro.vue'
import XPathLab from './practice/XPathLab.vue'
import G6Diagram from './G6Diagram.vue'
import ExerciseCard from './ExerciseCard.vue'
import type { Block, CalloutVariant } from '@/types'

import {usePrefs} from '@/stores/prefs'
const prefs=usePrefs()
defineProps<{ blocks: Block[] }>()

const TITLES: Record<CalloutVariant, string> = { tip: 'Mẹo', note: 'Ghi nhớ', warn: 'Cẩn thận', danger: 'Dễ sai', qa: 'Góc nhìn QA', js: 'So với JS/TS' }
</script>

<template>
  <template v-for="(b, i) in blocks" :key="i">
    <div v-if="b.type === 'html'" class="prose" v-html="b.html"></div>
    <details v-else-if="b.type==='callout' && b.variant==='js' && !prefs.frontend" class="callout js" style="display:block">
      <summary style="cursor:pointer">{{b.title || TITLES.js}}</summary>
      <div class="prose" v-html="b.html"></div>
    </details>
    <div v-else-if="b.type === 'callout'" class="callout" :class="b.variant">
      <div>
        <div class="co-title">{{ b.title || TITLES[b.variant] }}</div>
        <div class="co-body prose" v-html="b.html"></div>
      </div>
    </div>
    <QuickQuiz v-else-if="b.type === 'quiz'" :id="b.anchor" class="anchor-h" :quiz="b" />
    <DivisionLab v-else-if="b.type === 'division'" :id="b.anchor" class="anchor-h" :title="b.title" />
    <DurationLab v-else-if="b.type === 'duration'" :id="b.anchor" class="anchor-h" :title="b.title" />
    <XPathIntro v-else-if="b.type === 'xpath-lab' && ['intro', 'position'].includes(b.key)" :key="b.key" :position="b.key === 'position'" :id="b.anchor" class="anchor-h" />
    <XPathLab v-else-if="b.type === 'xpath-lab'" :id="b.anchor" class="anchor-h" :preset="b.key" :title="b.title" />
    <G6Diagram v-else-if="b.type === 'diagram'" :spec="b.key" :caption="b.caption" />
    <ExerciseCard v-else-if="b.type === 'exercise'" :ex="b" />
  </template>
</template>
