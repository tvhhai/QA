<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { onKeyStroke } from '@vueuse/core'
import { roadmapPath } from '@/content/roadmap'
import {shallowRef} from 'vue'
import { createSearch } from '@/lib/search'
import type { SearchHit } from '@/types'

const route = useRoute()
const modal = ref<HTMLDialogElement>()
const input = ref<HTMLInputElement>()
const query = ref('')
const limit = ref(12)
const search=shallowRef<ReturnType<typeof createSearch>>(()=>[])
const matches = computed(() => query.value.trim() ? search.value(query.value) : [])
const visible = computed(() => matches.value.slice(0, limit.value))
watch(query, () => {
  limit.value = 12
  modal.value?.querySelector('.results')?.scrollTo(0, 0)
})
watch(() => route.fullPath, () => modal.value?.close())

function destination(hit: SearchHit) {
  if (hit.kind === 'interview') return '/phong-van/' + hit.parentId + '/' + hit.sectionId
  if (hit.kind === 'roadmap') return roadmapPath(hit.parentId)
  const hash = '#' + hit.sectionId
  return hit.kind === 'cheat'
    ? { name: 'cheatsheet', query: { g: hit.parentId }, hash }
    : { name: hit.kind, params: { id: hit.parentId }, hash }
}
const loading=ref(false)
const searchFailed=ref(false)
let loaded: Promise<void>|undefined
function open() {
  if (!loaded){
    loading.value=true
    searchFailed.value=false
    loaded=import('@/content/search').then(m=>{search.value=createSearch(m.searchIndex())})
     .catch(()=>{loaded=undefined;searchFailed.value=true})
     .finally(()=>{loading.value=false})
  }
  modal.value?.showModal()
  input.value?.focus()
  input.value?.select()
}
function move(delta: number) {
  const links = Array.from(modal.value?.querySelectorAll('a') ?? [])
  const index = links.findIndex(link => link === document.activeElement)
  if (index + delta < 0) input.value?.focus()
  else links[index + delta]?.focus()
}
async function firstResult() {
  await loaded
  if(!modal.value?.open)return
  modal.value?.querySelector('a')?.click()
}
onKeyStroke(['/', 'k'], e => {
  const typing = (e.target as HTMLElement)?.closest('input, textarea, select, [contenteditable]')
  if (e.isComposing || document.querySelector('[aria-modal="true"]')) return
  if ((e.key === '/' && !typing) || (e.key === 'k' && (e.ctrlKey || e.metaKey))) {
    e.preventDefault()
    open()
  }
})
</script>

<template>
  <button class="search-box" type="button" aria-label="Tìm trong tài liệu" aria-haspopup="dialog" aria-keyshortcuts="/ Control+k Meta+k" @click="open">
    <i class="pi pi-search"></i><span>Tìm tài liệu</span><kbd>Ctrl K</kbd>
  </button>
  <dialog ref="modal" aria-label="Tìm trong tài liệu" @click.self="modal?.close()" @keydown.esc.prevent="modal?.close()"
    @keydown.down.prevent="move(1)" @keydown.up.prevent="move(-1)">
    <div class="search-panel">
      <div class="field">
        <i class="pi pi-search"></i>
        <input ref="input" v-model="query" type="text" inputmode="search" autocomplete="off" autofocus
          aria-label="Từ khóa" placeholder="Tìm bài học, cú pháp, ví dụ" @keydown.enter.prevent="!$event.isComposing && firstResult()" />
        <button type="button" aria-label="Đóng tìm kiếm" @click="modal?.close()"><i class="pi pi-times"></i></button>
      </div>
      <p role="status">
        <template v-if="searchFailed">Chưa tải được dữ liệu. Mở lại tìm kiếm để thử tiếp.</template>
        <template v-else-if="loading">Đang tải mục lục…</template>
        <template v-else-if="!query.trim()">Tìm trong các chương Java, Automation Coach, Roadmap, phỏng vấn và Cheatsheet. Có thể nhập không dấu.</template>
        <template v-else-if="matches.length">{{ matches.length }} kết quả</template>
        <template v-else>Không có kết quả. Hãy thử từ khóa ngắn hơn.</template>
      </p>
      <div v-if="visible.length" class="results">
        <RouterLink v-for="{ hit, snippet } in visible" :key="hit.parentId + hit.sectionId" :to="destination(hit)" @click="modal?.close()">
          <strong>{{ hit.title }}</strong>
          <small>{{ hit.parentTitle }}</small>
          <span v-if="snippet">{{ snippet }}</span>
        </RouterLink>
        <button v-if="visible.length < matches.length" type="button" @click="limit += 12">Xem thêm kết quả</button>
      </div>
    </div>
  </dialog>
</template>

<style scoped>
button { font: inherit; background: none; border: 0; color: var(--secondary); padding: 8px; cursor: pointer; }
button:hover { color: var(--primary); }
.search-box { display: flex; align-items: center; gap: 10px; min-width: 0; width: min(420px, 36vw); height: 38px; padding: 0 12px; border: 1px solid var(--line); background: var(--bg); border-radius: 7px; font-size: 14px; white-space: nowrap; }
.search-box:hover { border-color: var(--secondary); }
kbd { margin-left: auto; font: 12px var(--font-sans); }
dialog { margin: min(12vh, 100px) auto auto; width: min(640px, 94vw); border: 1px solid var(--line); border-radius: 10px; padding: 0; background: var(--card); color: var(--text); }
dialog::backdrop { background: var(--overlay); }
:global(body:has(dialog[open])) { overflow: hidden; }
.search-panel { display: flex; flex-direction: column; max-height: 75dvh; }
.field { display: flex; align-items: center; padding: 8px 12px 8px 20px; gap: 12px; border-bottom: 1px solid var(--line); }
.field:focus-within { border-color: var(--primary); }
input { flex: 1; min-width: 0; font: inherit; color: inherit; background: transparent; padding: 8px 0; border: none; outline: none; }
p, small { font-size: 14px; color: var(--secondary); }
p { margin: 0; padding: 12px 20px; }
.results { overflow: auto; overscroll-behavior: contain; }
a { display: grid; gap: 2px; padding: 12px 20px; text-decoration: none; color: inherit; border-top: 1px solid var(--line); overflow-wrap: anywhere; line-height: 1.5; }
a span { font-size: 14px; }
a:hover, a:focus-visible { background: var(--primary-soft); outline-offset: -2px; }
.results button { width: 100%; color: var(--primary); }
@media (max-width: 640px) {
  kbd { display: none; }
  .search-box { justify-content: center; padding: 0 6px; gap: 6px; }
  dialog { margin-top: 10px; }
}
@media (max-width: 360px) { .search-box span { display: none; } }
</style>
