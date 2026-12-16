<script setup lang="ts">
// Thanh trên cùng (sticky). Thứ tự: ☰ (mobile) · slot #brand (logo) · nút thu nhỏ sidebar (desktop) · slot mặc định.
import Button from 'primevue/button'
defineProps<{ collapsed: boolean }>()
defineEmits<{ 'open-menu': []; 'toggle-sidebar': [] }>()
</script>

<template>
  <header class="app-header">
    <Button class="app-menu-btn" icon="pi pi-bars" text rounded aria-label="Mở menu" @click="$emit('open-menu')" />
    <slot name="brand" />
    <Button class="app-collapse-btn" :icon="collapsed ? 'pi pi-angle-double-right' : 'pi pi-angle-double-left'" text rounded severity="secondary"
      :aria-label="collapsed ? 'Mở rộng sidebar' : 'Thu nhỏ sidebar'" v-tooltip.bottom="collapsed ? 'Mở rộng sidebar ( \\ )' : 'Thu nhỏ sidebar ( \\ )'"
      @click="$emit('toggle-sidebar')" />
    <slot />
  </header>
</template>
