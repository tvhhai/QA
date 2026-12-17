import type { CheatItem } from '@/types'
import { parseBlocks, parseFrontMatter, plain } from '@/lib/markdown'
const rawCheats = import.meta.glob<string>('./cheatsheet/*.md', {
  query: '?raw',
  import: 'default',
  eager: true,
})

let cheatCache: CheatItem[] | null = null

export function getCheats(): CheatItem[] {
  if (cheatCache) return cheatCache
  cheatCache = Object.keys(rawCheats)
    .sort()
    .map((k) => {
      const { meta, body } = parseFrontMatter(rawCheats[k])
      const blocks = parseBlocks(body)
      const key = k.split('/').pop()!.replace(/\.md$/, '')
      return {
        key,
        group: meta.group,
        icon: meta.icon,
        title: meta.title,
        blocks,
        text: plain(blocks.map((b) => ('html' in b ? b.html : '')).join(' ')),
      }
    })
  return cheatCache
}
