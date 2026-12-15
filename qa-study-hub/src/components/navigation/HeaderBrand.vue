<script setup lang="ts">
import { RouterLink } from 'vue-router'
withDefaults(defineProps<{ title: string; logo?: string }>(), { logo: 'Q' })
</script>

<template>
  <RouterLink to="/" :aria-label="title" class="brand">
    <span class="brand-logo">{{ logo }}</span>
    <span class="brand-text">{{ title }}</span>
  </RouterLink>
</template>
