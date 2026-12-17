import { readFileSync, readdirSync } from 'node:fs'
import type { Plugin } from 'vite'
import { parseDoc, plain, parseBlocks, parseFrontMatter } from './src/lib/markdown.ts'
import type { SearchHit } from './src/types'

export function catalog(): Plugin {
  const modules = ['virtual:lessons', 'virtual:search']
  return {
    name: 'study-catalog',
    resolveId(id) {
      if (modules.includes(id)) return '\0' + id
    },
    handleHotUpdate(ctx) {
      if (ctx.file.endsWith('.md')) {
        for (const name of modules) {
          const mod = ctx.server.moduleGraph.getModuleById('\0' + name)
          if (mod) ctx.server.moduleGraph.invalidateModule(mod)
        }
        ctx.server.ws.send({ type: 'full-reload' })
      }
    },
    load(id) {
      if (!modules.some((name) => id === '\0' + name)) return
      const hits: SearchHit[] = []
      const ids = new Set<string>()
      function register(key: string) {
        if (!key || ids.has(key)) throw Error('Missing or duplicate content id ' + key)
        ids.add(key)
      }
      function lessons(folder: string) {
        return readdirSync('src/content/' + folder)
          .sort()
          .filter((f) => f.endsWith('.md'))
          .map((file, i) => {
            const path = './' + folder + '/' + file
            const raw = readFileSync('src/content/' + folder + '/' + file, 'utf8')
            const chapter = folder === 'chapters'
            const { meta, sections } = parseDoc(raw)
            register(meta.id)
            const parentTitle = chapter ? 'Chương ' + meta.order + ' · ' + meta.title : meta.title
            return {
              ...meta,
              path,
              order: chapter ? Number(meta.order) : i,
              group: meta.group || 'ref',
              navTitle: meta.nav || meta.title.replace(/^M\d\s*·\s*/, ''),
              minutes: Math.max(
                1,
                Math.round(sections.reduce((n, s) => n + s.text.split(/\s+/).length, 0) / 200),
              ),
              exerciseCount: sections.reduce((n, s) => n + s.exercises.length, 0),
              sections: sections.map(({ id, title, text, exercises }) => {
                register(id)
                hits.push({
                  kind: chapter ? 'chapter' : 'page',
                  parentId: meta.id,
                  parentTitle,
                  sectionId: id,
                  title,
                  text,
                })
                return {
                  id,
                  title,
                  exercises: exercises.map(({ id, title }) => {
                    register(id)
                    return { id, title }
                  }),
                }
              }),
            }
          })
      }
      const chapters = lessons('chapters').sort((a, b) => a.order - b.order)
      const pages = lessons('pages')
      if (id.endsWith('lessons')) return 'export default ' + JSON.stringify({ chapters, pages })
      for (const file of readdirSync('src/content/cheatsheet').filter((f) => f.endsWith('.md'))) {
        const { meta, body } = parseFrontMatter(readFileSync('src/content/cheatsheet/' + file, 'utf8'))
        hits.push({
          kind: 'cheat',
          parentId: meta.group,
          parentTitle: 'Cheatsheet',
          sectionId: 'cheat-' + file.slice(0, -3),
          title: meta.title,
          text: plain(
            parseBlocks(body)
              .map((b) => ('html' in b ? b.html : ''))
              .join(' '),
          ),
        })
      }
      return 'export default ' + JSON.stringify(hits)
    },
  }
}
