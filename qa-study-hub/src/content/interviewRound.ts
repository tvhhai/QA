// Each link is a possible follow-up to a detail in the answer.
export const interviewRound = [
  ['5 phút · Bản thân & AI', ['self', 'whyqa', 'career', 'ai']],
  ['6 phút · Từ yêu cầu đến test', ['handoff', 'noUI', 'readreq', 'logincases']],
  ['10 phút · Playwright Java', ['locator', 'savebtn', 'xp', 'xpathAlert', 'modal', 'auto']],
  ['9 phút · Framework & CI', ['pom', 'env', 'ciFail', 'waitFail', 'flk', 'ask']],
] as const
type Question = (typeof interviewRound)[number][1][number]
export const followUps: Record<Question, Question[]> = {
  self: ['whyqa', 'savebtn', 'logincases'],
  whyqa: ['career', 'ai', 'logincases'],
  ai: ['logincases', 'handoff'],
  career: ['savebtn', 'handoff', 'ai'],
  handoff: ['noUI', 'readreq', 'logincases'],
  noUI: ['logincases', 'readreq', 'pom'],
  readreq: ['logincases', 'noUI', 'ai'],
  logincases: ['locator', 'pom', 'env'],
  locator: ['savebtn', 'xp', 'pom'],
  savebtn: ['waitFail', 'xp', 'auto'],
  xp: ['xpathAlert', 'locator'],
  xpathAlert: ['modal', 'waitFail'],
  modal: ['auto', 'waitFail', 'pom'],
  auto: ['waitFail', 'flk', 'pom'],
  pom: ['env', 'locator', 'ciFail'],
  env: ['ciFail', 'pom'],
  ciFail: ['waitFail', 'env', 'flk'],
  waitFail: ['auto', 'flk', 'ciFail'],
  flk: ['ciFail', 'env', 'ask'],
  ask: ['self'],
}
export function nextQuestions(id: string) {
  return Object.prototype.hasOwnProperty.call(followUps, id) ? followUps[id as Question] : []
}
