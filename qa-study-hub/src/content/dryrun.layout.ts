// Cách xếp nút trên trang Tra nhanh: nhóm lớn (tab) → mục nhỏ → id câu hỏi trong dryrun.ts.
type Topic = { id: string; title: string; sections: [string, string[]][] }
// Lối tắt tham chiếu câu trong danh mục, không nhân bản nội dung.
export const shortcuts: Topic[] = [
  {
    id: 'focus',
    title: 'Ôn 30 phút',
    sections: [
      ['3 phút · FE sang QA', ['switchqa', 'fehelp']],
      ['9 phút · Kỹ năng test', ['doublepay', 'qty', 'severity', 'retest', 'logincases', 'notime']],
      ['9 phút · Playwright Java', ['savebtn', 'rowbtn', 'failedsave', 'javaList', 'auto', 'flk']],
      ['5 phút · Jira', ['ticket', 'bugsample', 'fixjira', 'reject']],
      ['4 phút · Agile', ['agilemodel', 'sprintend']],
    ],
  },
  {
    id: 'live',
    title: 'Playwright Java',
    sections: [
      [
        'Tìm và kiểm tra',
        [
          'savebtn',
          'rowbtn',
          'iconbtn',
          'failedsave',
          'javaList',
          'locator',
          'testid',
          'visible',
          'state',
          'disabled',
          'verify',
        ],
      ],
      ['Chờ và tổ chức test', ['auto', 'wait', 'flk', 'context', 'pom', 'data', 'parallel']],
    ],
  },
  {
    id: 'jiraFlow',
    title: 'Jira',
    sections: [
      [
        'Từ ticket đến đóng lỗi',
        ['ticket', 'jira', 'bug', 'bugsample', 'severity', 'prio', 'fixjira', 'retest'],
      ],
      ['Tình huống', ['reject', 'norepro', 'regbug', 'prod']],
    ],
  },
  {
    id: 'scrum',
    title: 'Agile',
    sections: [
      [
        'Scrum và công việc QA',
        ['agilemodel', 'agile', 'sprintend', 'readreq', 'noreq', 'notime', 'stop', 'ask'],
      ],
    ],
  },
]

export const layout: Topic[] = [
  {
    id: 'start',
    title: 'Mở đầu',
    sections: [['Giới thiệu, bản thân', ['self', 'strength', 'challenge', 'why', 'ask']]],
  },
  {
    id: 'fe',
    title: 'Front-end',
    sections: [
      ['Bản thân (FE)', ['switchqa', 'selffe', 'whyqa', 'fehelp']],
      ['Vue', ['vue', 'vif', 'spa']],
      ['Web và công cụ', ['devtools', 'testid', 'storage']],
    ],
  },
  {
    id: 'qawork',
    title: 'Nghiệp vụ QA',
    sections: [
      ['Thực hành', ['doublepay', 'qty']],
      ['Đã bị hỏi ở dry run', ['retest', 'types6', 'prio', 'sdlc', 'ticket', 'form', 'bug']],
      ['Quy trình và mẫu viết', ['flow', 'readreq', 'casesample', 'bugsample']],
      [
        'Tập test nhiều tính năng',
        ['anyfeature', 'listcases', 'cartcases', 'uploadcases', 'logincases'],
      ],
      ['Khái niệm hay bị hỏi', ['qaqc', 'scenario', 'sanity', 'stop']],
    ],
  },
  {
    id: 'element',
    title: 'Element',
    sections: [
      ['Thực hành', ['savebtn', 'rowbtn', 'iconbtn', 'failedsave']],
      ['Thao tác', ['input', 'click', 'checkbox', 'dropdown', 'keyboard', 'signup']],
      ['Đọc và kiểm tra', ['gettext', 'visible', 'state', 'disabled', 'placeholder', 'color']],
      ['Tìm element', ['locator', 'many', 'xp', 'trello', 'handle']],
    ],
  },
  {
    id: 'event',
    title: 'Popup · Chờ',
    sections: [
      ['Cửa sổ và file', ['alert', 'popup', 'auth', 'download', 'frame']],
      ['Chờ và flaky', ['auto', 'wait', 'timeout', 'flk']],
    ],
  },
  {
    id: 'fw',
    title: 'Framework',
    sections: [
      ['Playwright', ['adv', 'selenium', 'context', 'methods', 'headless', 'shot']],
      ['Cấu trúc dự án', ['pom', 'data', 'exception', 'env', 'parallel']],
      ['CI và Git', ['jenkins', 'git']],
    ],
  },
  {
    id: 'tools',
    title: 'Allure · TestNG',
    sections: [
      ['Allure', ['allurewhat', 'allure', 'allureanno', 'allureattach', 'allurerun']],
      ['TestNG', ['testng', 'order', 'tgattr', 'provider', 'tgassert', 'suite']],
      ['Method hay dùng', ['common']],
    ],
  },
  {
    id: 'qa',
    title: 'QA cơ bản',
    sections: [
      [
        'Kiến thức',
        ['lifecycle', 'testcase', 'severity', 'regression', 'levels', 'stlc', 'design', 'plan', 'choose'],
      ],
      ['Jira và Scrum', ['fixjira', 'agilemodel', 'sprintend']],
      ['Công việc hằng ngày', ['jira', 'agile', 'figma', 'ai']],
      ['Tình huống', ['notime', 'reject', 'regbug', 'prod', 'norepro', 'noreq']],
    ],
  },
  {
    id: 'code',
    title: 'Java · API',
    sections: [
      ['Java', ['javaList', 'oop', 'collection', 'verify', 'iface']],
      ['API và SQL', ['http', 'validate', 'getapi', 'sql']],
    ],
  },
]
