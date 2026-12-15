<script setup lang="ts">
// Cheatsheet: mỗi mục = 1 file content/cheatsheet/*.md (front matter: group, icon, title).
// Bố cục masonry: chia thẻ vào N cột (theo bề ngang), mỗi thẻ vào cột đang thấp nhất.
// Thẻ cao đúng theo nội dung, thứ tự đọc vẫn từ trái sang phải.
import { computed, nextTick, onMounted, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useElementSize, useStorage } from '@vueuse/core'
import BlockList from '@/components/BlockList.vue'
import { getCheats } from '@/content'
import { plain } from '@/lib/markdown'

const GROUPS = [
  { id: 'all', label: 'Tất cả', icon: 'pi pi-th-large' },
  { id: 'java', label: 'Java', icon: 'pi pi-code' },
  { id: 'xpath', label: 'XPath', icon: 'pi pi-search' },
  { id: 'playwright', label: 'Playwright', icon: 'pi pi-globe' },
]
const route = useRoute()
const router = useRouter()
const items = getCheats()
const q = useStorage('jbd-cheat-q', '')
const showTips = useStorage('jbd-cheat-tips', true)
const active = computed({
  get: () => (typeof route.query.g === 'string' ? route.query.g : 'java'),
  set: (g: string) => router.replace({ query: { ...route.query, g } }),
})

const visible = computed(() => {
  const s = q.value.trim().toLowerCase()
  const inGroup = active.value === 'all' ? items : items.filter((i) => i.group === active.value)
  if (!s) return inGroup
  return items.filter((i) => (i.title + ' ' + i.text).toLowerCase().includes(s))
})
const count = (g: string) => (g === 'all' ? items.length : items.filter((i) => i.group === g).length)
const blocksOf = (it: (typeof items)[number]) => (showTips.value ? it.blocks : it.blocks.filter((b) => b.type !== 'callout'))
const tipCount = (it: (typeof items)[number]) => it.blocks.filter((b) => b.type === 'callout').length

function jump(key: string) {
  document.getElementById('cheat-' + key)?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}
onMounted(async () => {
  if (route.hash) {
    q.value = ''
    await nextTick()
    document.querySelector(route.hash)?.scrollIntoView({ block: 'start' })
  }
})
const hitTitle = (t: string) => plain(t)

const grid = ref<HTMLElement | null>(null)
const { width } = useElementSize(grid)
const colCount = computed(() => Math.max(1, Math.floor((width.value + 16) / 396)))
// Ước lượng chiều cao bằng số dòng nội dung (mỗi dòng code/bảng/gạch đầu dòng ~ 1 đơn vị).
// Lần đầu dùng ước lượng; sau khi vẽ xong thì đo chiều cao thật (px) và chia lại cho đều.
const measured = ref<Record<string, number>>({})
const weight = (it: (typeof items)[number]) =>
  measured.value[it.key + (showTips.value ? '+' : '-')] ??
  (4 + blocksOf(it).reduce((n, b) => n + ('html' in b ? (b.html.match(/\n|<tr|<li/g)?.length ?? 1) + 2 : 3), 0)) * 22
const columns = computed(() => {
  const cols = Array.from({ length: colCount.value }, () => ({ h: 0, list: [] as typeof items }))
  for (const it of visible.value) {
    const c = cols.reduce((a, b) => (b.h < a.h ? b : a))
    c.list.push(it)
    c.h += weight(it)
  }
  return cols.map((c) => c.list)
})
watch([colCount, showTips, visible], async () => {
  await nextTick()
  const next = { ...measured.value }
  let changed = false
  grid.value?.querySelectorAll<HTMLElement>('.cheat-card').forEach((el) => {
    const k = el.id.slice(6) + (showTips.value ? '+' : '-')
    if (next[k] !== el.offsetHeight) { next[k] = el.offsetHeight; changed = true }
  })
  if (changed) measured.value = next
}, { immediate: true, flush: 'post' })
</script>

<template>
  <div class="cheat-page">
    <header class="cheat-head">
      <h1 class="page-title"><i class="pi pi-bolt"></i> Cheatsheet</h1>
      <p class="page-sub">Tra nhanh cú pháp hay quên, kèm <b>mẹo</b> và <b>chỗ dễ sai</b>. Mỗi khối code có nút sao chép.</p>
    </header>

    <div class="cheat-bar">
      <div class="cheat-tabs" role="tablist">
        <button v-for="g in GROUPS" :key="g.id" type="button" role="tab" class="cheat-tab" :aria-selected="active === g.id && !q" :class="{ on: active === g.id && !q }"
          @click="active = g.id; q = ''">
          <i :class="g.icon"></i> {{ g.label }} <small>{{ count(g.id) }}</small>
        </button>
      </div>
      <label class="cheat-switch"><input v-model="showTips" type="checkbox" /> Hiện mẹo &amp; dễ sai</label>
      <span class="cheat-search">
        <i class="pi pi-search"></i>
        <input v-model="q" type="search" placeholder="Tìm: stream, following-sibling, check()…" aria-label="Tìm trong cheatsheet" />
        <small v-if="q">{{ visible.length }} kết quả</small>
      </span>
    </div>

    <nav class="cheat-jump" aria-label="Nhảy tới mục">
      <button v-for="it in visible" :key="it.key" type="button" @click="jump(it.key)"><i class="pi" :class="it.icon"></i>{{ hitTitle(it.title) }}</button>
    </nav>

    <p v-if="!visible.length" class="empty"><i class="pi pi-search"></i>Không có mục nào khớp “{{ q }}”.</p>
    <div ref="grid" class="cheat-masonry" :style="{ gridTemplateColumns: `repeat(${colCount}, minmax(0, 1fr))` }">
      <div v-for="(col, ci) in columns" :key="ci" class="cheat-col">
      <section v-for="it in col" :id="'cheat-' + it.key" :key="it.key" class="cheat-card" :class="'g-' + it.group">
        <h2>
          <i class="pi" :class="it.icon"></i><span>{{ it.title }}</span>
          <small v-if="tipCount(it)" v-tooltip.left="'Số hộp mẹo / dễ sai'"><i class="pi pi-lightbulb"></i>{{ tipCount(it) }}</small>
        </h2>
        <BlockList :blocks="blocksOf(it)" />
      </section>
      </div>
    </div>
  </div>
</template>
