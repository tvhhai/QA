<script setup lang="ts">
// Cheatsheet: mỗi mục = 1 file content/cheatsheet/*.md (front matter: group, icon, title).
// Bố cục masonry: chia thẻ vào N cột (theo bề ngang), mỗi thẻ vào cột đang thấp nhất.
// Thẻ cao đúng theo nội dung, thứ tự đọc vẫn từ trái sang phải.
import { computed, nextTick, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useElementSize, useStorage } from '@vueuse/core'
import { usePrefs } from '@/stores/prefs'
import comparisons from '@/content/comparisons.json'
import BlockList from '@/components/BlockList.vue'
import { getCheats } from '@/content/cheats'
import { normalizeSearch } from '@/lib/search'
import { plain } from '@/lib/markdown'

const prefs = usePrefs()
const comparison = (key: string) => comparisons[key as keyof typeof comparisons]
const GROUPS = [
  { id: 'all', label: 'Tất cả' },
  { id: 'java', label: 'Java' },
  { id: 'xpath', label: 'XPath' },
  { id: 'playwright', label: 'Playwright' },
]
const route = useRoute()
const router = useRouter()
const items = getCheats()
const q = useStorage('jbd-cheat-q', '')
q.value = q.value.trim()
const syntaxOnly = useStorage('qa-syntax-only', false)
const showTips = useStorage('jbd-cheat-tips', true)
const active = computed({
  get: () =>
    typeof route.query.g === 'string' && GROUPS.some((g) => g.id === route.query.g) ? route.query.g : 'java',
  set: (g: string) => router.replace({ query: { ...route.query, g } }),
})

const visible = computed(() => {
  const s = normalizeSearch(q.value)
  const inGroup = active.value === 'all' ? items : items.filter((i) => i.group === active.value)
  if (!s) return inGroup
  return inGroup.filter((i) => normalizeSearch(i.title + ' ' + i.text).includes(s))
})
const count = (g: string) => (g === 'all' ? items.length : items.filter((i) => i.group === g).length)
const blocksOf = (it: (typeof items)[number]) =>
  showTips.value ? it.blocks : it.blocks.filter((b) => b.type !== 'callout')

function jump(event: Event) {
  const select = event.target as HTMLSelectElement
  const key = select.value
  select.value = ''
  document.getElementById('cheat-' + key)?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}
watch(
  () => route.hash,
  async () => {
    if (route.hash) {
      syntaxOnly.value = false
      q.value = ''
      await nextTick()
      document.getElementById(route.hash.slice(1))?.scrollIntoView({ block: 'start' })
    }
  },
  { immediate: true },
)
const hitTitle = (t: string) => plain(t)

const grid = ref<HTMLElement | null>(null)
const { width } = useElementSize(grid)
const singleColumn = useStorage('jbd-cheat-single', false)
const canSplit = computed(() => width.value >= 940 && visible.value.length > 1)
const colCount = computed(() => (canSplit.value && !singleColumn.value ? 2 : 1))
// Ước lượng chiều cao bằng số dòng nội dung (mỗi dòng code/bảng/gạch đầu dòng ~ 1 đơn vị).
// Lần đầu dùng ước lượng; sau khi vẽ xong thì đo chiều cao thật (px) và chia lại cho đều.
const measured = ref<Record<string, number>>({})
const weight = (it: (typeof items)[number]) =>
  measured.value[it.key + (showTips.value ? '+' : '-')] ??
  (4 +
    blocksOf(it).reduce(
      (n, b) => n + ('html' in b ? (b.html.match(/\n|<tr|<li/g)?.length ?? 1) + 2 : 3),
      0,
    )) *
    22
const columns = computed(() => {
  const cols = Array.from({ length: colCount.value }, () => ({ h: 0, list: [] as typeof items }))
  for (const it of visible.value) {
    const c = cols.reduce((a, b) => (b.h < a.h ? b : a))
    c.list.push(it)
    c.h += weight(it)
  }
  return cols.map((c) => c.list)
})
watch(
  [colCount, showTips, visible, syntaxOnly, () => prefs.frontend],
  async () => {
    await nextTick()
    const next = { ...measured.value }
    let changed = false
    grid.value?.querySelectorAll<HTMLElement>('.cheat-card').forEach((el) => {
      const k = el.id.slice(6) + (showTips.value ? '+' : '-')
      if (next[k] !== el.offsetHeight) {
        next[k] = el.offsetHeight
        changed = true
      }
    })
    if (changed) measured.value = next
  },
  { immediate: true, flush: 'post' },
)
</script>

<template>
  <div class="cheat-page" :class="{ syntax: syntaxOnly }">
    <h1 class="page-title">Cheatsheet</h1>
    <p class="page-sub">Tra cứu cú pháp Java, XPath và Playwright.</p>
    <div class="cheat-bar">
      <div class="cheat-tabs" role="group" aria-label="Chủ đề">
        <button
          v-for="g in GROUPS"
          :key="g.id"
          type="button"
          :aria-pressed="active === g.id"
          @click="active = g.id"
        >
          {{ g.label }} <small>{{ count(g.id) }}</small>
        </button>
      </div>
      <input
        v-model="q"
        type="search"
        @blur="q = q.trim()"
        placeholder="Tìm trong chủ đề"
        aria-label="Tìm trong cheatsheet"
      />
      <select v-if="visible.length" aria-label="Đi tới mục" @change="jump">
        <option disabled selected value="">Đi tới mục ({{ visible.length }})</option>
        <option v-for="it in visible" :key="it.key" :value="it.key">{{ hitTitle(it.title) }}</option>
      </select>
      <label v-if="canSplit"><input v-model="singleColumn" type="checkbox" /> Một cột</label>
      <label v-if="active === 'java' || active === 'all'"
        ><input type="checkbox" v-model="prefs.frontend" /> JS/TS</label
      >
      <label><input v-model="syntaxOnly" type="checkbox" /> Chỉ cú pháp</label>
      <label v-if="!syntaxOnly"><input v-model="showTips" type="checkbox" /> Hiện lưu ý</label>
    </div>
    <p v-if="!visible.length" role="status">
      Không tìm thấy kết quả trong chủ đề này.
      <button type="button" class="clear" @click="q = ''">Xóa tìm kiếm</button>
    </p>
    <div
      ref="grid"
      class="cheat-masonry"
      :class="{ single: colCount === 1 }"
      :style="{ gridTemplateColumns: `repeat(${colCount}, minmax(0, 1fr))` }"
    >
      <div v-for="(col, ci) in columns" :key="ci" class="cheat-col">
        <section v-for="it in col" :id="'cheat-' + it.key" :key="it.key" class="cheat-card">
          <h2>
            <small v-if="active === 'all'">{{ GROUPS.find((g) => g.id === it.group)?.label }}</small>
            {{ it.title }}
          </h2>
          <div v-if="prefs.frontend && comparison(it.key)" class="pair">
            <div v-for="(example, i) in comparison(it.key)" :key="example">
              <b>{{ i ? 'JS/TS' : 'Java' }}</b><code>{{ example }}</code>
            </div>
          </div>
          <BlockList :blocks="blocksOf(it)" />
        </section>
      </div>
    </div>
  </div>
</template>

<style scoped>
.pair {
  background: var(--code-chip);
  padding: 10px;
  border-radius: 6px;
  margin: 10px 0;
}
.pair div {
  display: grid;
  grid-template-columns: 54px minmax(0, 1fr);
  font-size: 13px;
}
.pair code {
  font-family: var(--font-mono);
  overflow-wrap: anywhere;
}
.pair b {
  color: var(--primary);
}
.syntax :deep(.cheat-card:has(.code-block, .table-wrap) .prose > :is(p, ul, ol, blockquote):not(:has(code))) {
  display: none;
}
.syntax :deep(.cheat-card:has(.code-block, .table-wrap) .callout) {
  display: none;
}
.cheat-page {
  width: 100%;
}
.cheat-bar {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  margin: 16px 0 24px;
  font-size: 14px;
}
.cheat-tabs {
  display: flex;
  gap: clamp(10px, 2vw, 26px);
  width: 100%;
  border-bottom: 1px solid var(--line);
}
button {
  cursor: pointer;
  background: transparent;
  color: var(--secondary);
  padding: 10px 0;
  border: none;
  font: inherit;
}
button:hover,
.clear {
  color: var(--primary);
  text-decoration: underline;
}
button[aria-pressed='true'] {
  color: var(--primary);
  box-shadow: inset 0 -2px;
  font-weight: 600;
}
.cheat-tabs small {
  margin-left: 3px;
}
select,
input[type='search'] {
  background: var(--card);
  color: inherit;
  border: 1px solid var(--line);
  border-radius: 7px;
  padding: 0 12px;
  height: 42px;
  font: inherit;
  min-width: 0;
}
select {
  width: 175px;
}
input[type='search'] {
  flex: 1;
}
label {
  display: flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
}
input[type='checkbox'] {
  accent-color: var(--primary);
  width: 16px;
  height: 16px;
}
@media (max-width: 640px) {
  .cheat-tabs small {
    display: none;
  }
  .cheat-tabs {
    justify-content: space-between;
  }
  input[type='search'] {
    flex-basis: 100%;
  }
  select {
    flex: 1 1 100%;
  }
}
</style>
