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
    id: 'qaPhases',
    q: ['What does QA do in each phase of the SDLC?', 'QA làm gì ở từng giai đoạn của SDLC?'],
    lines: [
      [
        'Planning and requirements. I’d identify risks, ask about missing rules and agree on acceptance criteria.',
        'Lập kế hoạch và phân tích yêu cầu. Tôi sẽ xác định rủi ro, hỏi về quy tắc còn thiếu và thống nhất tiêu chí nghiệm thu.',
      ],
      [
        'Design. I’d review user flows and error states. For example, what should happen if a user clicks Save twice?',
        'Thiết kế. Tôi sẽ xem luồng thao tác và các trạng thái lỗi. Ví dụ, nếu người dùng bấm Lưu hai lần thì sao?',
      ],
      [
        'Development. I’d prepare test cases and data, and agree with developers on which checks to automate.',
        'Lập trình. Tôi sẽ chuẩn bị ca kiểm thử, dữ liệu và thống nhất với dev những gì cần tự động hóa.',
      ],
      [
        'Testing. I’d run the tests, report bugs, retest fixes and check related features.',
        'Kiểm thử. Tôi sẽ chạy test, báo lỗi, kiểm tra lại bản sửa và các chức năng liên quan.',
      ],
      [
        'Release and maintenance. I’d check key flows after deployment, review reported issues and add tests to prevent repeat bugs.',
        'Phát hành và bảo trì. Tôi sẽ kiểm tra luồng chính sau triển khai, xem lỗi được báo và thêm test để ngăn lỗi tái diễn.',
      ],
    ],
    tag: 'QA trong SDLC',
    words: [
      ['Risks', 'rủi ro'],
      ['Test design', 'thiết kế test'],
      ['Release', 'phát hành'],
    ],
  },
  {
    id: 'functional',
    q: [
      'What is the difference between functional and non-functional testing?',
      'Kiểm thử chức năng khác kiểm thử phi chức năng thế nào?',
    ],
    lines: [
      [
        'Functional testing checks what the system does. For example, can an Admin create a user while a Normal User is blocked?',
        'Kiểm thử chức năng kiểm tra hệ thống làm gì. Ví dụ, Admin có tạo được tài khoản và Normal User có bị chặn không?',
      ],
      [
        'Non-functional testing checks how well it works. For example, if the target is two seconds, does the page load that fast with 100 users online?',
        'Kiểm thử phi chức năng đánh giá chất lượng hoạt động. Ví dụ, nếu mục tiêu là hai giây, trang có tải kịp khi có 100 người dùng trực tuyến không?',
      ],
    ],
    tag: 'Functional vs Non-functional',
    words: [
      ['Behavior', 'hành vi'],
      ['Quality', 'chất lượng'],
      ['Load', 'tải'],
    ],
  },
  {
    id: 'verifyValidate',
    q: [
      'What is the difference between verification and validation?',
      'Verification và validation khác nhau thế nào?',
    ],
    lines: [
      [
        'Verification asks, “Did we build it according to the specification?” I’d check that the password reset link expires after the required 15 minutes.',
        'Verification kiểm tra sản phẩm có đúng đặc tả không. Tôi sẽ xác minh liên kết đặt lại mật khẩu hết hạn sau 15 phút như yêu cầu.',
      ],
      [
        'Validation asks, “Does it meet the user’s real need?” I’d check whether users can actually recover access in time, even if the email arrives late.',
        'Validation kiểm tra sản phẩm có đáp ứng nhu cầu thực tế không. Tôi sẽ xem người dùng có kịp lấy lại quyền truy cập khi email đến muộn không.',
      ],
    ],
    tag: 'Verification vs Validation',
    words: [
      ['Specification', 'đặc tả'],
      ['User need', 'nhu cầu người dùng'],
      ['Evidence', 'bằng chứng'],
    ],
  },
  {
    id: 'whenRegression',
    q: [
      'When do you perform regression testing and sanity testing?',
      'Khi nào bạn chạy regression test và sanity test?',
    ],
    lines: [
      [
        'After a small change, I’d run a focused sanity check first to see if the changed area works well enough to continue.',
        'Sau thay đổi nhỏ, tôi sẽ kiểm tra nhanh vùng vừa sửa để xem có thể test tiếp không.',
      ],
      [
        'I’d run regression tests after changes that could affect existing features and before release. The higher the risk, the wider the coverage.',
        'Tôi sẽ chạy hồi quy sau thay đổi có thể ảnh hưởng tính năng cũ và trước khi phát hành. Rủi ro càng cao thì phạm vi càng rộng.',
      ],
      [
        'For example, after a tax change, I’d check the new calculation first, then discounts, invoices and refunds.',
        'Ví dụ, sau khi thay đổi thuế, tôi sẽ kiểm tra cách tính mới trước, sau đó kiểm tra giảm giá, hóa đơn và hoàn tiền.',
      ],
    ],
    tag: 'Khi nào hồi quy?',
    words: [
      ['Sanity', 'kiểm tra hẹp'],
      ['Risk', 'rủi ro'],
      ['Regression', 'hồi quy'],
    ],
  },
  {
    id: 'urgentBug',
    q: ['How would you handle a P1/P2 or S1/S2 issue?', 'Bạn xử lý lỗi P1/P2 hoặc S1/S2 thế nào?'],
    lines: [
      [
        'I’d quickly check who is affected and whether data or a critical flow is at risk. I’d avoid repeating any action that could cause more damage.',
        'Tôi sẽ nhanh chóng xác định ai bị ảnh hưởng và liệu dữ liệu hay luồng chính có gặp rủi ro không. Tôi tránh lặp lại thao tác có thể gây thêm thiệt hại.',
      ],
      [
        'For an active critical incident, I’d alert the on-call team immediately, even before I have every detail. I’d log the evidence and follow the team’s escalation rules for other urgent issues.',
        'Nếu sự cố nghiêm trọng đang diễn ra, tôi sẽ báo ngay cho đội trực dù chưa đủ chi tiết. Tôi sẽ ghi bằng chứng và theo quy trình báo cấp trên cho các lỗi khẩn khác.',
      ],
      [
        'I’d help verify a workaround or fix, retest the original case, run focused regression tests and update the team on remaining risks.',
        'Tôi sẽ hỗ trợ xác minh biện pháp tạm thời hoặc bản sửa, test lại lỗi gốc, chạy hồi quy có trọng tâm và báo rủi ro còn lại.',
      ],
    ],
    tag: 'Xử lý P1/P2, S1/S2',
    words: [
      ['Impact', 'ảnh hưởng'],
      ['Escalate', 'báo cấp xử lý'],
      ['Verify', 'xác minh'],
    ],
  },
  {
    id: 'adminCreate',
    q: [
      'Only Admin can create users. The roles are Admin, Business and Normal User. The fields are Email, Display Name and Role. What would you test?',
      'Chỉ Admin được tạo người dùng. Hệ thống có ba vai trò Admin, Business và Normal User. Form có Email, Display Name và Role. Bạn test gì?',
    ],
    lines: [
      [
        'I’d confirm which roles an Admin can assign, which fields are required and whether email addresses must be unique.',
        'Tôi sẽ xác nhận Admin được gán vai trò nào, trường nào bắt buộc và email có phải duy nhất không.',
      ],
      [
        'As Admin, I’d create a user for each allowed role. I’d verify the saved email, name and role, then check the new user’s actual permissions.',
        'Với Admin, tôi sẽ tạo tài khoản cho từng vai trò được phép, kiểm tra email, tên và vai trò đã lưu, rồi xác minh quyền thực tế của tài khoản mới.',
      ],
      [
        'For both Business and Normal User, I’d check the button, the direct page URL and the create request. The server must deny creation and no account should appear.',
        'Với cả Business và Normal User, tôi sẽ kiểm tra nút tạo, đường dẫn trực tiếp và yêu cầu tạo tài khoản. Máy chủ phải từ chối và không có tài khoản mới.',
      ],
      [
        'I’d test missing fields, invalid or duplicate emails, blank and maximum-length names, and missing or unsupported roles against the agreed rules.',
        'Tôi sẽ đối chiếu quy tắc với trường bỏ trống, email sai hoặc trùng, tên chỉ có khoảng trắng hoặc dài tối đa, vai trò thiếu hoặc không hợp lệ.',
      ],
      [
        'I’d also double-click Submit and retry after a timeout. I’d expect clear feedback and no duplicate or partially created accounts.',
        'Tôi cũng sẽ bấm gửi hai lần và thử lại sau timeout. Tôi mong đợi thông báo rõ, không tạo trùng hay lưu tài khoản dở dang.',
      ],
    ],
    tag: 'Admin tạo user',
    words: [
      ['Permissions', 'quyền'],
      ['Validation', 'kiểm tra dữ liệu'],
      ['Duplicates', 'bản ghi trùng'],
    ],
  },
  {
    id: 'career',
    tag: 'Quay lại dev?',
    q: ['Do you see yourself going back to development?', 'Bạn có nghĩ mình sẽ quay lại làm dev không?'],
    lines: [
      [
        'I’m open to it. Right now, I want to grow in QA and help the team catch bugs early.',
        'Tôi để ngỏ khả năng đó. Hiện tại, tôi muốn phát triển kỹ năng QA và giúp nhóm phát hiện lỗi sớm.',
      ],
      [
        'If I return to development, I’ll use what I learn in QA to build features with fewer bugs.',
        'Nếu quay lại làm dev, tôi sẽ áp dụng những gì học được từ QA để làm ra tính năng ít lỗi hơn.',
      ],
      [
        'For example, I’d check what happens if someone clicks Save twice before the first request finishes.',
        'Ví dụ, tôi sẽ thử bấm Lưu lần nữa khi yêu cầu trước vẫn đang chạy.',
      ],
    ],
    words: [
      ['Open to it', 'để ngỏ khả năng'],
      ['QA skills', 'kỹ năng kiểm thử'],
      ['Fewer bugs', 'ít lỗi hơn'],
    ],
  },
  {
    id: 'handoff',
    tag: 'Nhận yêu cầu',
    q: [
      'Another team sends you a requirement. What do you do first?',
      'Nhóm khác gửi yêu cầu, bạn xử lý thế nào?',
    ],
    lines: [
      [
        'I’d ask who will use the feature and what they need to do.',
        'Tôi hỏi ai sẽ dùng tính năng và mục tiêu của họ.',
      ],
      [
        'I’d confirm the acceptance criteria with the team using an example.',
        'Tôi dùng ví dụ để chốt tiêu chí chấp nhận với bên gửi.',
      ],
      [
        'I’d record the rules in Jira and prepare test cases for the main risks.',
        'Tôi ghi quy tắc đã thống nhất vào Jira rồi viết test cho rủi ro chính.',
      ],
    ],
    words: [
      ['Goal', 'mục tiêu'],
      ['Confirm', 'xác nhận'],
      ['Test cases', 'ca kiểm thử'],
    ],
  },
  {
    id: 'noUI',
    tag: 'Chưa có màn hình',
    q: ['How would you write tests if the UI isn’t ready yet?', 'Chưa có màn hình thì viết test thế nào?'],
    lines: [
      [
        'I can write test cases from the business rules before the UI is ready.',
        'Tôi có thể viết test case từ quy tắc nghiệp vụ khi chưa có UI.',
      ],
      [
        'For example, after five failed logins, the correct password should still be blocked during the lock period.',
        'Ví dụ, sau 5 lần sai, nhập đúng khi còn thời hạn khóa vẫn phải bị chặn.',
      ],
      [
        'If the API is ready, I’d test it first. I’d add browser checks once the UI is available.',
        'Có API thì kiểm tra trước. Khi UI sẵn sàng, tôi mới kiểm tra trên trình duyệt.',
      ],
    ],
    words: [
      ['Rules', 'quy tắc'],
      ['API first', 'thử API nếu có'],
      ['UI later', 'xác minh UI sau'],
    ],
    code: 'Given an active account with no failed attempts\nWhen I enter a wrong password five times\nAnd I enter the correct password one minute later\nThen sign-in is blocked and no session is created.\n\nNếu chưa có cả API, xác nhận ví dụ với BA và chuẩn bị dữ liệu. Chưa thể kết luận tính năng đã pass.',
  },
  {
    id: 'ciFail',
    tag: 'Local pass, CI fail',
    q: [
      'Your test passes locally but fails on Jenkins. How would you investigate?',
      'Test chạy ở máy bạn thì pass nhưng Jenkins lại fail. Bạn làm gì?',
    ],
    lines: [
      [
        'I’d find the first failing step in the Jenkins log and check the Playwright trace if available.',
        'Tôi tìm bước lỗi đầu tiên trong log Jenkins và xem trace nếu có.',
      ],
      [
        'I’d compare the commit, environment, browser version and test data.',
        'Tôi so sánh phiên bản code, môi trường, trình duyệt và dữ liệu.',
      ],
      [
        'I’d run the same test locally in headless mode, fix the cause and rerun it on Jenkins.',
        'Tôi chạy lại cùng test ở chế độ không mở cửa sổ trình duyệt, sửa nguyên nhân rồi kiểm tra trên Jenkins.',
      ],
    ],
    words: [
      ['Logs', 'nhật ký'],
      ['Compare', 'so sánh'],
      ['Reproduce', 'tái hiện'],
    ],
    code: 'Ví dụ: Jenkins dừng ở bước chờ Dashboard.\n1. Trace cho thấy màn hình vẫn ở Login.\n2. Kiểm tra phản hồi đăng nhập và cấu hình tài khoản CI.\n3. Nếu API trả 401, xử lý lỗi xác thực trước khi đổi timeout.\n4. Chạy lại trên cùng môi trường và xác minh kết quả.',
  },
  {
    id: 'waitFail',
    tag: 'Xử lý timeout',
    q: [
      'Playwright times out when clicking Save. What would you check?',
      'Playwright bị timeout khi bấm Save. Bạn kiểm tra gì?',
    ],
    lines: [
      [
        'I’d check the trace to see what Playwright was waiting for.',
        'Tôi xem trace để biết Playwright đang chờ điều kiện gì.',
      ],
      [
        'I’d check the locator, the button state and any overlay blocking the click.',
        'Kiểm tra locator, trạng thái nút và lớp phủ có chặn click không.',
      ],
      [
        'I’d fix the cause. I’d only increase the timeout if the extra wait is expected.',
        'Tôi xử lý nguyên nhân. Chỉ tăng timeout khi thời gian chờ dài hơn là hợp lý.',
      ],
    ],
    words: [
      ['Trace', 'xem bước lỗi'],
      ['State', 'trạng thái'],
      ['Cause', 'nguyên nhân'],
    ],
    code: 'Locator save = page.getByRole(AriaRole.BUTTON,\n    new Page.GetByRoleOptions().setName("Save"));\nassertThat(save).isEnabled();\nsave.click();\nassertThat(page.getByRole(AriaRole.STATUS)).hasText("Saved");',
  },
  {
    id: 'xpathAlert',
    tag: 'XPath → Alert',
    q: [
      'Use XPath to click Delete. How would you handle the browser alert?',
      'Dùng XPath bấm Delete. Bạn xử lý hộp thoại trình duyệt thế nào?',
    ],
    lines: [
      [
        'I’d use XPath to find the button. A browser alert is outside the page DOM.',
        'Tôi dùng XPath tìm nút. Alert gốc của trình duyệt nằm ngoài DOM.',
      ],
      [
        'I’d register the dialog handler before clicking, then accept the alert.',
        'Tôi đăng ký xử lý dialog trước khi bấm, rồi chấp nhận alert.',
      ],
      [
        'I’d check the message and verify that the item is gone.',
        'Tôi kiểm tra nội dung thông báo và xác nhận mục đã biến mất.',
      ],
    ],
    words: [
      ['Locate', 'tìm nút'],
      ['Listen', 'đăng ký trước'],
      ['Verify', 'xác minh'],
    ],
    code: `// Ví dụ alert thông báo sau khi xóa
Locator row = page.getByTestId("order-42");
assertThat(row).isVisible();
var message = new java.util.concurrent.atomic.AtomicReference<String>();
page.onceDialog(d -> {
    message.set(d.message());
    d.accept();
});
row.locator("xpath=.//button[normalize-space(.)='Delete']").click();
assertThat(row).hasCount(0);
org.testng.Assert.assertEquals(message.get(), "Order deleted");`,
  },
  {
    id: 'modal',
    tag: 'Alert hay modal?',
    q: ['What if the popup is an HTML modal instead?', 'Nếu hộp thoại là modal HTML thì sao?'],
    lines: [
      [
        'I’d inspect the page to see if the dialog is in the DOM.',
        'Tôi dùng DevTools xem hộp thoại có nằm trong DOM không.',
      ],
      [
        'For an HTML modal, I’d find the Confirm button inside the dialog and click it.',
        'Nếu là HTML, tôi tìm và bấm nút Confirm bên trong hộp thoại.',
      ],
      [
        'I’d verify that the modal closes and the correct item disappears.',
        'Tôi xác minh modal đóng và đúng mục đã biến mất.',
      ],
    ],
    words: [
      ['Inspect', 'xem DOM'],
      ['Scope', 'giới hạn vùng tìm'],
      ['Verify', 'kiểm tra'],
    ],
    code: `// Sau khi bấm Delete, nếu modal có role="dialog"
Locator modal = page.getByRole(AriaRole.DIALOG);
assertThat(modal).isVisible();
modal.getByRole(AriaRole.BUTTON,
    new Locator.GetByRoleOptions().setName("Confirm")).click();
assertThat(modal).isHidden();
assertThat(page.getByTestId("order-42")).hasCount(0);`,
  },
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
