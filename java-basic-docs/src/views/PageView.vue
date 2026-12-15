<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink } from 'vue-router'
import Tag from 'primevue/tag'
import ProgressBar from 'primevue/progressbar'
import DocShell from '@/components/DocShell.vue'
import BlockList from '@/components/BlockList.vue'
import { getPage, pagesInGroup } from '@/content'
import { groupLabel } from '@/content/nav'
import { useProgress } from '@/stores/progress'

const props = defineProps<{ id: string }>()
const progress = useProgress()
const page = computed(() => getPage(props.id))
const siblings = computed(() => (page.value ? pagesInGroup(page.value.group) : []))
const idx = computed(() => siblings.value.findIndex((p) => p.id === props.id))
const prev = computed(() => siblings.value[idx.value - 1])
const next = computed(() => siblings.value[idx.value + 1])
const read = computed(() => progress.sectionsProgress(page.value?.sections.map((s) => s.id) ?? []))
</script>

<template>
  <DocShell v-if="page" :sections="page.sections">
    <template #head>
      <nav class="crumbs" aria-label="Đường dẫn">
        <RouterLink to="/">Trang chủ</RouterLink><i class="pi pi-angle-right"></i>
        <span>{{ groupLabel(page.group) }}</span><i class="pi pi-angle-right"></i>
        <b>{{ page.navTitle }}</b>
      </nav>
      <header class="chapter-head">
        <div class="kicker"><i :class="page.icon"></i> {{ groupLabel(page.group) }}</div>
        <h1>{{ page.title }}</h1>
        <p>{{ page.summary }}</p>
        <div class="chip-row">
          <Tag icon="pi pi-list" :value="`${page.sections.length} mục`" severity="secondary" />
          <Tag icon="pi pi-clock" :value="`~${page.minutes} phút đọc`" severity="secondary" />
          <Tag v-if="siblings.length > 1" icon="pi pi-folder" :value="`Trang ${idx + 1}/${siblings.length} trong nhóm`" severity="info" />
        </div>
        <div class="head-progress">
          <ProgressBar :value="read.percent" :showValue="false" style="height:6px" />
        </div>
      </header>
      <div v-if="page.intro.length" class="doc-intro"><BlockList :blocks="page.intro" /></div>
      <nav v-if="siblings.length > 1" class="sib-tabs" aria-label="Các trang cùng nhóm">
        <RouterLink v-for="p in siblings" :key="p.id" :to="{ name: 'page', params: { id: p.id } }" class="sib-tab" :class="{ on: p.id === page.id }">
          <i :class="p.icon"></i>{{ p.navTitle }}
        </RouterLink>
      </nav>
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
