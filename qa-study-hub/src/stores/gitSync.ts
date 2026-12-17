import { computed, ref, watch, onBeforeUnmount } from 'vue'
import { useEventListener, useStorage } from '@vueuse/core'
import { useProgress } from './progress'
import type { Backup } from '@/lib/backup'

export const syncEnabled = __QA_GIT_SYNC__
export const paused = useStorage('qa-git-paused', false)
export const syncing = ref(false)
const status = ref('Chờ đồng bộ')
const failed = ref(false)
export const syncStatus = computed(() => (paused.value ? 'Đã tạm dừng đồng bộ GitHub' : status.value))
export const syncIcon = computed(
  () =>
    'pi ' +
    (syncing.value
      ? 'pi-spin pi-sync'
      : paused.value
        ? 'pi-pause'
        : failed.value
          ? 'pi-exclamation-circle'
          : 'pi-cloud'),
)
let timer: ReturnType<typeof setTimeout>
function schedule(ms: number) {
  clearTimeout(timer)
  if (!paused.value) timer = setTimeout(() => void runSync(), ms)
}
const equal = (a: Backup, b: Backup) => JSON.stringify(a) === JSON.stringify(b)
export async function runSync() {
  if (!syncEnabled || syncing.value) return
  if (paused.value) {
    paused.value = false
    return
  }
  clearTimeout(timer)
  syncing.value = true
  status.value = 'Đang đồng bộ GitHub…'
  const progress = useProgress()
  try {
    const { parseBackup, emptyBackup, mergeBackup } = await import('@/lib/backup')
    const raw = localStorage.getItem('qa-git-base')
    const base = raw ? parseBackup(JSON.parse(raw)) : emptyBackup()
    const local = parseBackup(progress.snapshot())
    const response = await fetch('/__study_sync', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ local, base }),
      signal: AbortSignal.timeout(95000),
    })
    if (!response.ok) throw Error()
    const remote = parseBackup((await response.json()).value)
    if (paused.value) return
    if (raw !== localStorage.getItem('qa-git-base')) {
      schedule(3000)
      return
    }
    const current = parseBackup(progress.snapshot())
    const merged = mergeBackup(current, remote, local)
    if (!equal(current, merged)) {
      localStorage.setItem('qa-before-merge', JSON.stringify(current))
      progress.restore(merged)
    }
    localStorage.setItem('qa-git-base', JSON.stringify(remote))
    failed.value = false
    status.value = 'Đã đồng bộ GitHub lúc ' + new Date().toLocaleTimeString('vi-VN')
    if (!equal(remote, merged)) {
      status.value = 'Đã lưu trên máy. Chờ đồng bộ thay đổi mới.'
      schedule(30000)
    }
  } catch {
    failed.value = true
    status.value = 'Chưa đồng bộ. Kiểm tra mạng, quyền Git và terminal. Sẽ thử lại sau một phút.'
    schedule(60000)
  } finally {
    syncing.value = false
  }
}
export function startStudySync() {
  if (!syncEnabled) return
  const progress = useProgress()
  watch(
    () => progress.snapshot(),
    (next) => {
      if (paused.value || syncing.value) return
      if (JSON.stringify(next) === localStorage.getItem('qa-git-base')) return
      status.value = 'Đã lưu trên máy. Chờ đồng bộ GitHub.'
      schedule(30000)
    },
  )
  watch(paused, (stop) => {
    if (stop) clearTimeout(timer)
    else schedule(0)
  })
  useEventListener(window, 'online', () => schedule(0))
  useEventListener(document, 'visibilitychange', () => {
    if (!paused.value && (document.visibilityState === 'visible' || !syncing.value)) schedule(0)
  })
  onBeforeUnmount(() => clearTimeout(timer))
  schedule(0)
}
