<script setup lang="ts">
import { RouterLink } from 'vue-router'
import { useDark } from '@vueuse/core'
import Button from 'primevue/button'
import { useProgress } from '@/stores/progress'

const progress = useProgress()
const isDark = useDark({ selector: 'html', attribute: 'class', valueDark: 'app-dark', valueLight: '' })
</script>

<template>
  <RouterLink to="/danh-dau" v-tooltip.bottom="'Mục đã đánh dấu'">
    <Button icon="pi pi-bookmark" text rounded aria-label="Đã đánh dấu" :badge="progress.bookmarkCount ? String(progress.bookmarkCount) : undefined" badgeSeverity="warn" />
  </RouterLink>
  <RouterLink to="/cheatsheet" v-tooltip.bottom="'Cheatsheet'">
    <Button icon="pi pi-bolt" text rounded aria-label="Cheatsheet" />
  </RouterLink>
  <Button :icon="isDark ? 'pi pi-sun' : 'pi pi-moon'" text rounded aria-label="Đổi giao diện sáng/tối" @click="isDark = !isDark" />
</template>
