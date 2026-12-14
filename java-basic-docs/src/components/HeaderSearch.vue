<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import AutoComplete from 'primevue/autocomplete'
import { searchIndex } from '../content'

const router = useRouter()
const query = ref('')
const results = ref([])
function search(e) {
  const q = e.query.trim().toLowerCase()
  if (!q) return (results.value = [])
  results.value = searchIndex()
    .map((it) => {
      const inTitle = it.title.toLowerCase().includes(q)
      const pos = it.text.toLowerCase().indexOf(q)
      return { ...it, score: inTitle ? 2 : pos >= 0 ? 1 : 0, snippet: pos >= 0 ? '…' + it.text.slice(Math.max(0, pos - 30), pos + 70) + '…' : '' }
    })
    .filter((it) => it.score)
    .sort((a, b) => b.score - a.score)
    .slice(0, 8)
}
function pick(e) {
  const it = e.value
  query.value = ''
  router.push({ name: 'chapter', params: { id: it.chapterId }, hash: '#' + it.sectionId })
}
</script>

<template>
  <div class="search-box">
    <AutoComplete v-model="query" :suggestions="results" optionLabel="title" placeholder="Tìm trong tài liệu…" fluid :delay="150" @complete="search" @option-select="pick">
      <template #option="{ option }">
        <div style="display:flex;flex-direction:column;gap:2px;max-width:340px">
          <span><b>{{ option.title }}</b></span>
          <small style="color:var(--muted);white-space:normal">{{ option.chapterTitle }}{{ option.snippet ? ' — ' + option.snippet : '' }}</small>
        </div>
      </template>
    </AutoComplete>
  </div>
</template>
