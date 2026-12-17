type Run =
  | { kind: 'nodes'; nodes: Node[] }
  | { kind: 'value'; type: 'number' | 'string' | 'boolean'; value: string }
  | { kind: 'error'; message: string }

export function evaluateXPath(d: Document, e: string, from: Node): Run {
  if (!e.trim()) return { kind: 'error', message: 'Nhập một biểu thức XPath.' }
  try {
    const any = d.evaluate(e, from, null, XPathResult.ANY_TYPE, null)
    if (any.resultType === XPathResult.NUMBER_TYPE) return { kind: 'value', type: 'number', value: String(any.numberValue) }
    if (any.resultType === XPathResult.STRING_TYPE) return { kind: 'value', type: 'string', value: any.stringValue }
    if (any.resultType === XPathResult.BOOLEAN_TYPE) return { kind: 'value', type: 'boolean', value: String(any.booleanValue) }
    const snap = d.evaluate(e, from, null, XPathResult.ORDERED_NODE_SNAPSHOT_TYPE, null)
    const nodes: Node[] = []
    for (let i = 0; i < snap.snapshotLength; i++) nodes.push(snap.snapshotItem(i)!)
    return { kind: 'nodes', nodes }
  } catch (err) {
    const msg = err instanceof Error ? err.message.replace(/^.*?:\s*/, '') : String(err)
    return { kind: 'error', message: 'Biểu thức không hợp lệ: ' + msg }
  }
}

