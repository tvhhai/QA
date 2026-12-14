<script setup>
// Sidebar dính trái. Trạng thái thu nhỏ do AppLayout giữ (nút bật/tắt nằm ở AppHeader). Slot nhận `collapsed`.
defineProps({ collapsed: { type: Boolean, default: false } })
</script>

<template>
  <aside class="app-sidebar" :class="{ 'is-collapsed': collapsed }">
    <div class="app-sidebar-scroll"><slot :collapsed="collapsed" /></div>
  </aside>
</template>
