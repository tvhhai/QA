import { expect, it } from 'vitest'
import { lessons, type Step } from '../../src/content/lifecycle'

it('keeps every prompt bilingual with three cues and working next steps', () => {
  const seen = new Set<Step>()
  function visit(id: Step) {
    if (seen.has(id)) return
    seen.add(id)
    const prompt = lessons[id]
    expect(prompt.question).toBeTruthy()
    expect(prompt.translated).toBeTruthy()
    expect(prompt.lines).toHaveLength(3)
    for (const line of prompt.lines) expect(line.every(Boolean)).toBe(true)
    for (const [, target] of prompt.next) visit(target)
  }
  visit('overview')
  expect([...seen].sort()).toEqual(Object.keys(lessons).sort())
})

it('routes an unresolved bug back to the fix and a separate regression to reporting', () => {
  expect(lessons.retest.next.map(([, id]) => id)).toEqual(['reopen', 'regression'])
  expect(lessons.reopen.next[0][1]).toBe('fix')
  expect(lessons.regression.next.map(([, id]) => id)).toEqual(['report', 'close'])
})
