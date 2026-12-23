import { normalizeSearch } from '@/lib/search'
import { topics as allTopics, localized, type Entry } from './catalog'
export { localized }

// Thẻ trùng ý: ẩn khỏi Tra nhanh, link cũ và gợi ý "hỏi tiếp" dẫn về thẻ được giữ.
// Dữ liệu vẫn còn trong catalog cho Luyện nói và Life Cycle.
const merged: Record<string, string> = {
  regression: 'retest',
  regscope: 'whenRegression',
  'qa-smoke': 'sanity',
  buildcheck: 'fixjira',
  retestlogin: 'fixjira',
  close: 'fixjira',
  agilemodel: 'agile',
  'agile-meaning': 'agile',
  'frontend-mock': 'mockapi',
  'frontend-render': 'spa',
  'frontend-debug': 'devtools',
  'playwright-read-vs-assert': 'gettext',
  'api-chain': 'apipost',
  trello: 'xpath-param',
}
export const resolveId = (id: string) => merged[id] ?? id

export const topics = allTopics.map((t) => ({
  ...t,
  sections: t.sections
    .map((s) => ({ ...s, items: s.items.filter((i) => !(i.id in merged)) }))
    .filter((s) => s.items.length),
}))
const catalog = topics.slice(1).flatMap((t) => t.sections.flatMap((s) => s.items))
const aliases: Record<string, string> = {
  qaPhases: 'role qa sdlc tung giai doan',
  urgentBug: 'xu ly p1 p2 s1 s2 critical incident',
  adminCreate: 'phan quyen tao user admin business normal user',
  whenRegression: 'khi nao regression sanity',
  retest: 'retest vs regression hoi quy khac nhau',
  ticket: 'nhan ticket jira acceptance criteria',
  bug: 'jira create bug report tao ticket bao loi',
  auto: 'playwright auto wait cho tu dong',
  ai: 'ai codex claude',
  agile: 'agile model scrum ceremony ceremonies sprint',
  career: 'quay lai dev return to development career plan fewer bugs',
  handoff: 'requirement team khac nhan yeu cau ben khac',
  noUI: 'viet test khong co man hinh chua co man hinh chua co ui giao dien api',
  ciFail: 'jenkin jenkins local pass failed fail ci cd may em pipeline',
  waitFail: 'handle timeout time out playwright click bi loi',
  xpathAlert: 'xpath alert browser dialog handle delete confirm',
  modal: 'html modal popup dialog',
  iconbtn: 'btn icon aria-label khong co chu element verify',
  savebtn: 'button btn nut luu tim element verify click getbyrole save success',
  rowbtn: 'button btn xoa delete trung nhieu nut table strict mode filter element',
  failedsave: 'button btn luu loi mock api network fail verify error',
  doublepay: 'double click thanh toan payment test cases button btn',
  qty: 'bva ep boundary value analysis bien phan vung tuong duong',
  self: 'introduce yourself gioi thieu ban than kinh nghiem front-end vue developer why qa vi sao chuyen sang qa',
  fixjira: 'jira handling defect workflow bug life cycle reopen retest close dong bug build',
  sprintend: 'deadline definition of done dod backlog',
  bugsample: 'jira bug report steps reproduce expected actual',
  severity: 'muc do nghiem trong uu tien',
  flk: 'flaky test luc dung luc sai',
  javaList: 'java list loop for collection verify elements',
}
const index = catalog.map((item) => {
  const tr = localized[item.id]
  const tags = topics
    .slice(1)
    .filter((t) => t.sections.some((s) => s.items.includes(item)))
    .map((t) => t.title)
  return {
    item,
    fields: [
      item.tag,
      aliases[item.id] || '',
      [item.q, tr?.q, ...tags, ...item.variants.flatMap((v) => [v.en, v.vi])].join(' '),
      [
        item.vi,
        ...item.say,
        item.end,
        ...(tr?.say || []),
        tr?.end,
        tr?.words.flat().join(' '),
        item.code,
        ...item.variants.flatMap((v) => [v.answer, v.translation]),
      ].join(' '),
    ].map(normalizeSearch),
  }
})

export function findScripts(query: string, hot = false): Entry[] {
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
