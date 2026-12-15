<script setup>
import { ref, computed } from 'vue'
import { renderMd } from '../lib/markdown'

// Mỗi mục = 1 file trong content/cheatsheet/*.md, đầu file có: group, icon, title.
const raw = import.meta.glob('../content/cheatsheet/*.md', { query: '?raw', import: 'default', eager: true })

const groups = [
  { id: 'java', label: 'Java', icon: 'pi-code' },
  { id: 'xpath', label: 'XPath', icon: 'pi-search' },
  { id: 'playwright', label: 'Playwright', icon: 'pi-globe' },
]

function parse(text) {
  const m = text.replace(/^﻿/, '').match(/^---\r?\n([\s\S]*?)\r?\n---\r?\n([\s\S]*)$/)
  const meta = {}
  m[1].split(/\r?\n/).forEach((l) => {
    const i = l.indexOf(':')
    if (i > 0) meta[l.slice(0, i).trim()] = l.slice(i + 1).trim()
  })
  return { ...meta, html: renderMd(m[2].trim()) }
}

const items = Object.keys(raw).sort().map((k) => parse(raw[k]))
const active = ref('java')
const q = ref('')

const visible = computed(() => {
  const s = q.value.trim().toLowerCase()
  if (!s) return items.filter((i) => i.group === active.value)
  return items.filter((i) => (i.title + ' ' + i.html.replace(/<[^>]+>/g, ' ')).toLowerCase().includes(s))
})
const count = (g) => items.filter((i) => i.group === g).length
</script>

<template>
  <div>
    <h1 style="letter-spacing:-.02em;margin-top:0"><i class="pi pi-bolt" style="color:var(--accent)"></i> Cheatsheet</h1>
    <p style="color:var(--muted)">Tra nhanh những thứ hay quên nhất: Java, XPath, Playwright. Mỗi khối code có nút sao chép.</p>
    <div style="display:flex;flex-wrap:wrap;gap:8px;align-items:center;margin:12px 0 16px">
      <button v-for="g in groups" :key="g.id" type="button" class="cheat-tab" :class="{ on: active === g.id && !q }" @click="active = g.id; q = ''">
        <i class="pi" :class="g.icon"></i> {{ g.label }} <small>{{ count(g.id) }}</small>
      </button>
      <input v-model="q" type="search" placeholder="Tìm trong cheatsheet..." class="cheat-search" />
    </div>
    <p v-if="!visible.length" style="color:var(--muted)">Không có mục nào khớp.</p>
    <div class="cheat-grid">
      <section v-for="p in visible" :key="p.title" class="panel">
        <h2><i class="pi" :class="p.icon" style="color:var(--accent);margin-right:8px"></i>{{ p.title }}</h2>
        <div class="prose" v-html="p.html"></div>
      </section>
    </div>
  </div>
</template>

<style scoped>
.cheat-tab { border: 1px solid var(--border, #d0d7de); background: transparent; color: inherit; border-radius: 999px; padding: 6px 14px; cursor: pointer; font: inherit; }
.cheat-tab.on { background: var(--accent); color: #fff; border-color: var(--accent); }
.cheat-tab small { opacity: .7; margin-left: 4px; }
.cheat-search { margin-left: auto; min-width: 220px; padding: 6px 12px; border-radius: 8px; border: 1px solid var(--border, #d0d7de); background: transparent; color: inherit; font: inherit; }
</style>
