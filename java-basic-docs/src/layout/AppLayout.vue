<script setup>
// Khung trang tái sử dụng: header + sidebar (thu nhỏ được) + main. Không biết gì về nội dung dự án.
// Slots:  #brand (logo, đứng trước nút thu nhỏ)  #header="{ openMenu }" (phần còn lại của header)   #sidebar="{ collapsed, close }"   default = nội dung chính
// Dùng:   <AppLayout> <template #header>…</template> <template #sidebar="{collapsed}">…</template> <RouterView/> </AppLayout>
import { ref } from 'vue'
import { useStorage } from '@vueuse/core'
import Drawer from 'primevue/drawer'
import AppHeader from './AppHeader.vue'
import AppSidebar from './AppSidebar.vue'
import AppMain from './AppMain.vue'
import './layout.css'

const props = defineProps({
  storageKey: { type: String, default: 'app-sidebar-collapsed' }, // nơi lưu trạng thái thu nhỏ
  drawerTitle: { type: String, default: 'Mục lục' },
})
const collapsed = useStorage(props.storageKey, false)
const drawer = ref(false)
</script>

<template>
  <div class="app-layout" :class="{ 'is-collapsed': collapsed }">
    <AppHeader :collapsed="collapsed" @open-menu="drawer = true" @toggle-sidebar="collapsed = !collapsed">
      <template #brand><slot name="brand" /></template>
      <slot name="header" :open-menu="() => (drawer = true)" />
    </AppHeader>

    <div class="app-body">
      <AppSidebar :collapsed="collapsed">
        <slot name="sidebar" :collapsed="collapsed" :close="() => {}" />
      </AppSidebar>
      <AppMain><slot /></AppMain>
    </div>

    <!-- Mobile: sidebar thành ngăn kéo, luôn ở dạng đầy đủ -->
    <Drawer v-model:visible="drawer" :header="drawerTitle" style="width: 300px">
      <slot name="sidebar" :collapsed="false" :close="() => (drawer = false)" />
    </Drawer>
  </div>
</template>
