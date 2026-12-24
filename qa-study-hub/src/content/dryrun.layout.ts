import { interviewRound } from './interviewRound'
type Topic = { id: string; title: string; sections: [string, string[]][] }
export const shortcuts: Topic[] = [
  {
    id: 'focus',
    title: 'Ôn 30 phút',
    sections: interviewRound.map(([name, ids]) => [name, [...ids]]),
  },
]

// A script has one home. Only the timed review reuses questions across topics.
export const layout: Topic[] = [
  {
    id: 'frontend',
    title: 'Bản thân',
    sections: [
      [
        'Giới thiệu & chuyển nghề',
        ['self', 'fehelp', 'career', 'strength', 'challenge', 'why', 'ask'],
      ],
      ['Dùng AI', ['ai']],
      ['Kinh nghiệm front-end', ['vue', 'vif', 'spa', 'devtools', 'storage']],
    ],
  },
  {
    id: 'qa',
    title: 'Test Skills',
    sections: [
      ['Thiết kế test', ['testcase', 'casesample', 'scenario', 'design', 'form', 'adminCreate', 'qty']],
      ['Tình huống thực tế', ['logincases', 'listcases', 'cartcases', 'uploadcases', 'doublepay', 'notime', 'anyfeature', 'choose', 'stop']],
      [
        'Phạm vi kiểm thử',
        [
          'retest',
          'regression',
          'sanity',
          'whenRegression',
          'functional',
          'verifyValidate',
          'types6',
          'levels',
          'qaqc',
        ],
      ],
      [
        'Quy trình & kế hoạch',
        ['flow', 'sdlc', 'qaPhases', 'stlc', 'plan', 'handoff', 'noUI', 'readreq', 'noreq', 'figma'],
      ],
    ],
  },
  {
    id: 'jira',
    title: 'Jira & Agile',
    sections: [
      [
        'Từ ticket đến đóng lỗi',
        ['ticket', 'jira', 'bug', 'bugsample', 'lifecycle', 'fixjira', 'severity', 'prio'],
      ],
      ['Xử lý tình huống', ['reject', 'norepro', 'regbug', 'urgentBug', 'prod']],
      ['Agile & Scrum', ['agilemodel', 'agile', 'sprintend']],
    ],
  },
  {
    id: 'playwright',
    title: 'Playwright',
    sections: [
      [
        'Tìm và xác minh',
        [
          'savebtn',
          'rowbtn',
          'iconbtn',
          'signup',
          'locator',
          'testid',
          'many',
          'xp',
          'trello',
          'handle',
          'shadow',
        ],
      ],
      ['Thao tác', ['click', 'input', 'checkbox', 'dropdown', 'keyboard', 'frame', 'datepicker']],
      ['Kiểm tra trạng thái', ['visible', 'state', 'disabled', 'gettext', 'placeholder', 'color', 'bold', 'toast', 'sorttable', 'brokenimg', 'visual']],
      [
        'Chờ & cửa sổ',
        [
          'auto',
          'wait',
          'flk',
          'waitFail',
          'timeout',
          'xpathAlert',
          'modal',
          'alert',
          'popup',
          'auth',
          'download',
        ],
      ],
      ['Trình duyệt', ['context', 'adv', 'selenium', 'methods', 'headless', 'shot']],
    ],
  },
  {
    id: 'java',
    title: 'Java',
    sections: [
      ['OOP & cấu trúc', ['oop', 'iface', 'exception']],
      ['Collections', ['javaList', 'collection']],
    ],
  },
  {
    id: 'framework',
    title: 'Framework',
    sections: [
      ['Tổ chức dự án', ['pom', 'data', 'env', 'parallel', 'git', 'jenkins', 'ciFail']],
      ['TestNG', ['testng', 'order', 'tgattr', 'provider', 'tgassert', 'verify', 'suite', 'common']],
      ['Allure', ['allurewhat', 'allure', 'allureanno', 'allureattach', 'allurerun']],
    ],
  },
  {
    id: 'api',
    title: 'API & SQL',
    sections: [
      ['HTTP & xác thực', ['http', 'putpatch', 'auth401', 'apitoken']],
      ['Test API', ['apipost', 'validate', 'getapi', 'failedsave', 'mockapi']],
      ['SQL', ['sql']],
    ],
  },
]
