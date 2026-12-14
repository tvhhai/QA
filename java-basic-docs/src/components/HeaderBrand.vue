<script setup>
import { RouterLink } from 'vue-router'
defineProps({ title: String, subtitle: String, logo: { type: String, default: 'J' } })
</script>

<template>
  <RouterLink to="/" class="brand">
    <span class="brand-logo">{{ logo }}</span>
    <span class="brand-text">{{ title }}<small>{{ subtitle }}</small></span>
  </RouterLink>
</template>
