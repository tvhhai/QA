<script setup>
import { computed, nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import SectionBlock from '../components/SectionBlock.vue'
import { getPage } from '../content'

const props = defineProps({ id: { type: String, required: true } })
const page = computed(() => getPage(props.id))

const active = ref('')
let io
onMounted(async () => {
  await nextTick()
  io = new IntersectionObserver(
    (entries) => {
      const vis = entries.filter((e) => e.isIntersecting).sort((a, b) => a.boundingClientRect.top - b.boundingClientRect.top)
      if (vis.length) active.value = vis[0].target.id
    },
    { rootMargin: '-80px 0px -60% 0px' },
  )
  document.querySelectorAll('section.section').forEach((el) => io.observe(el))
})
onBeforeUnmount(() => io?.disconnect())
function go(id) { document.getElementById(id)?.scrollIntoView({ behavior: 'smooth', block: 'start' }) }
</script>

<template>
  <div v-if="page" class="chapter-layout">
    <article class="chapter-body">
      <header class="chapter-head">
        <div class="kicker"><i :class="page.icon"></i> Tham khảo</div>
        <h1>{{ page.title }}</h1>
        <p>{{ page.summary }}</p>
      </header>
      <SectionBlock v-for="(s, i) in page.sections" :key="s.id" :section="s" :index="i" />
    </article>
    <aside class="toc">
      <h4>Trong trang này</h4>
      <a v-for="(s, i) in page.sections" :key="s.id" href="javascript:void 0" :class="{ active: active === s.id }" @click.prevent="go(s.id)">
        <span>{{ i + 1 }}.</span><span>{{ s.title }}</span>
      </a>
    </aside>
  </div>
  <div v-else class="empty"><i class="pi pi-question-circle"></i>Không tìm thấy trang này.</div>
</template>
