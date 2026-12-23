import { nextQuestions } from '../../src/content/interviewRound'
import bank from '../../src/content/interview.json'
import { practiceAll, catalog, cycleIds } from '../../src/features/interview/catalog'
import { spoken } from '../../src/features/interview/answers'
import { expect, it } from 'vitest'
import { related } from '../../src/features/interview/related'
import { findScripts, topics, localized } from '../../src/features/interview/quickIndex'

it('keeps all scripts reachable, with matching translations', () => {
  const catalog = findScripts('')
  const ids = topics.flatMap((g) => g.sections.flatMap((s) => s.items.map((i) => i.id)))
  expect(new Set(ids)).toEqual(new Set(catalog.map((i) => i.id)))
  expect(topics[0].sections.flatMap((s) => s.items)).toHaveLength(19)
  for (const s of catalog) expect(localized[s.id]?.say.length, s.id).toBe(s.say.length)
})

it.each([
  ['phan quyen tao user', 'adminCreate'],
  ['verification validation', 'verifyValidate'],
  ['xu ly p1', 'urgentBug'],
  ['qa sdlc tung giai doan', 'qaPhases'],
  ['codex', 'ai'],
  ['claude', 'ai'],
  ['quay lai dev', 'career'],
  ['jenkin fail', 'ciFail'],
  ['chua co man hinh', 'noUI'],
  ['xpath alert', 'xpathAlert'],
  ['nut luu', 'savebtn'],
  ['btn delete', 'rowbtn'],
  ['aria-label', 'iconbtn'],
  ['jira reopen', 'fixjira'],
  ['agile model', 'agile'],
  ['bien so luong', 'qty'],
  ['api loi 500', 'failedsave'],
])('ranks %s first', (q, id) => {
  expect(findScripts(q)[0]?.id).toBe(id)
})

it('preserves the original practice IDs and groups related answers under one primary topic', () => {
  const ids = practiceAll.map((q) => q.id)
  expect(new Set(ids).size).toBe(ids.length)
  expect(topics).toHaveLength(8)
  for (const t of bank)
    for (const q of t.questions) {
      const practice = practiceAll.find((p) => p.id === t.id + '-' + q.key)
      expect(practice?.en).toBe(q.en)
      expect(practice?.answer).toBe(q.answer)
    }
  for (const s of catalog) {
    expect(s.tag).toBeTruthy()
    expect(spoken(s).keywords, s.id).toHaveLength(3)
    expect(
      spoken(s).brief.every(([en, vi]) => en && vi),
      s.id,
    ).toBe(true)
  }
  for (const [step, id] of Object.entries(cycleIds)) expect(catalog.find((s) => s.id === id)?.step).toBe(step)
})

it('suggests existing next questions for every card', () => {
  const ids = new Set(findScripts('').map((s) => s.id))
  for (const id of ids) {
    const next = related(id, false)
    expect(next.length, id).toBeGreaterThan(0)
    for (const n of next) expect(ids.has(n) && n !== id, `${id} -> ${n}`).toBe(true)
  }
})

it('can reach every question from the introduction by following answers', () => {
  const round = topics[0].sections.flatMap((g) => g.items.map((q) => q.id))
  expect(round[0]).toBe('self')
  const seen = new Set(['self'])
  for (const id of seen) {
    expect(nextQuestions(id).length, id).toBeGreaterThan(0)
    for (const next of nextQuestions(id)) seen.add(next)
  }
  expect(seen).toEqual(new Set(round))
})
