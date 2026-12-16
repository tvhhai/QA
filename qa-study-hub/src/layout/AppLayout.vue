<script setup lang="ts">
// Khung trang tái sử dụng: header + sidebar (thu nhỏ được) + main.
// Slots: #brand · #header · #sidebar="{ collapsed, close, expand }" · default = nội dung chính
import { ref } from 'vue'
import { onKeyStroke, useStorage } from '@vueuse/core'
import Drawer from 'primevue/drawer'
import AppHeader from './AppHeader.vue'
import AppSidebar from './AppSidebar.vue'
import AppMain from './AppMain.vue'
import './layout.css'

const props = withDefaults(defineProps<{ storageKey?: string; drawerTitle?: string }>(), {
  storageKey: 'app-sidebar-collapsed',
  drawerTitle: 'Mục lục',
})
const collapsed = useStorage(props.storageKey, false)
const drawer = ref(false)

const typing = (e: KeyboardEvent) => !!(e.target as HTMLElement)?.closest?.('input, textarea, select, dialog, [contenteditable]')
// Phím tắt "\" bật/tắt sidebar
onKeyStroke('\\', (e) => { if (!typing(e)) collapsed.value = !collapsed.value })
</script>

<template>
  <div class="app-layout" :class="{ 'is-collapsed': collapsed }">
    <AppHeader :collapsed="collapsed" @open-menu="drawer = true" @toggle-sidebar="collapsed = !collapsed">
      <template #brand><slot name="brand" /></template>
      <slot name="header" />
    </AppHeader>

    <div class="app-body">
      <AppSidebar :collapsed="collapsed">
        <slot name="sidebar" :collapsed="collapsed" :close="() => {}" :expand="() => (collapsed = false)" />
      </AppSidebar>
      <AppMain><slot /></AppMain>
    </div>

    <!-- Mobile: sidebar thành ngăn kéo, luôn ở dạng đầy đủ -->
    <Drawer v-model:visible="drawer" :header="drawerTitle" style="width: 300px">
      <slot name="sidebar" :collapsed="false" :close="() => (drawer = false)" :expand="() => {}" />
    </Drawer>
  </div>
</template>
