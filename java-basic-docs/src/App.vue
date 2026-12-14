<script setup>
import { RouterView } from 'vue-router'
import { useEventListener } from '@vueuse/core'
import Toast from 'primevue/toast'
import { useToast } from 'primevue/usetoast'
import AppLayout from './layout/AppLayout.vue'
import HeaderBrand from './components/HeaderBrand.vue'
import HeaderSearch from './components/HeaderSearch.vue'
import HeaderActions from './components/HeaderActions.vue'
import NavList from './components/NavList.vue'

const toast = useToast()

// Nút "Sao chép" cho mọi khối code (event delegation)
useEventListener(document, 'click', async (ev) => {
  const btn = ev.target.closest?.('[data-copy]')
  if (!btn) return
  const pre = btn.closest('.code-block')?.querySelector('pre')
  if (!pre) return
  await navigator.clipboard.writeText(pre.innerText)
  toast.add({ severity: 'success', summary: 'Đã sao chép code', life: 1500 })
})
</script>

<template>
  <AppLayout>
    <template #brand>
      <HeaderBrand title="Java Basic" subtitle="Ôn nhanh cho QA" />
    </template>
    <template #header>
      <div class="app-header-spacer"></div>
      <HeaderSearch />
      <HeaderActions />
    </template>
    <template #sidebar="{ collapsed, close }">
      <NavList :collapsed="collapsed" @navigate="close" />
    </template>
    <RouterView :key="$route.fullPath.split('#')[0]" />
  </AppLayout>
  <Toast position="bottom-right" />
</template>
