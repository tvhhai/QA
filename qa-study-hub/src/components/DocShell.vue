<script setup lang="ts">
// Khung đọc tài liệu dùng chung cho chương và trang:
// thanh công cụ (thu gọn/mở tất cả, cỡ chữ, bề ngang, bật/tắt mục lục), thanh tiến độ đọc,
// mục lục lồng 2 cấp (## và ###) có theo dõi vị trí cuộn, nút lên đầu trang, phím tắt.
import { computed, nextTick, onMounted, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { onKeyStroke, useEventListener, useMediaQuery } from '@vueuse/core'
import Button from 'primevue/button'
import SectionBlock from './SectionBlock.vue'
import { usePrefs, type FontSize, type ReadWidth } from '@/stores/prefs'
import { useProgress } from '@/stores/progress'
import type { Section } from '@/types'

export interface ExtraToc { id: string; title: string; icon: string }
const props = withDefaults(defineProps<{ sections: Section[]; tocTitle?: string; extraToc?: ExtraToc[] }>(), {
  tocTitle: 'Trong trang này',
  extraToc: () => [],
})

function chooseSection(event: Event) {
  const select = event.target as HTMLSelectElement
  go(select.value)
  select.value = ''
}
const inlineToc = useMediaQuery('(max-width: 1280px)')
const route = useRoute()
const prefs = usePrefs()
const progress = useProgress()
const ids = computed(() => props.sections.map((s) => s.id))
const read = computed(() => progress.sectionsProgress(ids.value))
const allFolded = computed(() => ids.value.every((id) => prefs.isFolded(id)))

const FONTS: FontSize[] = ['sm', 'md', 'lg']
const WIDTHS: { v: ReadWidth; label: string; icon: string }[] = [
  { v: 'narrow', label: 'Hẹp (dễ đọc chữ)', icon: 'pi pi-align-center' },
  { v: 'normal', label: 'Vừa', icon: 'pi pi-align-justify' },
  { v: 'wide', label: 'Rộng (bảng, code dài)', icon: 'pi pi-arrows-h' },
]
const widthInfo = computed(() => WIDTHS.find((w) => w.v === prefs.width) ?? WIDTHS[1])
const bump = (d: number) => { prefs.font = FONTS[Math.min(2, Math.max(0, FONTS.indexOf(prefs.font) + d))] }
const cycleWidth = () => { prefs.width = WIDTHS[(WIDTHS.findIndex((w) => w.v === prefs.width) + 1) % WIDTHS.length].v }

/* ---- theo dõi vị trí cuộn: section và mục con đang đọc ---- */
const activeSec = ref('')
const activeHead = ref('')
const scrollPct = ref(0)
const showTop = ref(false)
let ticking = false
function onScroll() {
  if (ticking) return
  ticking = true
  requestAnimationFrame(() => {
    ticking = false
    const line = 155
    let sec = ''
    let head = ''
    document.querySelectorAll<HTMLElement>('.doc-body section.section, .doc-body .toc-target').forEach((el) => {
      if (el.getBoundingClientRect().top < line) sec = el.id
    })
    document.querySelectorAll<HTMLElement>('.doc-body .anchor-h').forEach((el) => {
      if (el.offsetParent && el.getBoundingClientRect().top < line) head = el.id
    })
    activeSec.value = sec || ids.value[0] || ''
    activeHead.value = props.sections.find(s => s.id === activeSec.value)?.headings.some(h => h.id === head) ? head : ''
    const max = document.documentElement.scrollHeight - window.innerHeight
    scrollPct.value = max > 0 ? Math.min(100, (window.scrollY / max) * 100) : 0
    showTop.value = window.scrollY > 600
  })
}
useEventListener(window, 'scroll', onScroll, { passive: true })

/** Cuộn tới section hoặc mục con; tự mở section nếu đang thu gọn. */
async function go(id: string) {
  const sec = props.sections.find((s) => id === s.id || s.headings.some(h => h.id === id) || s.exercises.some(e => e.id === id))
  if (sec && prefs.isFolded(sec.id)) {
    prefs.setFolded(sec.id, false)
    await nextTick()
  }
  document.getElementById(id)?.scrollIntoView({ behavior: 'smooth', block: 'start' })
  history.replaceState(history.state, '', '#' + route.path + '#' + id)
}

watch(() => route.hash, hash => { if (hash) go(hash.slice(1)) })

onMounted(async () => {
  const hash = route.hash.slice(1)
  if (hash) {
    await nextTick()
    await go(hash)
  }
  onScroll()
})

/* ---- phím tắt: [ ] = phần trước/sau, f = thu gọn/mở tất cả, t = mục lục ---- */
const typing = (e: KeyboardEvent) => !!(e.target as HTMLElement)?.closest?.('input, textarea, select, dialog, [contenteditable]')
function step(d: number) {
  const i = ids.value.indexOf(activeSec.value)
  const next = ids.value[Math.min(ids.value.length - 1, Math.max(0, (i < 0 ? 0 : i) + d))]
  if (next) go(next)
}
onKeyStroke(']', (e) => { if (!typing(e)) step(1) })
onKeyStroke('[', (e) => { if (!typing(e)) step(-1) })
onKeyStroke('f', (e) => { if (!typing(e) && !e.ctrlKey && !e.metaKey) prefs.setAllFolded(ids.value, !allFolded.value) })
const toTop = () => window.scrollTo({ top: 0, behavior: 'smooth' })
onKeyStroke('t', (e) => { if (!typing(e) && !e.ctrlKey && !e.metaKey) prefs.showToc = !prefs.showToc })
</script>

<template>
  <div class="doc-shell" :class="[`font-${prefs.font}`, `w-${prefs.width}`, { 'no-toc': !prefs.showToc }]">
    <div class="read-progress" :style="{ width: scrollPct + '%' }" aria-hidden="true"></div>

    <article class="doc-body">
      <slot name="head" />

      <div class="doc-toolbar" role="toolbar" aria-label="Tùy chọn đọc">
        <span class="dt-read" v-tooltip.bottom="'Số phần đã đánh dấu đọc xong'">
          {{ read.done }}/{{ read.total }} đã đọc
        </span>
        <span class="dt-spacer"></span>
        <Button size="small" text severity="secondary" :icon="allFolded ? 'pi pi-angle-double-down' : 'pi pi-angle-double-up'"
          :aria-label="allFolded ? 'Mở tất cả' : 'Thu gọn tất cả'" :label="allFolded ? 'Mở tất cả' : 'Thu gọn tất cả'" v-tooltip.bottom="'Phím f'" @click="prefs.setAllFolded(ids, !allFolded)" />
        <span class="dt-group" role="group" aria-label="Cỡ chữ">
          <button type="button" :disabled="prefs.font === 'sm'" aria-label="Chữ nhỏ hơn" v-tooltip.bottom="'Chữ nhỏ hơn'" @click="bump(-1)">A−</button>
          <button type="button" :disabled="prefs.font === 'lg'" aria-label="Chữ lớn hơn" v-tooltip.bottom="'Chữ lớn hơn'" @click="bump(1)">A+</button>
        </span>
        <Button v-if="!inlineToc" size="small" text severity="secondary" :icon="widthInfo.icon" :aria-label="'Bề ngang: ' + widthInfo.label" v-tooltip.bottom="'Bề ngang: ' + widthInfo.label" @click="cycleWidth" />
        <label v-if="inlineToc" class="compact-toc">
          <i class="pi pi-list" aria-hidden="true"></i>
          <select aria-label="Đi tới mục" @change="chooseSection">
            <option value="" disabled selected>{{ tocTitle }}</option>
            <option v-for="(s, i) in sections" :key="s.id" :value="s.id">{{ i + 1 }}. {{ s.title }}</option>
            <option v-for="x in extraToc" :key="x.id" :value="x.id">{{ x.title }}</option>
          </select>
        </label>
        <Button v-else size="small" text :severity="prefs.showToc ? 'primary' : 'secondary'" icon="pi pi-list" aria-label="Bật/tắt mục lục" v-tooltip.bottom="'Mục lục (phím t)'" @click="prefs.showToc = !prefs.showToc" />
      </div>

      <SectionBlock v-for="(s, i) in sections" :key="s.id" :section="s" :index="i" />
      <slot />
      <slot name="foot" />
    </article>

    <aside v-if="prefs.showToc" class="toc" aria-label="Mục lục">
      <h4>{{ tocTitle }}</h4>
      <template v-for="(s, i) in sections" :key="s.id">
        <a :href="'#' + s.id" class="toc-l1" :aria-current="activeSec === s.id && !activeHead ? 'location' : undefined"
          :class="{ active: activeSec === s.id && !activeHead, 'has-current': activeSec === s.id && !!activeHead, done: progress.isSectionDone(s.id), folded: prefs.isFolded(s.id) }" @click.prevent="go(s.id)">
          <span class="toc-n">{{ i + 1 }}</span><span>{{ s.title }}</span>
        </a>
        <div v-if="s.headings.length && activeSec === s.id && !prefs.isFolded(s.id)" class="toc-sub">
          <a v-for="h in s.headings" :key="h.id" :href="'#' + h.id" :aria-current="activeHead === h.id ? 'location' : undefined" :class="{ active: activeHead === h.id }" @click.prevent="go(h.id)">{{ h.title }}</a>
        </div>
      </template>
      <a v-for="x in extraToc" :key="x.id" :href="'#' + x.id" class="toc-l1" :aria-current="activeSec === x.id ? 'location' : undefined" :class="{ active: activeSec === x.id }" @click.prevent="go(x.id)">
        <span class="toc-n"><i :class="x.icon"></i></span><span>{{ x.title }}</span>
      </a>
      <p class="toc-keys"><kbd>[</kbd> <kbd>]</kbd> phần trước/sau · <kbd>f</kbd> thu gọn · <kbd>t</kbd> mục lục</p>
    </aside>

    <Transition name="fade">
      <Button v-if="showTop" class="to-top" icon="pi pi-arrow-up" severity="secondary" rounded aria-label="Lên đầu trang" @click="toTop" />
    </Transition>
  </div>
</template>

