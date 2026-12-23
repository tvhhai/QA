import type { Entry } from './catalog'
import { localized } from './catalog'
import { lessons } from '@/content/lifecycle'

// A compact speaking version, with the full original available alongside it.
const short: Record<string, [string, string][]> = {
  self: [
    [
      'Hi, I’m Hai. I’m a front-end developer. I’ve worked with Vue, building forms and connecting them to APIs.',
      'Tôi là Hải, lập trình viên front-end làm form với Vue và tích hợp API.',
    ],
    [
      'When I build a form, I also think about what could go wrong. What if the user clicks Save twice?',
      'Khi làm form, tôi tự hỏi nếu người dùng bấm Lưu hai lần thì sao.',
    ],
    [
      'That’s why I want to build my QA skills. I’m practicing login tests with Playwright and Java so I can help the team catch bugs earlier.',
      'Tôi muốn học thêm QA và đang luyện test đăng nhập với Playwright và Java để giúp nhóm tìm lỗi sớm.',
    ],
  ],
  whyqa: [
    [
      'I want to learn how to test a feature from a user’s point of view.',
      'Tôi muốn học cách kiểm thử tính năng từ góc nhìn người dùng.',
    ],
    [
      'Working in QA would give me hands-on experience with test design and automation.',
      'Làm QA sẽ cho tôi kinh nghiệm thực tế về thiết kế ca kiểm thử và kiểm thử tự động.',
    ],
    [
      'I can use those skills to spot risks early and build features with fewer bugs.',
      'Tôi có thể áp dụng những kỹ năng đó để nhận ra rủi ro sớm và phát triển tính năng ít lỗi hơn.',
    ],
  ],
  ai: [
    ['I mainly use Codex and Claude.', 'Tôi chủ yếu dùng Codex và Claude.'],
    [
      'For a login test, I’d ask what cases I might have missed.',
      'Khi test đăng nhập, tôi sẽ hỏi xem mình có thể đã bỏ sót trường hợp nào.',
    ],
    [
      'I’d check each idea against the requirements and run the tests myself.',
      'Tôi sẽ đối chiếu từng gợi ý với yêu cầu rồi tự chạy test.',
    ],
  ],
  readreq: [
    ['I’d ask what counts as a failed login.', 'Tôi hỏi trường hợp nào được tính là đăng nhập sai.'],
    [
      'How many attempts are allowed, and how long is the lock?',
      'Được sai bao nhiêu lần và khóa trong bao lâu?',
    ],
    [
      'I’d confirm what should happen after a successful login.',
      'Tôi xác nhận sau khi đăng nhập đúng, bộ đếm lỗi có được đặt lại không.',
    ],
  ],
  locator: [
    [
      'I’d start with the role and name for a button, or the label for an input.',
      'Với nút, tôi ưu tiên role và tên. Với ô nhập, tôi dùng nhãn.',
    ],
    [
      'If several buttons match, I’d narrow the search to the right row.',
      'Nếu có nhiều nút giống nhau, tôi thu hẹp tìm kiếm vào đúng dòng.',
    ],
    [
      'If needed, I’d use a stable test ID or a short XPath.',
      'Khi cần, tôi dùng test ID ổn định hoặc XPath ngắn.',
    ],
  ],
  xp: [
    [
      'I’d start from a stable part of the page, like the order row.',
      'Tôi bắt đầu từ vùng ổn định, chẳng hạn dòng của đơn hàng.',
    ],
    ['Inside that row, I’d find the button by its text.', 'Trong dòng đó, tôi tìm nút theo nội dung chữ.'],
    [
      'I’d check that it matches just one button before clicking.',
      'Tôi xác minh chỉ khớp một nút trước khi bấm.',
    ],
  ],
  auto: [
    [
      'Before a click, Playwright waits for the button to be visible, stable and enabled.',
      'Trước khi bấm, Playwright chờ nút hiển thị, ổn định và được bật.',
    ],
    [
      'It also checks that the button can receive the click.',
      'Nó còn kiểm tra nút có nhận được cú bấm không.',
    ],
    [
      'I’d still verify the result, for example that the success message appears.',
      'Tôi vẫn phải kiểm tra kết quả, ví dụ có thông báo thành công.',
    ],
  ],
  pom: [
    [
      'A page object groups locators and actions for a page.',
      'Page object gom các locator và thao tác của một trang.',
    ],
    [
      'For example, LoginPage can have a login method that fills the form and clicks Sign in.',
      'Ví dụ LoginPage có hàm login để nhập dữ liệu và bấm Sign in.',
    ],
    [
      'The test checks the result. If a locator changes, I update it in one place.',
      'Test kiểm tra kết quả. Khi locator đổi, tôi chỉ cần sửa ở một nơi.',
    ],
  ],
  env: [
    [
      'I’d set up JDK 21, Maven and the Playwright browsers.',
      'Tôi chuẩn bị JDK 21, Maven và các trình duyệt cho Playwright.',
    ],
    [
      'I’d select the base URL by environment and load credentials from secrets.',
      'Tôi chọn URL theo môi trường và lấy thông tin đăng nhập từ kho bí mật.',
    ],
    [
      'I’d run a small login test locally and on Jenkins to check the setup.',
      'Tôi chạy thử login trên máy và trên Jenkins để xác nhận cấu hình.',
    ],
  ],
  switchqa: [
    ['My background is in front-end development with Vue.', 'Tôi làm front-end với Vue.'],
    [
      'I’m new to QA, but I know how forms and APIs can fail.',
      'Tôi mới chuyển sang QA nhưng hiểu các lỗi thường gặp với form và API.',
    ],
    [
      'I’m learning to test those risks with Playwright and Java.',
      'Tôi đang học kiểm thử các rủi ro đó bằng Playwright và Java.',
    ],
  ],
  fehelp: [
    ['I know how a web page talks to an API.', 'Tôi hiểu cách giao diện gọi API.'],
    [
      'If a button fails, I’d check the request and the response in DevTools.',
      'Nếu nút không hoạt động, tôi sẽ xem request và response trong DevTools.',
    ],
    [
      'That helps me give the developer clear evidence.',
      'Nhờ vậy tôi có thể cung cấp bằng chứng rõ ràng cho dev.',
    ],
  ],
  doublepay: [
    [
      'I’d test successful and declined payments in a sandbox.',
      'Tôi sẽ thử thanh toán thành công và bị từ chối ở môi trường thử nghiệm.',
    ],
    ['Then I’d click Pay twice on a slow connection.', 'Sau đó bấm Pay hai lần khi mạng chậm.'],
    ['I’d check that the customer was charged only once.', 'Kiểm tra khách chỉ bị trừ tiền một lần.'],
  ],
  bugsample: [
    ['On build 41, I entered the wrong password five times.', 'Ở build 41, tôi nhập sai mật khẩu năm lần.'],
    [
      'I expected a 15-minute lock, but I could still sign in.',
      'Tài khoản lẽ ra bị khóa 15 phút nhưng tôi vẫn đăng nhập được.',
    ],
    [
      'I’d attach a recording and link the bug to the story.',
      'Tôi sẽ đính kèm video và liên kết bug với story.',
    ],
  ],
  reject: [
    [
      'I’d check the steps and show the developer what happened.',
      'Tôi sẽ kiểm tra lại các bước và cho dev xem kết quả.',
    ],
    ['We’d compare it with the acceptance criteria.', 'Cùng đối chiếu với tiêu chí chấp nhận.'],
    ['If the rule is unclear, I’d ask the product owner.', 'Nếu quy tắc chưa rõ, tôi sẽ hỏi PO.'],
  ],
  agilemodel: [
    [
      'Agile means working in small steps and learning from feedback.',
      'Agile là làm từng phần nhỏ và điều chỉnh theo phản hồi.',
    ],
    ['Scrum is one way to do that.', 'Scrum là một cách thực hiện điều đó.'],
    [
      'As a QA, I’d clarify the story early and test during the sprint.',
      'Tôi sẽ làm rõ story sớm và kiểm thử trong sprint.',
    ],
  ],
  flk: [
    ['A flaky test can pass or fail without a code change.', 'Test lúc đạt lúc lỗi dù code không đổi.'],
    ['I’d check the trace, test data and timing.', 'Tôi sẽ kiểm tra trace, dữ liệu và thời điểm thao tác.'],
    ['I’d wait for the right condition and run the test again.', 'Tôi sẽ chờ đúng điều kiện rồi chạy lại.'],
  ],
}
const cues: Record<string, string[]> = {
  self: ['Vue', 'Double-click', 'Playwright Java'],
  whyqa: ['User perspective', 'Hands-on QA', 'Fewer bugs'],
  ai: ['Codex & Claude', 'Missed cases', 'Verify'],
  readreq: ['Failures', 'Limits', 'Reset'],
  locator: ['Role', 'Scope', 'Test ID'],
  xp: ['Row', 'Text', 'Unique'],
  pom: ['Locators', 'Actions', 'Reuse'],
  env: ['Tools', 'Config', 'Smoke test'],
  switchqa: ['Front-end', 'Risk', 'Automation'],
  fehelp: ['UI', 'API', 'Evidence'],
  doublepay: ['Sandbox', 'Double-click', 'One charge'],
  qty: ['Limits', 'Valid range', 'Invalid input'],
  bugsample: ['Steps', 'Expected vs actual', 'Evidence'],
  reject: ['Show', 'Compare', 'Clarify'],
  agilemodel: ['Small steps', 'Feedback', 'Sprint'],
  flk: ['Intermittent', 'Trace', 'Wait'],
  fixjira: ['Check build', 'Retest', 'Reopen'],
  savebtn: ['Locate', 'Click', 'Verify'],
  rowbtn: ['Find row', 'Check ID', 'Delete'],
  failedsave: ['Error', 'Keep input', 'Retry'],
  auto: ['Visible', 'Clickable', 'Verify'],
}
export function spoken(item: Entry) {
  const tr = localized[item.id]
  const full = item.say.map((line, i) => [line, tr.say[i]])
  if (item.end) full.push([item.end, tr.end ?? ''])
  const lesson = item.step && lessons[item.step]
  const useLesson =
    lesson &&
    [
      'severity',
      'retest',
      'ticket',
      'notime',
      'logincases',
      'flow',
      'sdlc',
      'stlc',
      'bug',
      'lifecycle',
      'norepro',
    ].includes(item.id)
  const brief = short[item.id] ?? (useLesson ? lesson.lines.map(([, en, vi]) => [en, vi]) : full)
  const keywords =
    cues[item.id] ?? (useLesson ? lesson.lines.map(([cue]) => cue) : tr.words.slice(0, 3).map((w) => w[0]))
  return { full, brief, keywords, hasMore: brief !== full }
}
