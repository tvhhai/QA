import { execFileSync } from 'node:child_process'
import { mkdirSync, mkdtempSync, writeFileSync } from 'node:fs'
import { tmpdir } from 'node:os'
import { join } from 'node:path'
import { it, expect } from 'vitest'
import { progressRepo, studyOrigin } from '../../git-progress'
import { emptyBackup, parseBackup } from '../../src/lib/backup'

it.each(['sha1', 'sha256'])(
  '%s keeps the index untouched, merges two offline machines and skips redundant commits',
  async (format) => {
    const dir = mkdtempSync(join(tmpdir(), 'study-sync-'))
    const remote = join(dir, 'origin.git')
    execFileSync('git', ['init', '-q', '--object-format=' + format, '--bare', remote])
    const machine = (name: string) => {
      const cwd = join(dir, name)
      execFileSync('git', ['init', '-q', '--object-format=' + format, cwd])
      const git = (...args: string[]) => execFileSync('git', args, { cwd }).toString().trim()
      git('config', 'user.name', 'Study test')
      git('config', 'user.email', 'study@example.invalid')
      writeFileSync(join(cwd, 'unrelated.txt'), 'must not be published')
      git('add', 'unrelated.txt')
      const app = join(cwd, 'qa-study-hub')
      mkdirSync(app)
      return { repo: progressRepo(app, remote), git }
    }
    const a = machine('a'),
      b = machine('b')
    const legacy = emptyBackup()
    const first = parseBackup({ ...legacy, resume: undefined })
    first.data.notes['ch01-s1'] = 'Ghi chú cũ'
    first.resume = '/chuong/ch01#ch01-s1'
    const uploaded = await a.repo.sync(first, legacy)
    expect(a.git('ls-tree', '--name-only', uploaded.revision)).toBe('progress.json')
    expect(a.git('diff', '--cached', '--name-only')).toBe('unrelated.txt')
    const other = emptyBackup()
    other.saved.push('java-types')
    const merged = await b.repo.sync(other, legacy)
    expect(merged.value.data.notes).toEqual(first.data.notes)
    expect(merged.value.resume).toEqual(first.resume)
    const refreshed = await a.repo.sync(first, first)
    expect(refreshed.value.saved).toEqual(other.saved)
    expect(refreshed.revision).toBe(merged.revision)
    const changed = structuredClone(refreshed.value)
    changed.saved = []
    changed.data.notes['ch01-s1'] = 'note A'
    await a.repo.sync(changed, refreshed.value)
    const offline = structuredClone(merged.value)
    offline.data.notes['ch01-s1'] = 'note B'
    const resolved = await b.repo.sync(offline, merged.value)
    expect(resolved.value.saved).toEqual([])
    expect(resolved.value.data.notes['ch01-s1']).toMatch(/note B.*note A/s)
  },
  20000,
)

it('accepts GitHub HTTPS, SSH, port 443 and resolved work aliases only for this repo', async () => {
  for (const url of [
    'https://github.com/tvhhai/QA',
    'git@github.com:tvhhai/QA.git',
    'ssh://git@ssh.github.com:443/tvhhai/QA.git',
    'git@work:tvhhai/QA.git',
  ]) {
    expect(await studyOrigin(url, async (host) => (host === 'work' ? 'github.com' : ''))).toBe(true)
  }
  for (const url of [
    'git@github.com:other/QA.git',
    'https://github.com/tvhhai/QA2',
    'git@example.com:tvhhai/QA',
    'https://github.com/tvhhai/QA\nhttps://example.com',
  ]) {
    expect(await studyOrigin(url, async () => 'example.com')).toBe(false)
  }
})
it('rejects a different push destination before any network request', async () => {
  const cwd = mkdtempSync(join(tmpdir(), 'study-origin-'))
  const git = (...args: string[]) => execFileSync('git', args, { cwd })
  git('init', '-q')
  git('remote', 'add', 'origin', 'git@github.com:tvhhai/QA.git')
  git('remote', 'set-url', '--push', 'origin', 'git@github.com:other/QA.git')
  await expect(progressRepo(cwd).sync(emptyBackup(), emptyBackup())).rejects.toThrow(/origin/)
})
