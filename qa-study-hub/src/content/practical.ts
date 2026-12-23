import type { Script } from './dryrun'
import type { Translation } from './dryrun.vi'

type Scenario = {
  id: string
  tag: string
  q: [string, string]
  lines: [string, string][]
  words: Translation['words']
  code?: string
}

const scenarios: Scenario[] = [
  {
    id: 'iconbtn',
    tag: 'Nút chỉ có icon',
    q: [
      'How would you find a button with no visible text?',
      'Tìm nút chỉ có biểu tượng, không có chữ, thế nào?',
    ],
    lines: [
      [
        'I’d inspect the button and check its accessible name.',
        'Tôi xem HTML và kiểm tra tên truy cập của nút.',
      ],
      [
        'If the button has an aria-label of Close, I can use that name with getByRole.',
        'Nếu nút có aria-label là Close, tôi dùng tên đó với getByRole.',
      ],
      [
        'I’d click it and verify that the dialog closes. If there is no name, I’d flag the accessibility issue and ask for a stable test ID.',
        'Bấm nút rồi xác minh hộp thoại đã đóng. Nếu thiếu tên, tôi báo vấn đề trợ năng và đề nghị thêm test ID ổn định.',
      ],
    ],
    words: [
      ['accessible name', 'tên truy cập'],
      ['dialog', 'hộp thoại'],
      ['hidden', 'bị ẩn'],
    ],
    code: '// <button aria-label="Close"><svg>…</svg></button>\nLocator dialog = page.getByRole(AriaRole.DIALOG);\nassertThat(dialog).isVisible();\ndialog.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()\n    .setName("Close").setExact(true)).click();\nassertThat(dialog).isHidden();',
  },
  {
    id: 'javaList',
    tag: 'Java · Kiểm tra List',
    q: [
      'How would you verify a list of product names in Java?',
      'Dùng Java kiểm tra danh sách sản phẩm hiển thị thế nào?',
    ],
    lines: [
      [
        'I’d use a List because order matters and names may repeat.',
        'Tôi dùng List vì cần giữ thứ tự và tên có thể lặp.',
      ],
      [
        'I’d locate the product names and compare all the texts with the expected list.',
        'Tìm các tên sản phẩm và so sánh toàn bộ nội dung với danh sách kỳ vọng.',
      ],
      [
        'This checks the count, the order and the text. Playwright retries the assertion while the page loads.',
        'Cách này kiểm tra số lượng, thứ tự và chữ. Playwright thử lại đến khi khớp hoặc hết thời gian.',
      ],
    ],
    words: [
      ['List', 'danh sách'],
      ['order', 'thứ tự'],
      ['duplicates', 'phần tử trùng'],
    ],
    code: 'List<String> expected = List.of("Tea", "Milk", "Tea");\nLocator names = page.getByTestId("product-name");\nassertThat(names).hasText(expected.toArray(String[]::new));',
  },
  {
    id: 'switchqa',
    tag: 'Từ FE sang QA',
    q: ['How much QA experience do you have?', 'Bạn có bao nhiêu kinh nghiệm làm QA?'],
    lines: [
      [
        'My background is in front-end development with Vue.',
        'Tôi xuất phát từ lập trình giao diện với Vue.',
      ],
      [
        'I’m new to a dedicated QA role. As a developer, I worked on forms, API calls and error handling.',
        'Tôi mới chuyển sang vai trò QA chuyên trách. Khi làm FE, tôi xử lý biểu mẫu, gọi API và xử lý lỗi.',
      ],
      [
        'For example, I’d check what happens if a user clicks Save twice on a slow connection.',
        'Ví dụ, tôi sẽ kiểm tra chuyện gì xảy ra khi người dùng bấm Lưu hai lần lúc mạng chậm.',
      ],
      [
        'I’m practicing how to turn these risks into test cases with Playwright and Java.',
        'Tôi đang luyện chuyển những rủi ro này thành ca kiểm thử bằng Playwright và Java.',
      ],
    ],
    words: [
      ['background', 'nền tảng'],
      ['dedicated QA role', 'QA chuyên trách'],
      ['risk', 'rủi ro'],
    ],
  },
  {
    id: 'savebtn',
    tag: 'Tìm nút Save',
    q: ['Find the Save button and verify the change.', 'Hãy tìm nút Lưu và xác minh dữ liệu đã được lưu.'],
    lines: [
      [
        'I’d locate the button by its role and accessible name.',
        'Tôi tìm theo vai trò button và tên mà trình đọc màn hình nhận được.',
      ],
      [
        'I’d change the name, click Save and check the success message.',
        'Tôi đổi tên, bấm Lưu và kiểm tra thông báo thành công.',
      ],
      [
        'Then I’d reload the profile and check the new value. A message alone could be misleading.',
        'Tôi tải lại hồ sơ và kiểm tra tên mới. Chỉ nhìn thông báo có thể kết luận sai.',
      ],
    ],
    words: [
      ['locator', 'cách tìm'],
      ['assertion', 'kiểm tra kỳ vọng'],
      ['persist', 'vẫn còn sau tải lại'],
    ],
    code: `Locator name = page.getByLabel("Name");
name.fill("Mai");
page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
    .setName("Save").setExact(true)).click();
assertThat(page.getByRole(AriaRole.STATUS)).hasText("Saved");
page.reload();
assertThat(name).hasValue("Mai");`,
  },
  {
    id: 'rowbtn',
    tag: 'Nhiều nút Delete',
    q: [
      'Every row has a Delete button. How do you pick the right one?',
      'Mỗi dòng đều có nút Xóa. Làm sao xóa đúng đơn hàng?',
    ],
    lines: [
      [
        'I’d find the row by its unique order ID, then look for Delete inside that row.',
        'Tìm dòng theo mã đơn duy nhất rồi tìm nút Xóa trong dòng.',
      ],
      [
        'I’d check that exactly one row matches before deleting it.',
        'Kiểm tra chỉ có một dòng khớp trước khi xóa.',
      ],
      [
        'I’d verify that the target disappears and a different order stays visible.',
        'Kiểm tra đơn cần xóa biến mất và đơn khác vẫn còn.',
      ],
    ],
    words: [
      ['scope', 'giới hạn vùng tìm'],
      ['row', 'dòng'],
      ['unique', 'duy nhất'],
    ],
    code: `Locator row = page.getByRole(AriaRole.ROW).filter(
    new Locator.FilterOptions().setHas(page.getByText("QA-42",
        new Page.GetByTextOptions().setExact(true))));
assertThat(row).hasCount(1);
row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
    .setName("Delete")).click();
assertThat(row).hasCount(0);
assertThat(page.getByText("QA-43")).isVisible();`,
  },
  {
    id: 'failedsave',
    tag: 'API lỗi 500',
    q: ['Save returns HTTP 500. What would you verify?', 'Bấm Lưu gặp lỗi 500. Bạn kiểm tra gì trên UI?'],
    lines: [
      [
        'I’d expect an error message and no success message.',
        'Cần báo lỗi và không hiện thông báo thành công.',
      ],
      [
        'The form should keep my input and let me try again.',
        'Form nên giữ dữ liệu đã nhập và cho phép thử lại.',
      ],
      [
        'I’d check the network request and confirm the actual saved state before retrying.',
        'Tôi xem request trong Network và kiểm tra trạng thái thực tế trước khi thử lại. Lỗi 500 vẫn có thể xảy ra sau khi ghi dữ liệu.',
      ],
    ],
    words: [
      ['retry', 'thử lại'],
      ['error state', 'trạng thái lỗi'],
      ['input', 'dữ liệu nhập'],
    ],
    code: `page.route("**/api/profile", r -> r.fulfill(
    new Route.FulfillOptions().setStatus(500)));
page.getByLabel("Name").fill("Mai");
Locator save = page.getByRole(AriaRole.BUTTON,
    new Page.GetByRoleOptions().setName("Save"));
save.click();
assertThat(page.getByRole(AriaRole.ALERT)).containsText("Try again");
assertThat(page.getByLabel("Name")).hasValue("Mai");
assertThat(save).isEnabled();`,
  },
  {
    id: 'doublepay',
    tag: 'Bấm Pay hai lần',
    q: ['How would you test a payment button?', 'Bạn kiểm thử nút thanh toán như thế nào?'],
    lines: [
      [
        'First, I’d confirm the amount, currency and expected order status.',
        'Hỏi rõ số tiền, loại tiền và trạng thái đơn mong đợi.',
      ],
      [
        'In a sandbox, I’d try a successful payment, a declined card and a timeout.',
        'Ở môi trường thử nghiệm, kiểm tra thanh toán thành công, thẻ bị từ chối và hết thời gian chờ.',
      ],
      [
        'I’d double-click Pay on a slow connection and check the payment records for duplicate charges.',
        'Bấm Pay hai lần khi mạng chậm và kiểm tra lịch sử giao dịch xem có bị trừ tiền hai lần.',
      ],
      [
        'If the result is unclear, I’d check the order before trying again.',
        'Nếu chưa rõ kết quả, kiểm tra đơn trước khi thử lại.',
      ],
    ],
    words: [
      ['declined', 'bị từ chối'],
      ['duplicate charge', 'trừ tiền hai lần'],
      ['timeout', 'hết thời gian chờ'],
    ],
  },
  {
    id: 'qty',
    tag: 'Biên số lượng',
    q: [
      'Quantity must be an integer from 1 to 99. Which values would you test?',
      'Số lượng phải là số nguyên từ 1 đến 99. Bạn chọn dữ liệu nào?',
    ],
    lines: [
      [
        'I’d try 0, 1 and 2 at the lower boundary, then 98, 99 and 100 at the upper boundary.',
        'Thử ngay dưới, tại và ngay trên từng biên.',
      ],
      [
        'I’d expect 1 through 99 to pass. Zero and 100 should be rejected.',
        'Từ 1 đến 99 hợp lệ. Phải từ chối 0 và 100.',
      ],
      [
        'I’d also try a blank value, text and 1.5. I’d check the error and make sure the cart stays unchanged.',
        'Thử bỏ trống, nhập chữ và 1,5. Kiểm tra thông báo lỗi và giỏ hàng không đổi.',
      ],
    ],
    words: [
      ['boundary value', 'giá trị biên'],
      ['equivalence partition', 'lớp tương đương'],
      ['invalid input', 'dữ liệu sai'],
    ],
  },
  {
    id: 'fixjira',
    tag: 'Jira · Lỗi vẫn còn',
    q: [
      'A developer marks a bug as fixed in Jira. What do you do next?',
      'Dev báo đã sửa bug trên Jira. Bạn làm gì tiếp?',
    ],
    lines: [
      [
        'I’d check the fix is in the test build and repeat the original steps with the same data.',
        'Xác nhận bản test có bản sửa rồi thử lại đúng bước và dữ liệu cũ.',
      ],
      [
        'If it passes, I’d check related flows and update the ticket according to the team’s workflow.',
        'Nếu đạt, kiểm tra luồng liên quan rồi cập nhật ticket theo quy trình nhóm.',
      ],
      [
        'If it still fails, I’d reopen it if allowed and add fresh evidence.',
        'Nếu vẫn lỗi, mở lại nếu quy trình cho phép và đính kèm bằng chứng mới.',
      ],
      [
        'For example, “Still failing on build 42 in Chrome. I clicked Save once and got two records. I expected one.”',
        'Ví dụ ghi rõ bản build, trình duyệt, thao tác, thực tế và kỳ vọng.',
      ],
    ],
    words: [
      ['retest', 'kiểm tra lại lỗi'],
      ['regression', 'hồi quy'],
      ['reopen', 'mở lại'],
    ],
  },
  {
    id: 'agilemodel',
    tag: 'Agile và Scrum',
    q: [
      'What is Agile, and how would you work in a Scrum team?',
      'Agile là gì và bạn sẽ làm QA trong nhóm Scrum thế nào?',
    ],
    lines: [
      [
        'Agile means working in small steps and adapting based on feedback. Scrum is one way to do that.',
        'Agile hướng tới làm từng phần nhỏ và điều chỉnh theo phản hồi. Scrum là một khung làm việc theo hướng đó.',
      ],
      [
        'During refinement, I’d ask for examples of what the user should be able to do.',
        'Khi làm rõ yêu cầu, tôi xin ví dụ cụ thể về điều người dùng cần làm được.',
      ],
      [
        'During the sprint, I’d test small changes early and raise risks at the Daily Scrum.',
        'Trong sprint, tôi kiểm thử sớm từng phần và nêu rủi ro tại Daily Scrum.',
      ],
      [
        'At the review, we get feedback on the product. In the retrospective, we improve how we work.',
        'Review lấy phản hồi về sản phẩm. Retro cải thiện cách làm việc của nhóm.',
      ],
    ],
    words: [
      ['feedback', 'phản hồi'],
      ['acceptance criteria', 'tiêu chí chấp nhận'],
      ['retrospective', 'nhìn lại cách làm'],
    ],
  },
  {
    id: 'sprintend',
    tag: 'Cuối sprint',
    q: [
      'It’s the last day of the sprint and testing is incomplete. What would you do?',
      'Ngày cuối sprint mà chưa test xong thì xử lý sao?',
    ],
    lines: [
      [
        'I’d tell the team what passed, what is blocked and what is still untested.',
        'Nêu rõ phần đã đạt, phần bị chặn và phần chưa kiểm tra.',
      ],
      [
        'I’d focus on the highest risks first and ask a developer to help test.',
        'Ưu tiên rủi ro lớn nhất và nhờ dev cùng kiểm thử.',
      ],
      [
        'If the story doesn’t meet our Definition of Done, it goes back to the Product Backlog.',
        'Nếu chưa đạt tiêu chuẩn hoàn thành chung, story quay về Product Backlog.',
      ],
    ],
    words: [
      ['blocked', 'bị chặn'],
      ['untested', 'chưa kiểm tra'],
      ['Definition of Done', 'tiêu chuẩn hoàn thành chung'],
    ],
  },
]

export const practical: Script[] = scenarios.map(({ id, tag, q, lines, code }) => ({
  id,
  tag,
  q: q[0],
  say: lines.map(([en]) => en),
  vi: '',
  code,
  hot: true,
}))
export const translations: Record<string, Translation> = Object.fromEntries(
  scenarios.map(({ id, q, lines, words }) => [
    id,
    { q: q[1], say: lines.map(([, translation]) => translation), words },
  ]),
)
