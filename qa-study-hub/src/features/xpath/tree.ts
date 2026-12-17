export interface Row {
  node: Node
  depth: number
  kind: 'el' | 'text' | 'comment'
  attrs: Attr[]
  inline: string
}
export function buildRows(doc: Document, showText: boolean): Row[] {
  const out: Row[] = []
  const walk = (n: Node, depth: number) => {
    for (const c of Array.from(n.childNodes)) {
      if (c.nodeType === Node.ELEMENT_NODE) {
        const el = c as Element
        const direct = Array.from(el.childNodes)
          .filter((x) => x.nodeType === Node.TEXT_NODE)
          .map((x) => x.nodeValue || '')
          .join('')
          .replace(/\s+/g, ' ')
          .trim()
        out.push({ node: el, depth, kind: 'el', attrs: Array.from(el.attributes), inline: direct })
        walk(el, depth + 1)
      } else if (showText && c.nodeType === Node.TEXT_NODE) {
        out.push({ node: c, depth, kind: 'text', attrs: [], inline: c.nodeValue || '' })
      } else if (showText && c.nodeType === Node.COMMENT_NODE) {
        out.push({ node: c, depth, kind: 'comment', attrs: [], inline: (c.nodeValue || '').trim() })
      }
    }
  }
  const root = doc.documentElement
  out.push({ node: root, depth: 0, kind: 'el', attrs: Array.from(root.attributes), inline: '' })
  out.push({ node: doc.body, depth: 1, kind: 'el', attrs: Array.from(doc.body.attributes), inline: '' })
  walk(doc.body, 2)
  return out
}
