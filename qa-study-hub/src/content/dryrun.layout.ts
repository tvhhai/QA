// Cách xếp nút trên trang Tra nhanh: nhóm lớn (tab) → mục nhỏ → id câu hỏi trong dryrun.ts.
export const layout: { id: string; title: string; sections: [string, string[]][] }[] = [
  {
    id: 'start',
    title: 'Mở đầu',
    sections: [['Giới thiệu, bản thân', ['self', 'strength', 'challenge', 'why', 'ask']]],
  },
  {
    id: 'fe',
    title: 'Front-end',
    sections: [
      ['Bản thân (FE)', ['selffe', 'whyqa', 'fehelp']],
      ['Vue', ['vue', 'vif', 'spa']],
      ['Web và công cụ', ['devtools', 'testid', 'storage']],
    ],
  },
  {
    id: 'qawork',
    title: 'Nghiệp vụ QA',
    sections: [
      ['Đã bị hỏi ở dry run', ['retest', 'types6', 'prio', 'sdlc', 'ticket', 'form', 'bug']],
      ['Làm một feature (ví dụ Login)', ['flow', 'readreq', 'logincases', 'casesample', 'bugsample', 'anyfeature']],
      ['Khái niệm hay bị hỏi', ['qaqc', 'scenario', 'sanity', 'stop']],
    ],
  },
  {
    id: 'element',
    title: 'Element',
    sections: [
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
    title: 'QA · Jira',
    sections: [
      ['Kiến thức', ['lifecycle', 'testcase', 'severity', 'regression', 'levels', 'stlc', 'design', 'plan', 'choose']],
      ['Công việc hằng ngày', ['jira', 'agile', 'figma', 'ai']],
      ['Tình huống', ['notime', 'reject', 'regbug', 'prod', 'norepro', 'noreq']],
    ],
  },
  {
    id: 'code',
    title: 'Java · API',
    sections: [
      ['Java', ['oop', 'collection', 'verify', 'iface']],
      ['API và SQL', ['http', 'validate', 'getapi', 'sql']],
    ],
  },
]
