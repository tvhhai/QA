import { groups, type Script } from '@/content/dryrun'
import { vi, type Translation } from '@/content/dryrun.vi'
import { shortcuts, layout } from '@/content/dryrun.layout'
import { lessons, type Step } from '@/content/lifecycle'
import bank from '@/content/interview.json'

// Keep existing saved IDs and deep links even when the same question has multiple phrasings.
const matches: Record<string, string> = {
  'qa-case': 'testcase',
  'qa-boundary': 'qty',
  'qa-retest': 'retest',
  'qa-automate': 'choose',
  'java-list': 'collection',
  'java-oop': 'oop',
  'java-interface': 'iface',
  'xpath-meaning': 'xp',
  'xpath-scope': 'rowbtn',
  'playwright-choice': 'savebtn',
  'playwright-waiting': 'auto',
  'playwright-context': 'context',
  'playwright-popup': 'popup',
  'playwright-flaky': 'flk',
  'playwright-dialog': 'alert',
  'api-check': 'validate',
  'api-methods': 'http',
  'framework-pom': 'pom',
  'framework-testng': 'order',
  'jira-bug': 'bug',
  'jira-priority': 'severity',
  'jira-workflow': 'jira',
  'jira-reopen': 'fixjira',
  'jira-reproduce': 'norepro',
  'agile-scrum': 'agilemodel',
  'agile-sprint': 'agile',
  'frontend-intro': 'whyqa',
}
export const cycleIds: Record<Step, string> = {
  overview: 'flow',
  sdlc: 'sdlc',
  need: 'readreq',
  design: 'fehelp',
  build: 'prepare',
  test: 'loginpw',
  release: 'release',
  stlc: 'stlc',
  ticket: 'ticket',
  plan: 'notime',
  cases: 'logincases',
  execute: 'execute',
  finish: 'summary',
  bug: 'lifecycle',
  report: 'bug',
  repro: 'norepro',
  triage: 'severity',
  fix: 'buildcheck',
  checks: 'retest',
  retest: 'retestlogin',
  reopen: 'fixjira',
  regression: 'regscope',
  close: 'close',
  agile: 'agile',
}
const additions: Record<string, [string, string[]][]> = {
  frontend: [['Từ góc nhìn dev', ['frontend-debug', 'frontend-render', 'frontend-mock', 'frontend-clarify']]],
  qa: [
    ['Thực hiện & báo cáo', ['qa-goal', 'prepare', 'execute', 'summary', 'qa-smoke', 'release', 'regscope']],
  ],
  jira: [
    ['Theo dõi lỗi', ['jira-duplicate', 'buildcheck', 'retestlogin', 'close']],
    ['Làm việc trong sprint', ['agile-meaning', 'agile-done', 'agile-daily', 'agile-retro']],
  ],
  playwright: [
    [
      'Locator & bảng',
      [
        'loginpw',
        'playwright-locator',
        'playwright-assert',
        'playwright-table',
        'playwright-read-vs-assert',
        'playwright-pagination',
      ],
    ],
    ['XPath', ['xpath-axis', 'xpath-text', 'xpath-index', 'xpath-stable', 'xpath-sibling', 'xpath-param']],
  ],
  java: [
    [
      'Java cho người dùng JS',
      ['java-types', 'frontend-async', 'java-equals', 'java-null-safe', 'java-static', 'java-overload'],
    ],
    ['Dữ liệu & ngoại lệ', ['java-map', 'java-hashmap-order', 'java-exception', 'java-checked']],
  ],
  framework: [
    [
      'Thiết kế framework',
      ['framework-layers', 'framework-basetest', 'framework-threadlocal', 'framework-hardwait'],
    ],
  ],
  api: [
    [
      'Trạng thái & dữ liệu',
      [
        'api-auth',
        'api-negative',
        'api-idem',
        'api-contract',
        'api-chain',
        'api-400-404',
        'api-playwright-api',
      ],
    ],
  ],
}
const tags: Record<string, string> = {
  'frontend-debug': 'Click không phản hồi',
  'frontend-render': 'React render lại',
  'frontend-mock': 'Mock API',
  'frontend-clarify': 'Xin hỏi lại',
  'qa-goal': 'Vai trò QA',
  prepare: 'Dev đang code',
  execute: 'Pass hay Fail?',
  summary: 'Test summary',
  'qa-smoke': 'Khi nào smoke?',
  release: 'Kiểm tra release',
  regscope: 'Chọn ca hồi quy',
  'jira-duplicate': 'Bug trùng',
  buildcheck: 'Xác nhận build',
  retestlogin: 'Retest Login',
  close: 'Khi nào đóng bug?',
  'agile-meaning': 'Agile là gì?',
  'agile-done': 'AC và DoD',
  'agile-daily': 'Daily Scrum',
  'agile-retro': 'Review và Retro',
  loginpw: 'Verify Login',
  'playwright-locator': 'Locator là gì?',
  'playwright-assert': 'Thông báo trễ',
  'playwright-table': 'Kiểm tra hàng',
  'playwright-read-vs-assert': 'hasText vs innerText',
  'playwright-pagination': 'Phân trang',
  'xpath-axis': 'XPath theo nhãn',
  'xpath-text': 'text() thiếu chữ',
  'xpath-index': 'Index toàn trang',
  'xpath-stable': 'XPath dễ hỏng',
  'xpath-sibling': 'Tìm giá cùng hàng',
  'xpath-param': 'XPath tham số',
  'java-types': 'Java vs JS',
  'frontend-async': 'Playwright Java vs TS',
  'java-equals': 'So sánh chuỗi',
  'java-null-safe': 'Null an toàn',
  'java-static': 'static',
  'java-overload': 'Overload vs override',
  'java-map': 'Đếm bằng Map',
  'java-hashmap-order': 'Thứ tự Map',
  'java-exception': 'Xử lý ngoại lệ',
  'java-checked': 'Checked exception',
  'framework-layers': 'Phân tầng',
  'framework-basetest': 'BaseTest',
  'framework-threadlocal': 'ThreadLocal',
  'framework-hardwait': 'Thread.sleep',
  'api-auth': '401 vs 403',
  'api-negative': 'Negative API',
  'api-idem': 'Idempotent',
  'api-contract': '200 vẫn lỗi',
  'api-chain': 'Tạo rồi đọc lại',
  'api-400-404': '400 vs 404',
  'api-playwright-api': 'Playwright API',
}
export interface Entry extends Script {
  progressId: string
  variants: {
    en: string
    vi: string
    answer: string
    translation: string
    key?: string
    words?: string[][]
  }[]
  step?: Step
  lesson?: string
  scenario: boolean
}
const situations = new Set(
  'ciFail noUI waitFail handoff xpathAlert modal career urgentBug adminCreate challenge doublepay qty logincases form notime casesample anyfeature bugsample reject norepro prod regbug fixjira noreq figma sprintend ticket rowbtn iconbtn failedsave savebtn signup trello flk javaList frontend-debug frontend-mock api-chain api-negative api-contract playwright-table playwright-pagination jira-duplicate'.split(
    ' ',
  ),
)
export const localized: Record<string, Translation> = { ...vi }
const byId = new Map<string, Entry>()
function add(item: Script) {
  const entry: Entry = {
    ...item,
    progressId: 'quick-' + item.id,
    variants: [],
    scenario: situations.has(item.id),
  }
  byId.set(item.id, entry)
  return entry
}
groups.flatMap((g) => g.items).forEach(add)
export const legacyTopics: Record<string, string> = {}
for (const group of bank) {
  for (const q of group.questions) {
    const key = group.id + '-' + q.key
    const id = matches[key] ?? key
    legacyTopics[group.id] ??= id
    if (byId.has(id)) byId.get(id)!.variants.push(q)
    else {
      add({ id, tag: tags[id], q: q.en, vi: '', say: [q.answer] })
      localized[id] = { q: q.vi, say: [q.translation], words: q.words.map(([en, meaning]) => [en, meaning]) }
    }
    const entry = byId.get(id)!
    entry.progressId = key
    entry.lesson = q.lesson
  }
}
for (const step of Object.keys(cycleIds) as Step[]) {
  const id = cycleIds[step],
    l = lessons[step]
  const variant = {
    en: l.question,
    vi: l.translated,
    answer: l.lines.map((r) => r[1]).join(' '),
    translation: l.lines.map((r) => r[2]).join(' '),
  }
  const existing = byId.get(id)
  if (existing) existing.variants.push(variant)
  else {
    add({ id, tag: tags[id], q: l.question, vi: l.example, say: l.lines.map((r) => r[1]) })
    localized[id] = { q: l.translated, say: l.lines.map((r) => r[2]), words: l.lines.map((r) => [r[0], '']) }
  }
  const entry = byId.get(id)!
  entry.step = step
  if (!['sdlc', 'stlc', 'bug', 'checks', 'triage'].includes(step)) entry.scenario = true
}
// Distinguish related questions when scanning the same topic.
for (const [id, tag] of Object.entries({
  self: 'Giới thiệu',
  whyqa: 'Từ dev sang QA',
  ai: 'Codex & Claude',
  pom: 'Page Object Model',
  env: 'Setup môi trường',
  xp: 'Viết XPath',
  readreq: 'Hỏi rõ yêu cầu',
  ask: 'Hỏi lại team',
  agile: 'QA trong sprint',
  regression: 'Regression & smoke',
  bug: 'Nội dung bug',
  bugsample: 'Mẫu bug Login',
  fixjira: 'Fix vẫn lỗi',
  ticket: 'Nhận ticket',
  retest: 'Retest vs hồi quy',
  anyfeature: 'Test tính năng mới',
  auto: 'Auto-wait',
  flk: 'Flaky test',
  qty: 'Biên số lượng',
}))
  byId.get(id)!.tag = tag
for (const [id, word] of Object.entries({
  ask: ['team', 'nhóm'],
  frame: ['frame', 'khung'],
  keyboard: ['key', 'phím'],
})) {
  localized[id] = { ...localized[id], words: [...localized[id].words, [word[0], word[1]]] }
}
export const topics = [...shortcuts, ...layout].map((g) => ({
  ...g,
  sections: [...g.sections, ...(additions[g.id] ?? [])].map(([title, ids]) => ({
    title,
    items: ids.map((id) => byId.get(id)!),
  })),
}))
export const catalog = topics.slice(1).flatMap((t) => t.sections.flatMap((g) => g.items))
export const entryById = (id: string) => byId.get(id)!
export function practiceCard(s: Entry) {
  const tr = localized[s.id]
  const variant = s.variants.find((v) => v.key)
  return {
    id: s.progressId,
    en: variant?.en ?? s.q,
    vi: variant?.vi ?? tr.q,
    answer: variant?.answer ?? [...s.say, s.end].filter(Boolean).join(' '),
    translation: variant?.translation ?? [...tr.say, tr.end].filter(Boolean).join(' '),
    words: (variant?.words ?? tr.words).slice(0, 3),
    lesson: s.lesson,
    script: s,
  }
}
export const practiceTopics = topics.slice(1).map((t) => ({
  id: t.id,
  title: t.title,
  questions: t.sections.flatMap((g) =>
    g.items.map((item) => ({ ...practiceCard(item), topic: t.title, groupId: t.id })),
  ),
}))
export const practiceAll = practiceTopics.flatMap((t) => t.questions)
export const practicePath = (id: string) => {
  const q = practiceAll.find((q) => q.id === id)
  return q ? '/phong-van/' + q.groupId + '/' + id : '/phong-van/qa'
}
