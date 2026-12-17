import { spawn, execFile } from 'node:child_process'
import { isDeepStrictEqual, promisify } from 'node:util'
import type { Plugin } from 'vite'
import { emptyBackup, mergeBackup, parseBackup, type Backup } from './src/lib/backup.ts'

const branch = 'refs/heads/study-progress'
const limit = 2_000_000

const exec = promisify(execFile)
class SyncError extends Error {}

// Git can use a separate push URL, or an OpenSSH Host alias for a work account.
export async function studyOrigin(
  url: string,
  resolveHost = async (host: string) => {
    const { stdout } = await exec('ssh', ['-G', host], { timeout: 4000, windowsHide: true })
    return stdout.match(/^hostname\s+(\S+)/im)?.[1] || ''
  },
) {
  if (/^https:\/\/(?:[^/@\s]+@)?github\.com(?::443)?\/tvhhai\/QA(?:\.git)?\/?$/i.test(url)) return true
  const host = url.match(
    /^(?:git@([\w.][\w.-]*):|ssh:\/\/git@([\w.][\w.-]*)(?::\d+)?\/)tvhhai\/QA(?:\.git)?\/?$/i,
  )
  if (!host) return false
  const name = host[1] || host[2]
  const github = /^(?:ssh\.)?github\.com$/i
  return github.test(name) || github.test(await resolveHost(name).catch(() => ''))
}

// Only ever create a single JSON blob. Never stage files or switch the user's branch.
export function progressRepo(cwd: string, remote = 'origin') {
  async function git(args: string[], input = '') {
    return new Promise<string>((resolve, reject) => {
      const child = spawn('git', args, {
        cwd,
        windowsHide: true,
        timeout: 25000,
        env: { ...process.env, GIT_TERMINAL_PROMPT: '0', GCM_INTERACTIVE: 'never' },
      })
      const chunks: Buffer[] = []
      let size = 0
      child.stdout.on('data', (part: Buffer) => {
        size += part.length
        if (size > limit) child.kill()
        else chunks.push(part)
      })
      let reason = ''
      child.stderr.on('data', (chunk) => {
        if (reason.length < 4096) reason += String(chunk)
      })
      child.stdin.on('error', () => {})
      child.on('error', reject)
      child.on('close', (code) =>
        code === 0 && size <= limit
          ? resolve(Buffer.concat(chunks).toString().trim())
          : reject(
              new SyncError(
                'Git ' +
                  args[0] +
                  ' failed. ' +
                  (/publickey/i.test(reason)
                    ? 'Kiểm tra khóa SSH và ssh-agent.'
                    : /authentication|permission|denied|403/i.test(reason)
                      ? 'Kiểm tra tài khoản Git và quyền ghi trên origin.'
                      : /host key verification/i.test(reason)
                        ? 'Kiểm tra máy chủ SSH trong terminal.'
                        : /identity unknown|email address/i.test(reason)
                          ? 'Thiếu user.name hoặc user.email.'
                          : 'Kiểm tra kết nối và quyền Git trên origin.'),
              ),
            ),
      )
      child.stdin.end(input)
    })
  }
  let cached: { revision: string; value: Backup } | undefined
  async function read() {
    const line = await git(['ls-remote', '--heads', remote, branch])
    if (!line) return { revision: '', value: emptyBackup() }
    const revision = line.split(/\s/)[0]
    if (!/^[a-f0-9]{40}(?:[a-f0-9]{24})?$/.test(revision)) throw Error('Invalid revision')
    if (cached?.revision === revision) return cached
    await git(['fetch', '--quiet', '--no-tags', '--no-write-fetch-head', remote, revision])
    const files = await git(['ls-tree', '--full-tree', '--name-only', revision])
    if (files !== 'progress.json') throw Error('Unexpected files in progress branch')
    return (cached = {
      revision,
      value: parseBackup(JSON.parse(await git(['show', revision + ':progress.json']))),
    })
  }
  async function sync(local: Backup, base: Backup) {
    if (remote === 'origin') {
      const urls = await Promise.all([
        git(['remote', 'get-url', '--all', remote]),
        git(['remote', 'get-url', '--push', '--all', remote]),
      ])
      for (const url of new Set(urls)) {
        if (!(await studyOrigin(url)))
          throw new SyncError(
            'Kiểm tra origin. Cần một địa chỉ đọc và một địa chỉ ghi cho tvhhai/QA trên GitHub.',
          )
      }
    }
    for (let attempt = 0; attempt < 2; attempt++) {
      const { revision, value } = await read()
      const merged = mergeBackup(local, value, base)
      if (revision && isDeepStrictEqual(value, merged)) return { revision, value }
      const content = JSON.stringify(merged, null, 2) + '\n'
      if (Buffer.byteLength(content) > limit) throw Error('Backup too large')
      const blob = await git(['hash-object', '-w', '--stdin'], content)
      const tree = await git(['mktree'], '100644 blob ' + blob + '\tprogress.json\n')
      const commit = await git([
        'commit-tree',
        tree,
        ...(revision ? ['-p', revision] : []),
        '-m',
        'study: save QA learning progress',
      ])
      try {
        await git(['push', '--quiet', '--no-follow-tags', remote, commit + ':' + branch])
        return (cached = { revision: commit, value: merged })
      } catch (error) {
        if (attempt) throw error
      }
    }
    throw Error('Conflict')
  }
  return { sync }
}

export function gitProgress(enabled: boolean): Plugin {
  let busy = false
  return {
    name: 'local-study-progress',
    configureServer(server) {
      if (!enabled) return
      const repo = progressRepo(server.config.root)
      server.middlewares.use('/__study_sync', async (req, res) => {
        const send = (code: number, data: unknown = {}) => {
          res.writeHead(code, { 'Content-Type': 'application/json', 'Cache-Control': 'no-store' })
          res.end(JSON.stringify(data))
        }
        if (
          !['127.0.0.1', '::1', '::ffff:127.0.0.1'].includes(req.socket.remoteAddress || '') ||
          !/^(localhost|127\.0\.0\.1):5173$/.test(req.headers.host || '') ||
          req.headers.origin !== 'http://' + req.headers.host ||
          req.method !== 'POST' ||
          req.headers['content-type'] !== 'application/json'
        )
          return send(403)
        if (busy) return send(409)
        busy = true
        try {
          const parts: Buffer[] = []
          let size = 0
          for await (const chunk of req) {
            size += chunk.length
            if (size > limit * 2) return send(413)
            parts.push(chunk)
          }
          const input = JSON.parse(Buffer.concat(parts).toString())
          send(200, await repo.sync(parseBackup(input.local), parseBackup(input.base)))
        } catch (error) {
          const message =
            error instanceof SyncError ? error.message : 'Kiểm tra dữ liệu tiến độ và Git trên máy.'
          server.config.logger.warn('Study sync failed: ' + message)
          send(503, { message })
        } finally {
          busy = false
        }
      })
    },
  }
}
