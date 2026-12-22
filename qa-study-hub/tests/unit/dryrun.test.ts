import { expect, test } from 'vitest'
import { groups } from '../../src/content/dryrun'
import { vi } from '../../src/content/dryrun.vi'
import { layout } from '../../src/content/dryrun.layout'

test('mỗi câu trả lời có bản dịch khớp từng câu', () => {
  for (const s of groups.flatMap((g) => g.items)) {
    const t = vi[s.id]
    expect(t, s.id).toBeDefined()
    expect(t.say.length, s.id).toBe(s.say.length)
    expect(!!t.end, s.id).toBe(!!s.end)
  }
})

test('mỗi câu nằm đúng một chỗ trong cách xếp', () => {
  const placed = layout.flatMap((g) => g.sections.flatMap(([, ids]) => ids))
  const all = groups.flatMap((g) => g.items.map((s) => s.id))
  expect([...placed].sort()).toEqual([...all].sort())
})
