<script setup lang="ts">
// Tìm toàn văn trong chương, trang tài liệu và cheatsheet. Phím tắt: "/" hoặc Ctrl+K.
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { onKeyStroke } from '@vueuse/core'
import AutoComplete, { type AutoCompleteCompleteEvent, type AutoCompleteOptionSelectEvent } from 'primevue/autocomplete'
import { searchIndex } from '@/content'
import type { SearchHit } from '@/types'

type Result = SearchHit & { score: number; snippet: string }
const router = useRouter()
const query = ref('')
const results = ref<Result[]>([])
const box = ref<HTMLElement | null>(null)
const KIND = { chapter: 'pi pi-book', page: 'pi pi-file', cheat: 'pi pi-bolt' }

function search(e: AutoCompleteCompleteEvent) {
  const q = e.query.trim().toLowerCase()
  if (!q) { results.value = []; return }
  results.value = searchIndex()
    .map((it) => {
      const inTitle = it.title.toLowerCase().includes(q)
      const pos = it.text.toLowerCase().indexOf(q)
      return { ...it, score: inTitle ? 2 : pos >= 0 ? 1 : 0, snippet: pos >= 0 ? '…' + it.text.slice(Math.max(0, pos - 30), pos + 70) + '…' : '' }
    })
    .filter((it) => it.score)
    .sort((a, b) => b.score - a.score)
    .slice(0, 10)
}
function pick(e: AutoCompleteOptionSelectEvent) {
  const it = e.value as Result
  query.value = ''
  if (it.kind === 'chapter') router.push({ name: 'chapter', params: { id: it.parentId }, hash: '#' + it.sectionId })
  else if (it.kind === 'page') router.push({ name: 'page', params: { id: it.parentId }, hash: '#' + it.sectionId })
  else router.push({ name: 'cheatsheet', query: { g: it.parentId }, hash: '#' + it.sectionId })
}
onKeyStroke(['/', 'k'], (e) => {
  const typing = /input|textarea/i.test((e.target as HTMLElement)?.tagName ?? '')
  if ((e.key === '/' && !typing) || (e.key === 'k' && (e.ctrlKey || e.metaKey))) {
    e.preventDefault()
    box.value?.querySelector('input')?.focus()
  }
})
</script>

<template>
  <div ref="box" class="search-box">
    <AutoComplete v-model="query" :suggestions="results" optionLabel="title" placeholder="Tìm…  ( / hoặc Ctrl+K )" fluid :delay="150" @complete="search" @option-select="pick">
      <template #option="{ option }">
        <div style="display:flex;gap:10px;align-items:flex-start;max-width:380px">
          <i :class="KIND[(option as Result).kind]" style="margin-top:4px;color:var(--accent)"></i>
          <div style="display:flex;flex-direction:column;gap:2px;min-width:0">
            <b>{{ option.title }}</b>
            <small style="color:var(--muted);white-space:normal">{{ option.parentTitle }}{{ option.snippet ? ' — ' + option.snippet : '' }}</small>
          </div>
        </div>
      </template>
    </AutoComplete>
  </div>
</template>
