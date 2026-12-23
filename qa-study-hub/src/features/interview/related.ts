import { nextQuestions } from '@/content/interviewRound'
import { topics, resolveId } from './quickIndex'

// Câu hay được hỏi tiếp ở ngoài vòng "Ôn 30 phút". Phần QA process đi theo thứ tự:
// yêu cầu → kế hoạch → thiết kế test → chạy → báo lỗi → retest/regression → release.
const curated: Record<string, string[]> = {
  sdlc: ['qaPhases', 'stlc', 'ticket'],
  qaPhases: ['stlc', 'ticket', 'verifyValidate'],
  stlc: ['plan', 'ticket', 'sdlc'],
  ticket: ['readreq', 'testcase', 'notime'],
  verifyValidate: ['functional', 'levels'],
  functional: ['types6', 'levels'],
  levels: ['retest', 'sanity'],
  types6: ['retest', 'sanity'],
  retest: ['sanity', 'whenRegression'],
  sanity: ['whenRegression', 'retest'],
  whenRegression: ['notime', 'choose'],
  notime: ['choose', 'stop'],
  choose: ['adminCreate', 'form'],
  adminCreate: ['form', 'bug'],
  form: ['logincases', 'bug'],
  bug: ['reject', 'norepro', 'severity'],
  reject: ['norepro', 'severity'],
  norepro: ['severity', 'reject'],
  severity: ['prio', 'urgentBug'],
  prio: ['urgentBug', 'severity'],
  urgentBug: ['fixjira', 'retest', 'prod'],
  fixjira: ['retest', 'whenRegression'],
  validate: ['apipost', 'api-negative'],
  apipost: ['validate', 'api-negative'],
  color: ['bold', 'placeholder', 'visual'],
  bold: ['color', 'placeholder', 'visible'],
}

/** Cùng mục thì gợi ý hai câu đứng sau; mục chỉ có một câu thì lấy trong cả nhóm. */
function neighbours(id: string) {
  for (const topic of topics.slice(1))
    for (const section of topic.sections) {
      if (!section.items.some((s) => s.id === id)) continue
      const pool = section.items.length > 1 ? section.items : topic.sections.flatMap((s) => s.items)
      const ids = pool.map((s) => s.id)
      const at = ids.indexOf(id)
      return [...ids.slice(at + 1), ...ids.slice(0, at)].slice(0, 2)
    }
  return []
}

export function related(id: string, inRound: boolean): string[] {
  const round = nextQuestions(id)
  if (inRound) return round
  const next = curated[id] ?? (round.length ? round : neighbours(id))
  return [...new Set(next.map(resolveId))].filter((n) => n !== id)
}
