import { expect, it } from 'vitest'
import { findScripts, topics, localized } from '../../src/features/interview/quickIndex'

it('keeps all scripts reachable, with matching translations', () => {
  const catalog = findScripts('')
  const ids = topics.flatMap((g) => g.sections.flatMap((s) => s.items.map((i) => i.id)))
  expect(new Set(ids)).toEqual(new Set(catalog.map((i) => i.id)))
  expect(topics[0].sections.flatMap((s) => s.items)).toHaveLength(20)
  for (const s of catalog) expect(localized[s.id]?.say.length, s.id).toBe(s.say.length)
})

it.each([
  ['nut luu', 'savebtn'],
  ['btn delete', 'rowbtn'],
  ['aria-label', 'iconbtn'],
  ['jira reopen', 'fixjira'],
  ['agile model', 'agilemodel'],
  ['bien so luong', 'qty'],
  ['api loi 500', 'failedsave'],
])('ranks %s first', (q, id) => {
  expect(findScripts(q)[0]?.id).toBe(id)
})
