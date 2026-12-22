import { expect, test } from 'vitest'
import { groups } from '../../src/content/dryrun'
import { vi } from '../../src/content/dryrun.vi'

test('mỗi câu trả lời có bản dịch khớp từng câu', () => {
  for (const s of groups.flatMap((g) => g.items)) {
    const t = vi[s.id]
    expect(t, s.id).toBeDefined()
    expect(t.say.length, s.id).toBe(s.say.length)
    expect(!!t.end, s.id).toBe(!!s.end)
  }
})
