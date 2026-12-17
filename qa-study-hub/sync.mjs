import { createServer } from 'node:http'
import { DatabaseSync } from 'node:sqlite'
import { randomBytes, randomUUID } from 'node:crypto'
import { homedir } from 'node:os'
import { join } from 'node:path'
import { mkdirSync } from 'node:fs'

const dir = process.env.QA_DATA_DIR || join(homedir(), '.qa-study-hub')
mkdirSync(dir, { recursive: true, mode: 0o700 })
const db = new DatabaseSync(join(dir, 'progress.sqlite'))
db.exec(
  'CREATE TABLE IF NOT EXISTS snapshots (revision INTEGER PRIMARY KEY, created TEXT DEFAULT CURRENT_TIMESTAMP, body TEXT); CREATE TABLE IF NOT EXISTS identity (id TEXT PRIMARY KEY)',
)
if (!db.prepare('SELECT id FROM identity').get())
  db.prepare('INSERT INTO identity VALUES (?)').run(randomUUID())
const { id } = db.prepare('SELECT id FROM identity').get()
const token = process.env.QA_SYNC_TOKEN || randomBytes(24).toString('base64url')
if (token.length < 24) throw Error('QA_SYNC_TOKEN must be at least 24 characters')
const current = db.prepare('SELECT revision,body FROM snapshots ORDER BY revision DESC LIMIT 1')
const save = db.prepare('INSERT INTO snapshots(revision,body) VALUES(?,?)')
const port = Number(process.env.QA_PORT || 8787)
createServer(async (req, res) => {
  const send = (status, body = {}) => {
    res.writeHead(status)
    res.end(JSON.stringify(body))
  }
  res.setHeader('Content-Type', 'application/json')
  res.setHeader('Cache-Control', 'no-store')
  const origin = req.headers.origin
  if (origin && !/^http:\/\/(localhost|127\.0\.0\.1):(5173|4173)$/.test(origin)) return send(403)
  if (origin) res.setHeader('Access-Control-Allow-Origin', origin)
  res.setHeader('Access-Control-Allow-Headers', 'Authorization,Content-Type')
  res.setHeader('Access-Control-Allow-Methods', 'GET,PUT,OPTIONS')
  if (req.method === 'OPTIONS') return send(204)
  if (req.url !== '/progress') return send(404)
  if (req.headers.authorization !== 'Bearer ' + token) return send(401)
  try {
    if (req.method === 'GET') {
      const row = current.get()
      return send(200, { id, revision: row?.revision ?? 0, value: row ? JSON.parse(row.body) : null })
    }
    if (req.method !== 'PUT') return send(405)
    const parts = []
    let size = 0
    for await (const part of req) {
      size += part.length
      if (size > 2_000_000) return send(413)
      parts.push(part)
    }
    const input = JSON.parse(Buffer.concat(parts).toString())
    if (input.id !== id || input.revision !== (current.get()?.revision ?? 0)) return send(409)
    if (input.value?.version !== 1 || !input.value.data) return send(400)
    save.run(input.revision + 1, JSON.stringify(input.value))
    send(200, { revision: input.revision + 1 })
  } catch {
    send(400)
  }
}).listen(port, '127.0.0.1', () => {
  console.log('SQLite sync on 127.0.0.1:' + port)
  if (!process.env.QA_SYNC_TOKEN) console.log('Session key: ' + token)
})
