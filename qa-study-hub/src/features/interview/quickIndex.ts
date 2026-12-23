import { groups, type Script } from '@/content/dryrun'
import { vi } from '@/content/dryrun.vi'
import { shortcuts, layout } from '@/content/dryrun.layout'
import { normalizeSearch } from '@/lib/search'

export { vi as localized }
const scripts = groups.flatMap((g) => g.items)
const byId = new Map(scripts.map((item) => [item.id, item]))
export const topics = [...shortcuts, ...layout].map((group) => ({
  ...group,
  sections: group.sections.map(([title, ids]) => ({
    title,
    items: ids.map((id) => byId.get(id)!),
  })),
}))

const aliases: Record<string, string> = {
  iconbtn: 'btn icon aria-label khong co chu element verify',
  savebtn: 'button btn nut luu tim element verify click getbyrole save success',
  rowbtn: 'button btn xoa delete trung nhieu nut table strict mode filter element',
  failedsave: 'button btn luu loi mock api network fail verify error',
  doublepay: 'double click thanh toan payment test cases button btn',
  qty: 'bva ep boundary value analysis bien phan vung tuong duong',
  switchqa: 'introduce yourself gioi thieu chua co kinh nghiem developer',
  fixjira: 'jira handling defect workflow bug life cycle reopen retest',
  agilemodel: 'agile model scrum ceremony ceremonies sprint',
  sprintend: 'deadline definition of done dod backlog',
  bugsample: 'jira bug report steps reproduce expected actual',
  severity: 'muc do nghiem trong uu tien',
  flk: 'flaky test luc dung luc sai',
  javaList: 'java list loop for collection verify elements',
}
const index = scripts.map((item) => {
  const tr = vi[item.id]
  const tags = topics
    .slice(1)
    .filter((t) => t.sections.some((s) => s.items.includes(item)))
    .map((t) => t.title)
  return {
    item,
    fields: [
      item.tag,
      aliases[item.id] || '',
      [item.q, tr?.q, ...tags].join(' '),
      [
        item.vi,
        ...item.say,
        item.end,
        ...(tr?.say || []),
        tr?.end,
        tr?.words.flat().join(' '),
        item.code,
      ].join(' '),
    ].map(normalizeSearch),
  }
})

export function findScripts(query: string, hot = false): Script[] {
  const terms = normalizeSearch(query).split(/\s+/).filter(Boolean)
  return index
    .flatMap(({ item, fields }) => {
      if (hot && !item.hot) return []
      let score = 0
      for (const term of terms) {
        const field = fields.findIndex((text) => text.includes(term))
        if (field < 0) return []
        score += [10, 8, 5, 1][field]
      }
      return [{ item, score }]
    })
    .sort((a, b) => b.score - a.score)
    .map((hit) => hit.item)
}
