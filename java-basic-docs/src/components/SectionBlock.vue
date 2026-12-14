<script setup>
import { computed, ref } from 'vue'
import Button from 'primevue/button'
import Textarea from 'primevue/textarea'
import G6Diagram from './G6Diagram.vue'
import ExerciseCard from './ExerciseCard.vue'
import { useProgress } from '../stores/progress'

const props = defineProps({ section: { type: Object, required: true }, index: { type: Number, required: true } })
const progress = useProgress()
const done = computed(() => progress.isSectionDone(props.section.id))
const marked = computed(() => progress.isBookmarked(props.section.id))
const showNote = ref(!!progress.getNote(props.section.id))
const ICONS = { tip: 'pi-lightbulb', note: 'pi-info-circle', warn: 'pi-exclamation-triangle', danger: 'pi-times-circle', qa: 'pi-verified', js: 'pi-arrow-right-arrow-left' }
const TITLES = { tip: 'Mẹo', note: 'Ghi nhớ', warn: 'Cẩn thận', danger: 'Lỗi kinh điển', qa: 'Góc nhìn QA', js: 'So với JS/TS' }
</script>

<template>
  <section :id="section.id" class="section" :class="{ 'is-done': done }">
    <div class="section-head">
      <span class="sec-num">{{ index + 1 }}</span>
      <h2>{{ section.title }}</h2>
      <Button :icon="marked ? 'pi pi-bookmark-fill' : 'pi pi-bookmark'" text rounded :severity="marked ? 'warn' : 'secondary'"
        :aria-label="marked ? 'Bỏ đánh dấu' : 'Đánh dấu để xem lại'" v-tooltip.left="marked ? 'Bỏ đánh dấu' : 'Đánh dấu để xem lại'"
        @click="progress.toggleBookmark(section.id)" />
    </div>

    <template v-for="(b, i) in section.blocks" :key="i">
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

    <div class="section-foot">
      <Button :severity="done ? 'success' : 'secondary'" :outlined="!done" size="small" :icon="done ? 'pi pi-check-circle' : 'pi pi-circle'"
        :label="done ? 'Đã đọc xong' : 'Đánh dấu đã đọc'" @click="progress.toggleSection(section.id)" />
      <Button text size="small" icon="pi pi-pencil" :label="showNote ? 'Ẩn ghi chú' : 'Ghi chú cá nhân'" @click="showNote = !showNote" />
    </div>
    <div v-if="showNote" class="note-box">
      <Textarea :modelValue="progress.getNote(section.id)" @update:modelValue="progress.setNote(section.id, $event)" autoResize rows="3"
        placeholder="Viết ghi chú của riêng bạn cho phần này…" fluid />
    </div>
  </section>
</template>
