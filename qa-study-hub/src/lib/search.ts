import type { SearchHit } from '@/types'

export function normalizeSearch(text: string) {
  return text.toLowerCase().normalize('NFD').replace(/\p{M}/gu, '').replace(/đ/g, 'd').trim()
}

export function createSearch(items: SearchHit[]) {
  const index = items.map(hit => {
    const source = hit.text.replace(/Sao chép/g, '').replace(/\s+/g, ' ').trim()
    return {
      hit, source,
      title: normalizeSearch(hit.title),
      parent: normalizeSearch(hit.parentTitle),
      text: normalizeSearch(source),
    }
  })
  return (input: string) => {
    const query = normalizeSearch(input)
    if (!query) return []
    const words = query.split(/\s+/)
    return index.flatMap(({ hit, title, parent, text, source }) => {
      const score = title === query ? 7 : title.startsWith(query) ? 6 : title.includes(query) ? 5
        : words.every(word => title.includes(word)) ? 4
        : parent.includes(query) ? 3 : text.includes(query) ? 2
        : words.every(word => title.includes(word) || parent.includes(word) || text.includes(word)) ? 1 : 0
      if (!score) return []
      const pos = text.indexOf(score === 1 ? words.find(word => text.includes(word)) ?? '' : query)
      const start = Math.max(0, pos - 34)
      const excerpt = source.slice(start, start + 115)
      const snippet = score > 2 ? '' : (start ? '…' : '') + excerpt + (text.length > start + 115 ? '…' : '')
      return [{ hit, score, snippet }]
    }).sort((a, b) => b.score - a.score)
  }
}
