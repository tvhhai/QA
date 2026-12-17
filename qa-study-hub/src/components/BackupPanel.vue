<script setup lang="ts">
import { ref } from 'vue'
import { useProgress } from '@/stores/progress'
import { parseBackup, mergeBackup, emptyBackup, type Backup } from '@/lib/backup'

import { syncEnabled, syncStatus, runSync, syncing, paused } from '@/stores/gitSync'
const picker = ref<HTMLInputElement>()
const progress = useProgress()
const message = ref('')
const token = ref('')
const busy = ref(false)
const previousCopy = ref(localStorage.getItem('qa-before-merge'))
function download(previous = false) {
  const url = URL.createObjectURL(
    new Blob(
      [previous && previousCopy.value ? previousCopy.value : JSON.stringify(progress.snapshot(), null, 2)],
      { type: 'application/json' },
    ),
  )
  const a = document.createElement('a')
  a.href = url
  a.download = 'qa-' + Date.now() + '.json'
  a.click()
  setTimeout(() => URL.revokeObjectURL(url), 1000)
}
function apply(data: Backup) {
  localStorage.setItem('qa-before-merge', JSON.stringify(progress.snapshot()))
  previousCopy.value = localStorage.getItem('qa-before-merge')
  progress.restore(data)
}
async function upload(event: Event) {
  const input = event.target as HTMLInputElement
  const file = input.files?.[0]
  input.value = ''
  if (!file) return
  try {
    const backup = parseBackup(JSON.parse(await file.text()))
    if (!confirm('Gộp dữ liệu từ tệp với tiến độ hiện tại?')) return
    apply(mergeBackup(progress.snapshot(), backup))
    message.value = 'Đã gộp bản sao.'
  } catch {
    message.value = 'Không thể nhập. Kiểm tra tệp và dung lượng lưu trữ.'
  }
}
async function sync() {
  busy.value = true
  const headers = { Authorization: 'Bearer ' + token.value.trim(), 'Content-Type': 'application/json' }
  const url = 'http://127.0.0.1:8787/progress'
  try {
    const response = await fetch(url, { headers, signal: AbortSignal.timeout(6000) })
    if (!response.ok) throw Error()
    const { id, revision, value } = await response.json()
    const previous = JSON.parse(localStorage.getItem('qa-sync-base') || 'null')
    const base =
      previous?.id === id && previous.revision <= revision ? parseBackup(previous.value) : emptyBackup()
    const local = progress.snapshot()
    const merged = mergeBackup(local, value === null ? emptyBackup() : parseBackup(value), base)
    const write = await fetch(url, {
      headers,
      method: 'PUT',
      body: JSON.stringify({ id, revision, value: merged }),
      signal: AbortSignal.timeout(6000),
    })
    if (write.status === 409) {
      message.value = 'Máy khác vừa lưu. Hãy đồng bộ lại.'
      return
    }
    if (!write.ok) throw Error()
    apply(mergeBackup(progress.snapshot(), merged, local))
    localStorage.setItem('qa-sync-base', JSON.stringify({ id, revision: revision + 1, value: merged }))
    message.value = 'Đã đồng bộ bản ' + (revision + 1) + '.'
  } catch {
    message.value = 'Chưa đồng bộ được. Kiểm tra dịch vụ SQLite, khóa và dung lượng trình duyệt.'
  } finally {
    busy.value = false
  }
}
</script>
<template>
  <section>
    <h2 id="sync">Sao lưu và đồng bộ</h2>
    <template v-if="syncEnabled">
      <b>GitHub · tvhhai/QA · study-progress</b>
      <p role="status">{{ syncStatus }}</p>
      <div>
        <button :disabled="syncing || busy || paused" @click="runSync()">Đồng bộ GitHub</button>
        <button :disabled="syncing" @click="paused = !paused">
          {{ paused ? 'Tiếp tục đồng bộ' : 'Tạm dừng tự động' }}
        </button>
      </div>
    </template>
    <p v-else>Đang lưu trên trình duyệt. Để tự đồng bộ với GitHub, xem mục thiết lập trong README.</p>
    <p>
      Tải tệp để chuyển máy hoặc nhập tệp để gộp tiến độ, ghi chú, lịch ôn và câu đã lưu. Khi cả hai bản cùng
      sửa một ghi chú, nội dung khác nhau được giữ lại.
    </p>
    <div>
      <button @click="download()">Tải bản sao JSON</button>
      <button v-if="previousCopy" @click="download(true)">Tải bản trước khi gộp</button>
      <button :disabled="busy" @click="picker?.click()">Nhập bản sao</button>
      <input ref="picker" type="file" hidden accept=".json" @change="upload" />
    </div>
    <details>
      <summary>Đồng bộ hai máy qua SQLite</summary>
      <p>
        Chạy <code>pnpm sync:serve</code> trên một máy. Máy khác dùng đường hầm SSH tới cổng 8787 của máy đó.
        Nhập khóa hiện trong terminal rồi bấm đồng bộ trên từng máy mỗi khi đổi máy.
      </p>
      <div>
        <input
          v-model="token"
          type="password"
          autocomplete="off"
          placeholder="Khóa đồng bộ"
          aria-label="Khóa đồng bộ"
        />
        <button :disabled="busy || !token.trim()" @click="sync">
          {{ busy ? 'Đang đồng bộ…' : 'Đồng bộ ngay' }}
        </button>
      </div>
    </details>
    <p role="status">{{ message }}</p>
  </section>
</template>
<style scoped>
section {
  border-top: 1px solid var(--line);
  margin-top: 32px;
}
p {
  max-width: 70ch;
  color: var(--secondary);
}
div {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin: 14px 0;
}
button,
input {
  border-radius: 7px;
  padding: 10px 14px;
  font: inherit;
  color: inherit;
  border: 1px solid var(--line);
  background: var(--card);
  max-width: 100%;
}
button,
summary {
  cursor: pointer;
  color: var(--primary);
  font-weight: 600;
}
button:disabled {
  opacity: 0.5;
}
</style>
