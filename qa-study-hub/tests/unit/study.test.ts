import { it, expect } from 'vitest'
import { createPinia, setActivePinia } from 'pinia'
import { useProgress } from '../../src/stores/progress'
import { mergeBackup, emptyBackup, parseBackup } from '../../src/lib/backup'
import { parseDoc } from '../../src/lib/markdown'
import { splitSteps, prefixOf } from '../../src/lib/xpathLab'
import bank from '../../src/content/interview.json'
import lessons from 'virtual:lessons'
import hits from 'virtual:search'

it('keeps every lesson and validates interview links', () => {
  const urls = new Set<string>()
  for (const [kind, items] of [
    ['chuong', lessons.chapters],
    ['tai-lieu', lessons.pages],
  ] as const) {
    for (const item of items) {
      const path = '/' + kind + '/' + item.id
      urls.add(path)
      for (const s of item.sections) {
        urls.add(path + '#' + s.id)
        expect(hits.some((h) => h.sectionId === s.id)).toBe(true)
      }
    }
  }
  expect(lessons.chapters.length).toBeGreaterThanOrEqual(15)
  expect(lessons.chapters.reduce((n, c) => n + c.exerciseCount, 0)).toBeGreaterThanOrEqual(108)
  for (const q of bank.flatMap((t) => t.questions)) {
    expect(urls.has(q.lesson), q.lesson).toBe(true)
    expect(q.words).toHaveLength(3)
  }
})
it('keeps explicit keys through reorder', () => {
  const s = parseDoc('---\nid: a\n---\n## Second {#a-s2}\n## First {#a-s1}')
  expect(s.sections.map((x) => x.id)).toEqual(['a-s2', 'a-s1'])
  expect(() => parseDoc('## No key')).toThrow()
})
it('merges independent changes and preserves conflicting notes', () => {
  const a = emptyBackup(),
    b = emptyBackup()
  a.data.notes.x = 'Việt'
  b.data.notes.x = 'English'
  a.saved = ['java-types']
  b.data.bookmarks.a = true
  const c = mergeBackup(a, b)
  expect(c.saved).toEqual(a.saved)
  expect(c.data.bookmarks.a).toBe(true)
  expect(c.data.notes.x).toContain('Việt')
  expect(c.data.notes.x).toContain('English')
  expect(mergeBackup(emptyBackup(), c, c)).toEqual(emptyBackup())
})
it('rejects bad imports', () => {
  expect(() => parseBackup({ version: 1 })).toThrow()
  expect(() => parseBackup({ ...emptyBackup(), saved: ['__proto__'] })).toThrow()
})
it('grades and restores learner state', () => {
  setActivePinia(createPinia())
  const store = useProgress()
  store.grade('demo', true)
  expect(store.reviews.demo.due).toBeGreaterThan(Date.now())
  store.grade('demo', false)
  expect(store.reviews.demo.due).toBe(0)
  store.toggleSection('ch01-s1')
  store.toggleExercise('ch01-bai1')
  store.roadmap.test = 2
  store.saved.push('java-types')
  const before = store.snapshot()
  store.reset()
  expect(store.snapshot()).toEqual(emptyBackup())
  store.restore(before)
  expect(store.snapshot()).toEqual(before)
})
it('splits XPath outside strings only', () => {
  const parts = splitSteps("//section[@id='a/b']/button")!
  expect(parts).toHaveLength(2)
  expect(prefixOf(parts, 0)).toBe("//section[@id='a/b']")
})
