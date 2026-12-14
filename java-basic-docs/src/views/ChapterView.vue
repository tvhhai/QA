<script setup>
import { computed, nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import ProgressBar from 'primevue/progressbar'
import Tag from 'primevue/tag'
import Button from 'primevue/button'
import Divider from 'primevue/divider'
import SectionBlock from '../components/SectionBlock.vue'
import JavaFiles from '../components/JavaFiles.vue'
import { getChapter, getChapters } from '../content'
import { useProgress } from '../stores/progress'

const props = defineProps({ id: { type: String, required: true } })
const progress = useProgress()
const chapter = computed(() => getChapter(props.id))
const chapters = getChapters()
const idx = computed(() => chapters.findIndex((c) => c.id === props.id))
const prev = computed(() => chapters[idx.value - 1])
const next = computed(() => chapters[idx.value + 1])
const pct = computed(() => (chapter.value ? progress.chapterProgress(chapter.value) : { percent: 0, done: 0, total: 0 }))

// Scrollspy: highlight mục đang đọc ở cột "Trong chương này".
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
  document.querySelectorAll('section.section, #ma-nguon').forEach((el) => io.observe(el))
})
onBeforeUnmount(() => io?.disconnect())
function go(id) { document.getElementById(id)?.scrollIntoView({ behavior: 'smooth', block: 'start' }) }
</script>

<template>
  <div v-if="chapter" class="chapter-layout">
    <article class="chapter-body">
      <header class="chapter-head">
        <div class="kicker"><i :class="chapter.icon"></i> Chương {{ chapter.order }}</div>
        <h1>{{ chapter.title }}</h1>
        <p>{{ chapter.summary }}</p>
        <div class="chip-row">
          <Tag icon="pi pi-clock" :value="chapter.time" severity="secondary" />
          <Tag icon="pi pi-list-check" :value="`${chapter.exerciseCount} bài tập`" severity="warn" />
          <Tag icon="pi pi-file" :value="chapter.cls + '.java'" severity="info" />
        </div>
        <div style="margin-top:16px">
          <ProgressBar :value="pct.percent" :showValue="false" style="height:8px" />
          <small style="color:var(--muted)">{{ pct.done }}/{{ pct.total }} mục hoàn thành ({{ pct.percent }}%)</small>
        </div>
      </header>

      <SectionBlock v-for="(s, i) in chapter.sections" :key="s.id" :section="s" :index="i" />

      <section id="ma-nguon" class="section">
        <div class="section-head"><span class="sec-num"><i class="pi pi-github" style="font-size:16px"></i></span><h2>Làm bài tập trên máy</h2></div>
        <div class="how-to">
          <div class="step"><b>1</b><div>Mở thư mục <code>02-java-basic</code> bằng IDE (IntelliJ / VS Code), mở file <code>{{ chapter.files.stub }}</code>.</div></div>
          <div class="step"><b>2</b><div>Viết code thay các dòng <code>TODO</code> theo đề ở trên.</div></div>
          <div class="step"><b>3</b><div>Chạy thử chương này — bấm <b>Run</b> ở hàm <code>main</code> của <code>{{ chapter.cls }}Chay</code> trong IDE, hoặc dùng PowerShell (đứng ở <code>02-java-basic</code>):</div></div>
        </div>
        <div class="code-block"><div class="code-head"><span>powershell</span><button type="button" class="copy-btn" data-copy><i class="pi pi-copy"></i><span>Sao chép</span></button></div><pre class="shiki"><code>.\tools\chay.ps1 {{ chapter.id }}</code></pre></div>
        <p style="color:var(--muted);font-size:14px">Chương trình in từng dòng <code>✓ biểu_thức -&gt; kết_quả</code> (đúng) hoặc <code>✗ ... (mong đợi: ...)</code> (chưa đúng); bài chưa làm hiện <code>… chưa làm</code>. Sửa → chạy lại cho tới khi hết <code>✗</code>. Xem nội dung 3 file bên dưới (đề, chạy thử, đáp án):</p>
        <JavaFiles :chapter="chapter" />
      </section>

      <Divider />
      <nav style="display:flex;justify-content:space-between;gap:12px;flex-wrap:wrap">
        <RouterLink v-if="prev" :to="{ name: 'chapter', params: { id: prev.id } }" style="text-decoration:none">
          <Button severity="secondary" outlined icon="pi pi-arrow-left" :label="`Chương ${prev.order}: ${prev.title}`" />
        </RouterLink><span v-else></span>
        <RouterLink v-if="next" :to="{ name: 'chapter', params: { id: next.id } }" style="text-decoration:none">
          <Button icon="pi pi-arrow-right" iconPos="right" :label="`Chương ${next.order}: ${next.title}`" />
        </RouterLink>
      </nav>
    </article>

    <aside class="toc">
      <h4>Trong chương này</h4>
      <a v-for="(s, i) in chapter.sections" :key="s.id" href="javascript:void 0" :class="{ active: active === s.id, done: progress.isSectionDone(s.id) }" @click.prevent="go(s.id)">
        <span>{{ i + 1 }}.</span><span>{{ s.title }}</span>
      </a>
      <a href="javascript:void 0" :class="{ active: active === 'ma-nguon' }" @click.prevent="go('ma-nguon')"><span><i class="pi pi-github"></i></span><span>Làm bài tập trên máy</span></a>
    </aside>
  </div>
  <div v-else class="empty"><i class="pi pi-question-circle"></i>Không tìm thấy chương này.</div>
</template>
