<script setup lang="ts">
import { ref, watch } from 'vue'
import Tabs from 'primevue/tabs'
import TabList from 'primevue/tablist'
import Tab from 'primevue/tab'
import TabPanels from 'primevue/tabpanels'
import TabPanel from 'primevue/tabpanel'
import Button from 'primevue/button'
import Message from 'primevue/message'
import { loadJava } from '@/content/reader'
import { highlightCode } from '@/lib/markdown'
import type { Chapter, JavaKind } from '@/types'

const props = defineProps<{ chapter: Chapter }>()
const tab = ref<string | number>('stub')
const html = ref<Partial<Record<JavaKind, string>>>({})
const unlocked = ref(false)

async function ensure(kind: JavaKind) {
  if (html.value[kind]) return
  const code = await loadJava(props.chapter, kind)
  html.value[kind] = `<div class="code-block"><div class="code-head"><span>${props.chapter.files[kind]}</span>
    <button type="button" class="copy-btn" data-copy><i class="pi pi-copy"></i><span>Sao chép</span></button></div>${highlightCode(code, 'java')}</div>`
}
watch(tab, (k) => { if (k !== 'solution' || unlocked.value) ensure(k as JavaKind) }, { immediate: true })
function unlock() { unlocked.value = true; ensure('solution') }
</script>

<template>
  <Tabs v-model:value="tab" class="files-panel">
    <TabList>
      <Tab value="stub"><i class="pi pi-file-edit" style="margin-right:6px"></i>Đề (khung code)</Tab>
      <Tab value="chay"><i class="pi pi-play" style="margin-right:6px"></i>Chạy thử (in kết quả)</Tab>
      <Tab value="solution"><i class="pi pi-lock-open" style="margin-right:6px"></i>Đáp án</Tab>
    </TabList>
    <TabPanels>
      <TabPanel value="stub">
        <Message severity="info" :closable="false" size="small">Mở file này trong IDE, thay các dòng <code>throw new UnsupportedOperationException</code> bằng code thật.</Message>
        <div v-html="html.stub"></div>
      </TabPanel>
      <TabPanel value="chay">
        <Message severity="secondary" :closable="false" size="small">File chạy thử có sẵn — <b>đừng sửa</b>. Chạy nó (hàm <code>main</code>) sẽ in <code>✓</code> / <code>✗</code> từng ví dụ để bạn tự so với kết quả mong đợi.</Message>
        <div v-html="html.chay"></div>
      </TabPanel>
      <TabPanel value="solution">
        <div v-if="!unlocked" class="empty">
          <i class="pi pi-lock"></i>
          <p>Hãy tự thử ít nhất 15–20 phút trước khi xem đáp án — bí quá hãy dùng nút "Gợi ý" ở từng bài.</p>
          <Button label="Tôi đã thử xong, hiện đáp án" icon="pi pi-eye" severity="warn" outlined @click="unlock" />
        </div>
        <div v-else v-html="html.solution"></div>
      </TabPanel>
    </TabPanels>
  </Tabs>
</template>
