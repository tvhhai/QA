<script setup lang="ts">
import { RouterView } from 'vue-router'
import { useEventListener } from '@vueuse/core'
import Toast from 'primevue/toast'
import { useToast } from 'primevue/usetoast'
import AppLayout from './layout/AppLayout.vue'
import HeaderBrand from './components/navigation/HeaderBrand.vue'
import HeaderSearch from './components/navigation/HeaderSearch.vue'
import HeaderActions from './components/navigation/HeaderActions.vue'
import NavList from './components/navigation/NavList.vue'

import {computed} from 'vue'
import {useRoute} from 'vue-router'
import {getPages,getChapters} from '@/content'
const route=useRoute()
const context=computed(()=>[...getPages(),...getChapters()].find(item=>item.id===route.params.id)?.title)
import {startStudySync,syncStatus,syncIcon} from '@/stores/gitSync'
startStudySync()
const toast = useToast()

// Nút "Sao chép" cho mọi khối code (event delegation)
useEventListener(document, 'click', async (ev: MouseEvent) => {
  const btn = (ev.target as HTMLElement).closest?.('[data-copy]')
  if (!btn) return
  const pre = btn.closest('.code-block')?.querySelector('pre')
  if (!pre) return
  try{await navigator.clipboard.writeText(pre.innerText)}
  catch{toast.add({severity:'warn',summary:'Không thể sao chép. Hãy chọn và sao chép thủ công.',life:3000});return}
  toast.add({ severity: 'success', summary: 'Đã sao chép code', life: 1500 })
})
</script>

<template>
  <AppLayout>
    <template #brand>
      <HeaderBrand title="QA Study Hub" />
    </template>
    <template #header>
      <span v-if="context" class="app-context">{{context}}</span>
      <div class="app-header-spacer"></div>
      <HeaderSearch />
      <RouterLink class="sync-state" :title="syncStatus" :aria-label="syncStatus" to="/danh-dau#sync">
        <i class="pi pi-cloud" aria-hidden="true"></i>
        <i class="pi" :class="syncIcon" aria-hidden="true"></i>
      </RouterLink>
      <HeaderActions />
    </template>
    <template #sidebar="{ collapsed, close, expand }">
      <NavList :collapsed="collapsed" @navigate="close" @expand="expand" />
    </template>
    <RouterView :key="$route.fullPath.split('#')[0].split('?')[0]" />
  </AppLayout>
  <Toast position="bottom-right" />
</template>
