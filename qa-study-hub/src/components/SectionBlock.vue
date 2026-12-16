<script setup lang="ts">
// Một section (## trong file .md): thu gọn được (lưu localStorage), đánh dấu, đã đọc, ghi chú.
import { computed, ref } from 'vue'
import Button from 'primevue/button'
import Textarea from 'primevue/textarea'
import BlockList from './BlockList.vue'
import { useProgress } from '@/stores/progress'
import { usePrefs } from '@/stores/prefs'
import type { Section } from '@/types'

const props = defineProps<{ section: Section; index: number }>()
const progress = useProgress()
const prefs = usePrefs()
const done = computed(() => progress.isSectionDone(props.section.id))
const marked = computed(() => progress.isBookmarked(props.section.id))
const folded = computed(() => prefs.isFolded(props.section.id))
const showNote = ref(!!progress.getNote(props.section.id))
</script>

<template>
  <section :id="section.id" class="section" :class="{ 'is-done': done, 'is-folded': folded }">
    <div class="section-head">
      <button type="button" class="sec-fold" :aria-expanded="!folded" :aria-label="folded ? 'Mở phần' : 'Thu gọn phần'"
        v-tooltip.top="folded ? 'Mở' : 'Thu gọn'" @click="prefs.setFolded(section.id, !folded)">
        <span class="sec-num">{{ String(index + 1).padStart(2, '0') }}</span>
        <i class="pi pi-chevron-down sec-chev"></i>
      </button>
      <h2 @click="folded && prefs.setFolded(section.id, false)">{{ section.title }}</h2>
      <span v-if="folded && section.headings.length" class="sec-count">{{ section.headings.length }} mục con</span>
      <Button v-if="done" icon="pi pi-check-circle" text rounded severity="success" aria-label="Đã đọc" v-tooltip.left="'Đã đọc'" @click="progress.toggleSection(section.id)" />
      <Button :icon="marked ? 'pi pi-bookmark-fill' : 'pi pi-bookmark'" text rounded :severity="marked ? 'primary' : 'secondary'"
        :aria-label="marked ? 'Bỏ đánh dấu' : 'Đánh dấu để xem lại'" v-tooltip.left="marked ? 'Bỏ đánh dấu' : 'Đánh dấu để xem lại'"
        @click="progress.toggleBookmark(section.id)" />
    </div>

    <div v-show="!folded" class="section-body">
      <BlockList :blocks="section.blocks" />
      <div class="section-foot">
        <Button :severity="done ? 'success' : 'secondary'" :outlined="!done" size="small" :icon="done ? 'pi pi-check-circle' : 'pi pi-circle'"
          :label="done ? 'Đã đọc' : 'Đánh dấu đã đọc'" @click="progress.toggleSection(section.id)" />
        <Button text size="small" icon="pi pi-pencil" :label="showNote ? 'Ẩn ghi chú' : 'Ghi chú'" @click="showNote = !showNote" />
        <Button text size="small" severity="secondary" icon="pi pi-angle-up" label="Thu gọn" class="ml-auto" @click="prefs.setFolded(section.id, true)" />
      </div>
      <div v-if="showNote" class="note-box">
        <Textarea :modelValue="progress.getNote(section.id)" @update:modelValue="progress.setNote(section.id, $event ?? '')" autoResize rows="3"
          aria-label="Ghi chú cho phần này" placeholder="Ghi chú được lưu trên trình duyệt này" fluid />
      </div>
    </div>
  </section>
</template>
