<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink } from 'vue-router'
import ProgressBar from 'primevue/progressbar'
import Tag from 'primevue/tag'
import DocShell from '@/components/DocShell.vue'
import JavaFiles from '@/components/JavaFiles.vue'
import { getChapter, getChapters } from '@/content'
import { useProgress } from '@/stores/progress'

const props = defineProps<{ id: string }>()
const progress = useProgress()
const chapter = computed(() => getChapter(props.id))
const chapters = getChapters()
const idx = computed(() => chapters.findIndex((c) => c.id === props.id))
const prev = computed(() => chapters[idx.value - 1])
const next = computed(() => chapters[idx.value + 1])
const pct = computed(() => (chapter.value ? progress.chapterProgress(chapter.value) : { percent: 0, done: 0, total: 0 }))
const extraToc = [{ id: 'ma-nguon', title: 'Làm bài tập trên máy', icon: 'pi pi-github' }]
</script>

<template>
  <DocShell v-if="chapter" :sections="chapter.sections" toc-title="Trong chương này" :extra-toc="extraToc">
    <template #head>
      <nav class="crumbs" aria-label="Đường dẫn">
        <RouterLink to="/">Trang chủ</RouterLink><i class="pi pi-angle-right"></i>
        <span>{{ chapter.group === 'Nâng cao' ? 'Java nâng cao' : 'Java cơ bản' }}</span><i class="pi pi-angle-right"></i>
        <b>Chương {{ chapter.order }}</b>
      </nav>
      <header class="chapter-head">
        <div class="kicker"><i :class="chapter.icon"></i> Chương {{ chapter.order }}</div>
        <h1>{{ chapter.title }}</h1>
        <p>{{ chapter.summary }}</p>
        <div class="chip-row">
          <Tag icon="pi pi-clock" :value="chapter.time" severity="secondary" />
          <Tag icon="pi pi-list-check" :value="`${chapter.exerciseCount} bài tập`" severity="warn" />
          <Tag icon="pi pi-file" :value="chapter.cls + '.java'" severity="info" />
        </div>
        <div class="head-progress">
          <ProgressBar :value="pct.percent" :showValue="false" style="height:6px" />
          <small>{{ pct.done }}/{{ pct.total }} mục hoàn thành ({{ pct.percent }}%)</small>
        </div>
      </header>
    </template>

    <section id="ma-nguon" class="section toc-target">
      <div class="section-head"><span class="sec-num"><i class="pi pi-github" style="font-size:16px"></i></span><h2>Làm bài tập trên máy</h2></div>
      <div class="how-to">
        <div class="step"><b>1</b><div>Mở thư mục <code>02-java-basic</code> bằng IDE (IntelliJ / VS Code), mở file <code>{{ chapter.files.stub }}</code>.</div></div>
        <div class="step"><b>2</b><div>Viết code thay các dòng <code>TODO</code> theo đề ở trên.</div></div>
        <div class="step"><b>3</b><div>Chạy thử: bấm <b>Run</b> ở hàm <code>main</code> của <code>{{ chapter.cls }}Chay</code>, hoặc dùng PowerShell (đứng ở <code>02-java-basic</code>):</div></div>
      </div>
      <div class="code-block"><div class="code-head"><span>powershell</span><button type="button" class="copy-btn" data-copy><i class="pi pi-copy"></i><span>Sao chép</span></button></div><pre class="shiki"><code>.\tools\chay.ps1 {{ chapter.id }}</code></pre></div>
      <p class="muted-note">Chương trình in <code>✓ biểu_thức -&gt; kết_quả</code> (đúng) hoặc <code>✗ ... (mong đợi: ...)</code> (chưa đúng); bài chưa làm hiện <code>… chưa làm</code>. Sửa rồi chạy lại tới khi hết <code>✗</code>.</p>
      <JavaFiles :chapter="chapter" />
    </section>

    <template #foot>
      <nav class="pager">
        <RouterLink v-if="prev" :to="{ name: 'chapter', params: { id: prev.id } }" class="pager-card">
          <small><i class="pi pi-arrow-left"></i> Chương {{ prev.order }}</small><b>{{ prev.title }}</b>
        </RouterLink><span v-else></span>
        <RouterLink v-if="next" :to="{ name: 'chapter', params: { id: next.id } }" class="pager-card right">
          <small>Chương {{ next.order }} <i class="pi pi-arrow-right"></i></small><b>{{ next.title }}</b>
        </RouterLink>
      </nav>
    </template>
  </DocShell>
  <div v-else class="empty"><i class="pi pi-question-circle"></i>Không tìm thấy chương này.</div>
</template>
