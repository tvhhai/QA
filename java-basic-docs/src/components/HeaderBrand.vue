<script setup lang="ts">
import { RouterLink } from 'vue-router'
withDefaults(defineProps<{ title: string; subtitle?: string; logo?: string }>(), { subtitle: '', logo: 'J' })
</script>

<template>
  <RouterLink to="/" class="brand">
    <span class="brand-logo">{{ logo }}</span>
    <span class="brand-text">{{ title }}<small>{{ subtitle }}</small></span>
  </RouterLink>
</template>
