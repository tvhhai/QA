<script setup lang="ts">
import { isDark } from '@/theme'
import Button from 'primevue/button'

</script>

<template>
  <Button as="router-link" to="/danh-dau" v-tooltip.bottom="'Đánh dấu và ghi chú'" icon="pi pi-bookmark" text rounded aria-label="Đánh dấu và ghi chú" />
  <Button as="router-link" to="/cheatsheet" v-tooltip.bottom="'Cheatsheet'" icon="pi pi-book" text rounded aria-label="Cheatsheet" />
  <Button :icon="isDark ? 'pi pi-sun' : 'pi pi-moon'" text rounded :aria-pressed="isDark" aria-label="Đổi giao diện sáng/tối" @click="isDark = !isDark" />
</template>
