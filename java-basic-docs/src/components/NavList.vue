<script setup>
import { RouterLink } from 'vue-router'
import { getChapters, getPages } from '../content'
import { useProgress } from '../stores/progress'

defineEmits(['navigate'])
defineProps({ collapsed: { type: Boolean, default: false } })
const chapters = getChapters()
const pages = getPages()
const basic = chapters.filter((c) => c.group !== 'Nâng cao')
const advanced = chapters.filter((c) => c.group === 'Nâng cao')
const progress = useProgress()
</script>

<template>
  <nav class="nav-list" :class="{ 'is-collapsed': collapsed }">
    <RouterLink to="/" class="nav-item" exact-active-class="is-active" @click="$emit('navigate')">
      <span class="nav-num"><i class="pi pi-home" style="font-size:12px"></i></span>
      <span class="nav-label">Tổng quan & lộ trình</span>
    </RouterLink>
    <div class="nav-title">Cơ bản</div>
    <RouterLink v-for="c in basic" :key="c.id" :to="{ name: 'chapter', params: { id: c.id } }" class="nav-item" v-tooltip.right="collapsed ? c.title : null" @click="$emit('navigate')">
      <span class="nav-num" :class="{ done: progress.chapterProgress(c).percent === 100 }">
        <i v-if="progress.chapterProgress(c).percent === 100" class="pi pi-check" style="font-size:11px"></i>
        <template v-else>{{ c.order }}</template>
      </span>
      <span class="nav-label">{{ c.title }}</span>
      <span class="nav-pct">{{ progress.chapterProgress(c).percent }}%</span>
    </RouterLink>
    <div class="nav-title">Nâng cao (Java 21)</div>
    <RouterLink v-for="c in advanced" :key="c.id" :to="{ name: 'chapter', params: { id: c.id } }" class="nav-item" v-tooltip.right="collapsed ? c.title : null" @click="$emit('navigate')">
      <span class="nav-num" :class="{ done: progress.chapterProgress(c).percent === 100 }">
        <i v-if="progress.chapterProgress(c).percent === 100" class="pi pi-check" style="font-size:11px"></i>
        <template v-else>{{ c.order }}</template>
      </span>
      <span class="nav-label">{{ c.title }}</span>
      <span class="nav-pct">{{ progress.chapterProgress(c).percent }}%</span>
    </RouterLink>
    <div class="nav-title">Tham khảo</div>
    <RouterLink v-for="p in pages" :key="p.id" :to="{ name: 'page', params: { id: p.id } }" class="nav-item" v-tooltip.right="collapsed ? p.title : null" @click="$emit('navigate')">
      <span class="nav-num"><i :class="p.icon" style="font-size:12px"></i></span>
      <span class="nav-label">{{ p.title }}</span>
    </RouterLink>
    <div class="nav-title">Công cụ</div>
    <RouterLink to="/danh-dau" class="nav-item" v-tooltip.right="collapsed ? 'Đã đánh dấu' : null" @click="$emit('navigate')">
      <span class="nav-num"><i class="pi pi-bookmark" style="font-size:12px"></i></span>
      <span class="nav-label">Đã đánh dấu</span>
      <span class="nav-pct">{{ progress.bookmarkCount }}</span>
    </RouterLink>
    <RouterLink to="/cheatsheet" class="nav-item" v-tooltip.right="collapsed ? 'Cheatsheet' : null" @click="$emit('navigate')">
      <span class="nav-num"><i class="pi pi-bolt" style="font-size:12px"></i></span>
      <span class="nav-label">Cheatsheet</span>
    </RouterLink>
  </nav>
</template>
