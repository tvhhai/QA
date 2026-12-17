<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink, useRouter } from 'vue-router'
import DocShell from '@/components/DocShell.vue'
import BlockList from '@/components/BlockList.vue'
import { getPage } from '@/content/reader'
import { pagesInGroup } from '@/content'
import { groupLabel } from '@/content/nav'

const props = defineProps<{ id: string }>()
const page = computed(() => getPage(props.id))
const siblings = computed(() => (page.value ? pagesInGroup(page.value.group) : []))
const idx = computed(() => siblings.value.findIndex((p) => p.id === props.id))
const prev = computed(() => siblings.value[idx.value - 1])
const next = computed(() => siblings.value[idx.value + 1])
const router = useRouter()
function changePage(event: Event) {
  router.push({ name: 'page', params: { id: (event.target as HTMLSelectElement).value } })
}
</script>

<template>
  <DocShell v-if="page" :sections="page.sections">
    <template #head>
      <nav class="crumbs" aria-label="Đường dẫn">
        <RouterLink to="/">Trang chủ</RouterLink><i class="pi pi-angle-right"></i>
        <span>{{ groupLabel(page.group) }}</span>
      </nav>
      <header class="chapter-head">
        <h1>{{ page.title }}</h1>
        <p>{{ page.summary }}</p>
        <div class="chapter-meta">
          <span>{{ page.minutes }} phút đọc</span>
          <label v-if="siblings.length > 1" class="related">
            Bài {{ idx + 1 }} / {{ siblings.length }} <i class="pi pi-chevron-down" aria-hidden="true"></i>
            <select :value="page.id" aria-label="Chuyển bài cùng nhóm" @change="changePage">
              <option v-for="p in siblings" :key="p.id" :value="p.id">{{ p.navTitle }}</option>
            </select>
          </label>
        </div>
      </header>
      <div v-if="page.intro.length" class="doc-intro"><BlockList :blocks="page.intro" /></div>
    </template>

    <template #foot>
      <nav class="pager">
        <RouterLink v-if="prev" :to="{ name: 'page', params: { id: prev.id } }" class="pager-card">
          <small><i class="pi pi-arrow-left"></i> Trang trước</small><b>{{ prev.navTitle }}</b>
        </RouterLink><span v-else></span>
        <RouterLink v-if="next" :to="{ name: 'page', params: { id: next.id } }" class="pager-card right">
          <small>Trang sau <i class="pi pi-arrow-right"></i></small><b>{{ next.navTitle }}</b>
        </RouterLink>
      </nav>
    </template>
  </DocShell>
  <div v-else class="empty"><i class="pi pi-question-circle"></i>Không tìm thấy trang này.</div>
</template>

<style scoped>
.related { position: relative; display: inline-flex; gap: 8px; align-items: center; min-height: 36px; color: var(--primary); font-weight: 600; }
.related i { font-size: 11px; }
.related:focus-within { outline: 2px solid var(--primary); outline-offset: 3px; }
select { position: absolute; inset: 0; width: 100%; height: 100%; opacity: 0; cursor: pointer; font: inherit; }
.chapter-meta { align-items: center; }
</style>
