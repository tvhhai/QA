import { computed, ref, watch, onBeforeUnmount } from 'vue'
import { useEventListener, useStorage } from '@vueuse/core'
import { useProgress } from './progress'
import type { Backup } from '@/lib/backup'

export const syncEnabled = __QA_GIT_SYNC__
export const paused = useStorage('qa-git-paused', false)
export const syncing = ref(false)
const status = ref('Chờ đồng bộ')
const pending = ref(true)
const failed = ref(false)
const lastSuccess = useStorage('qa-git-last-success', '')
export const syncStatus = computed(() => {
  if (!syncEnabled) return 'Chỉ lưu trên máy. Chạy pnpm dev và bỏ QA_GIT_SYNC=0 nếu đã tắt đồng bộ.'
  const message = paused.value ? 'Đã tạm dừng đồng bộ GitHub' : status.value
  return lastSuccess.value ? message + ' · Lần cuối ' + lastSuccess.value : message
})
export const syncIcon = computed(() =>
  !syncEnabled || paused.value
    ? 'pi-pause'
    : syncing.value
      ? 'pi-spin pi-sync'
      : failed.value
        ? 'pi-exclamation-circle'
        : pending.value
          ? 'pi-clock'
          : 'pi-check',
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
  let detail = ''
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
    if (!response.ok) {
      detail =
        (await response.json()).message || (response.status === 409 ? 'Một tab khác đang đồng bộ.' : '')
      throw Error()
    }
    const remote = parseBackup((await response.json()).value)
    if (paused.value) return
    if (raw !== localStorage.getItem('qa-git-base')) {
      schedule(3000)
      return
    }
    const current = parseBackup(progress.snapshot())
    const merged = equal(current, local) ? remote : mergeBackup(current, remote, local)
    if (!equal(current, merged)) {
      localStorage.setItem('qa-before-merge', JSON.stringify(current))
      progress.restore(merged)
    }
    localStorage.setItem('qa-git-base', JSON.stringify(remote))
    failed.value = false
    lastSuccess.value = new Date().toLocaleString('vi-VN')
    status.value = 'Đã đồng bộ GitHub'
    if (document.visibilityState === 'visible') schedule(60000)
    pending.value = !equal(remote, merged)
    if (pending.value) {
      status.value = 'Đã lưu trên máy. Chờ đồng bộ thay đổi mới.'
      schedule(5000)
    }
  } catch {
    failed.value = true
    status.value = 'Chưa đồng bộ. ' + (detail || 'Kiểm tra mạng và terminal.') + ' Sẽ thử lại sau một phút.'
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
      pending.value = true
      status.value = 'Đã lưu trên máy. Chờ đồng bộ GitHub.'
      schedule(5000)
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
