// One spoken answer in three short beats. Each cue has a plain-language translation.
type Line = readonly [cue: string, english: string, vietnamese: string]
export interface Lesson {
  label: string
  vi: string
  question: string
  translated: string
  lines: readonly [Line, Line, Line]
  example: string
  next: ReadonlyArray<readonly [label: string, id: string]>
}

export const lessons = {
  overview: {
    label: 'Overview',
    vi: 'Tổng quan',
    question: 'How would you test a feature from start to finish?',
    translated: 'Bạn sẽ kiểm thử một tính năng từ đầu đến cuối thế nào?',
    lines: [
      [
        'Read',
        'First, I’d read the ticket and ask about unclear rules.',
        'Đọc ticket và hỏi rõ quy tắc còn thiếu.',
      ],
      [
        'Test',
        'Then I’d test valid and invalid cases and report any bugs.',
        'Thử dữ liệu đúng, sai và báo lỗi nếu có.',
      ],
      [
        'Check',
        'After a fix, I’d retest the bug and check related features.',
        'Sau khi sửa, thử lại lỗi cũ và kiểm tra các chức năng liên quan.',
      ],
    ],
    example:
      'Kể bằng một ví dụ xuyên suốt. Quy định là sai mật khẩu 5 lần liên tiếp thì khóa đăng nhập 15 phút. Nếu sai 5 lần rồi nhập đúng vẫn vào được thì sao?',
    next: [
      ['Bắt đầu từ ticket', 'ticket'],
      ['Phân biệt các vòng đời', 'sdlc'],
    ],
  },
  sdlc: {
    label: 'SDLC',
    vi: 'Vòng đời phần mềm',
    question: 'What is the SDLC? When does QA get involved?',
    translated: 'SDLC là gì? QA tham gia từ khi nào?',
    lines: [
      [
        'Plan',
        'SDLC means Software Development Life Cycle. It starts with a user need.',
        'Vòng đời phát triển phần mềm bắt đầu từ nhu cầu người dùng.',
      ],
      [
        'Build',
        'The team designs, builds and tests the feature. QA can help from day one.',
        'Nhóm thiết kế, xây dựng và kiểm thử. QA có thể góp ý ngay từ đầu.',
      ],
      [
        'Improve',
        'After release, we monitor the feature and use feedback to improve it.',
        'Sau phát hành, theo dõi và cải thiện dựa trên phản hồi.',
      ],
    ],
    example:
      'SDLC bao quát cả sản phẩm. STLC mô tả riêng công việc kiểm thử trong đó. Khi làm Agile, các hoạt động có thể lặp lại và chồng lên nhau.',
    next: [
      ['QA làm gì?', 'stlc'],
      ['Trong Scrum', 'agile'],
    ],
  },
  need: {
    label: 'Plan',
    vi: 'Yêu cầu',
    question: 'What would you ask before the team starts coding?',
    translated: 'Bạn hỏi gì trước khi dev bắt đầu viết code?',
    lines: [
      ['User', 'I’d ask who will use the feature.', 'Hỏi ai dùng tính năng này.'],
      ['Goal', 'I’d ask what the user needs to do.', 'Hỏi người dùng cần làm gì.'],
      [
        'Rule',
        'Then I’d confirm the rules with the product owner.',
        'Xác nhận quy tắc với người phụ trách sản phẩm.',
      ],
    ],
    example:
      'Khóa tài khoản hay chỉ khóa đăng nhập trên thiết bị này? Có cần cho phép quên mật khẩu trong lúc bị khóa không?',
    next: [
      ['Xem thiết kế', 'design'],
      ['Đọc ticket', 'ticket'],
    ],
  },
  design: {
    label: 'Design',
    vi: 'Thiết kế',
    question: 'How does your front-end background help with testing?',
    translated: 'Kinh nghiệm FE giúp gì khi kiểm thử?',
    lines: [
      [
        'UI',
        'As a front-end developer, I look at the different screen states.',
        'Từ góc nhìn FE, tôi xem từng trạng thái giao diện.',
      ],
      [
        'API',
        'I’d check how the UI handles each API response.',
        'Kiểm tra giao diện xử lý từng phản hồi API ra sao.',
      ],
      [
        'Risk',
        'I’d ask what happens if the request is slow or fails.',
        'Hỏi điều gì xảy ra khi mạng chậm hoặc request lỗi.',
      ],
    ],
    example:
      'Nút Login có bị bấm hai lần lúc chờ không? Nếu API từ chối vì tài khoản bị khóa, UI có hiện đúng thông báo đã thống nhất không?',
    next: [
      ['Khi dev đang code', 'build'],
      ['Viết test case', 'cases'],
    ],
  },
  build: {
    label: 'Build',
    vi: 'Phát triển',
    question: 'What can QA do while developers are coding?',
    translated: 'Dev đang code thì QA làm gì?',
    lines: [
      ['Review', 'I’d review the examples with the developer.', 'Trao đổi các ví dụ với dev.'],
      ['Prepare', 'I’d prepare accounts and test cases.', 'Chuẩn bị tài khoản và ca kiểm thử.'],
      [
        'Automate',
        'I’d pick stable, repeated checks for automation.',
        'Chọn những kiểm tra ổn định, hay lặp lại để tự động hóa.',
      ],
    ],
    example:
      'Chuẩn bị riêng tài khoản đang hoạt động và tài khoản bị khóa. Với Playwright Java, có thể viết sẵn thao tác nhập dữ liệu và bấm Login.',
    next: [
      ['Kiểm tra bằng Playwright', 'test'],
      ['Lên kế hoạch test', 'plan'],
    ],
  },
  test: {
    label: 'Test',
    vi: 'Kiểm thử',
    question: 'How would you verify login with Playwright and Java?',
    translated: 'Bạn xác minh đăng nhập bằng Playwright Java như thế nào?',
    lines: [
      [
        'Find',
        'I’d find the fields by label and the button by role and name.',
        'Tìm các ô nhập theo nhãn, tìm nút theo vai trò và tên.',
      ],
      [
        'Act',
        'I’d enter valid credentials and click Sign in.',
        'Nhập thông tin tài khoản hợp lệ rồi bấm Sign in.',
      ],
      [
        'Verify',
        'I’d check that the dashboard shows the correct user.',
        'Xác minh Dashboard hiển thị đúng người dùng.',
      ],
    ],
    example:
      'Ví dụ với tài khoản Mai trên staging. Sau khi đăng nhập, kiểm tra tên bằng assertThat(page.getByTestId("user-name")).hasText("Mai"). Bấm nút thành công chưa đủ để xác nhận đăng nhập.',
    next: [
      ['Chọn ca kiểm thử', 'cases'],
      ['Sau phát hành', 'release'],
    ],
  },
  release: {
    label: 'Release',
    vi: 'Phát hành',
    question: 'How would you check a release?',
    translated: 'Bạn kiểm tra bản phát hành thế nào?',
    lines: [
      ['Risk', 'I’d share the test results and any open risks.', 'Báo kết quả kiểm thử và rủi ro còn lại.'],
      [
        'Smoke',
        'After deployment, I’d run the agreed smoke tests.',
        'Sau triển khai, chạy các kiểm tra nhanh đã thống nhất.',
      ],
      ['Monitor', 'I’d watch for errors and report problems early.', 'Theo dõi lỗi và báo sớm.'],
    ],
    example:
      'Đăng nhập bằng tài khoản thử được phép và mở Dashboard. Tránh thử khóa tài khoản người dùng thật trên production.',
    next: [
      ['Phản hồi mới', 'need'],
      ['Kết thúc test', 'finish'],
    ],
  },
  stlc: {
    label: 'STLC',
    vi: 'Vòng đời kiểm thử',
    question: 'Can you explain the STLC in simple terms?',
    translated: 'Bạn giải thích ngắn gọn vòng đời kiểm thử thế nào?',
    lines: [
      [
        'Plan',
        'STLC means Software Testing Life Cycle. I’d review the requirements and plan the tests.',
        'Phân tích yêu cầu, phạm vi và rủi ro.',
      ],
      [
        'Prepare',
        'I’d write test cases and prepare the data and environment.',
        'Viết ca kiểm thử, chuẩn bị dữ liệu và môi trường.',
      ],
      [
        'Run',
        'I’d run the tests, track bugs and share the results.',
        'Chạy test, theo dõi lỗi và tổng kết kết quả.',
      ],
    ],
    example:
      'Hãy nhớ ba việc trước, trong và sau khi test. Jira theo dõi công việc của nhóm. Vòng đời bug chỉ bắt đầu khi có lỗi cần theo dõi.',
    next: [
      ['Nhận ticket', 'ticket'],
      ['Đã tìm thấy bug', 'bug'],
    ],
  },
  ticket: {
    label: 'Ticket',
    vi: 'Nhận việc',
    question: 'What do you do when you receive a Jira ticket?',
    translated: 'Nhận ticket trên Jira thì bạn làm gì trước?',
    lines: [
      ['Read', 'I’d read the story and its acceptance criteria.', 'Đọc nhu cầu và tiêu chí chấp nhận (AC).'],
      ['Ask', 'I’d ask the BA or product owner about unclear rules.', 'Hỏi BA hoặc PO nếu quy tắc chưa rõ.'],
      ['Confirm', 'I’d confirm the expected result with an example.', 'Dùng ví dụ để chốt kết quả mong đợi.'],
    ],
    example:
      'Story QA-101 yêu cầu khóa sau 5 lần sai liên tiếp. Nếu sai 4 lần rồi đăng nhập đúng, bộ đếm có về 0 không? Hỏi trước khi kết luận lỗi.',
    next: [
      ['Lập kế hoạch', 'plan'],
      ['Story hay Bug?', 'report'],
    ],
  },
  plan: {
    label: 'Plan',
    vi: 'Ưu tiên',
    question: 'What if you don’t have enough time to test everything?',
    translated: 'Không đủ thời gian kiểm thử thì làm gì?',
    lines: [
      ['Risk', 'I’d start with high-risk areas and recent changes.', 'Ưu tiên rủi ro cao và phần vừa sửa.'],
      ['Core', 'I’d test the main user flow first.', 'Kiểm tra luồng chính trước.'],
      ['Share', 'I’d tell the team what I couldn’t test.', 'Báo rõ phần chưa kiểm thử.'],
    ],
    example:
      'Ưu tiên đăng nhập đúng và quy tắc khóa tài khoản. Nếu chưa kiểm tra đủ các trình duyệt, ghi rõ phạm vi còn thiếu trong báo cáo.',
    next: [
      ['Thiết kế test', 'cases'],
      ['Cuối sprint', 'agile'],
    ],
  },
  cases: {
    label: 'Cases',
    vi: 'Thiết kế ca',
    question: 'Which test cases would you write for login?',
    translated: 'Bạn sẽ viết những test case nào cho đăng nhập?',
    lines: [
      [
        'Valid',
        'I’d check that valid credentials open the dashboard.',
        'Đăng nhập đúng phải vào được Dashboard.',
      ],
      ['Invalid', 'I’d try a wrong password and empty fields.', 'Thử sai mật khẩu và để trống.'],
      [
        'Boundary',
        'I’d check the fourth, fifth and sixth attempts.',
        'Kiểm tra trước, tại và sau ngưỡng khóa.',
      ],
    ],
    example:
      'Dùng tài khoản thử riêng trên staging. Sau 4 lần sai vẫn chưa khóa. Sai lần thứ 5 phải khóa. Lần thứ 6 nhập đúng trong 15 phút vẫn phải bị chặn.',
    next: [
      ['Chạy test', 'execute'],
      ['Khi thiếu thời gian', 'plan'],
    ],
  },
  execute: {
    label: 'Run',
    vi: 'Chạy test',
    question: 'How do you know if a test passed?',
    translated: 'Làm sao bạn biết một test đã đạt?',
    lines: [
      [
        'Set up',
        'I’d check the build, environment and starting data.',
        'Kiểm tra bản build, môi trường và dữ liệu ban đầu.',
      ],
      [
        'Compare',
        'I’d compare the actual result with the expected result.',
        'Đối chiếu kết quả thực tế với kỳ vọng.',
      ],
      [
        'Record',
        'I’d record the result and collect evidence if it fails.',
        'Ghi kết quả và lưu bằng chứng nếu thất bại.',
      ],
    ],
    example:
      'Sau 5 lần sai, lần thứ 6 nhập đúng lại mở Dashboard. Kỳ vọng là vẫn bị khóa. Nếu môi trường hỏng khiến chưa chạy được thì ghi Blocked.',
    next: [
      ['Fail · Báo lỗi', 'report'],
      ['Pass · Tổng kết', 'finish'],
    ],
  },
  finish: {
    label: 'Review',
    vi: 'Tổng kết',
    question: 'What would you include in a test summary?',
    translated: 'Báo cáo kết thúc kiểm thử gồm gì?',
    lines: [
      ['Scope', 'I’d say what I tested and on which build.', 'Nêu phạm vi và bản build đã kiểm tra.'],
      ['Results', 'I’d list passed, failed and blocked tests.', 'Liệt kê số ca đạt, lỗi và bị chặn.'],
      ['Risks', 'I’d share open bugs and remaining risks.', 'Báo lỗi còn mở và rủi ro còn lại.'],
    ],
    example:
      'Ví dụ build 41 có 10 ca dự kiến. 8 đạt, 1 thất bại và 1 bị chặn. Lỗi khóa đăng nhập vẫn mở nên cần báo rủi ro trước quyết định phát hành.',
    next: [
      ['Sau triển khai', 'release'],
      ['Còn lỗi', 'bug'],
    ],
  },
  bug: {
    label: 'Bug life cycle',
    vi: 'Vòng đời lỗi',
    question: 'What happens after you find a bug?',
    translated: 'Sau khi phát hiện lỗi thì quy trình diễn ra thế nào?',
    lines: [
      ['Report', 'I’d reproduce the issue and report it in Jira.', 'Tái hiện và tạo bug trên Jira.'],
      ['Fix', 'The team reviews the bug and a developer fixes it.', 'Nhóm xem xét, ưu tiên rồi dev sửa.'],
      [
        'Verify',
        'I’d verify the fix and close or reopen the bug.',
        'Kiểm tra bản sửa rồi đóng hoặc mở lại lỗi.',
      ],
    ],
    example:
      'Đây là một workflow ví dụ. Trạng thái và quyền đóng, mở lại ticket phụ thuộc từng team. Dev đánh dấu Fixed chưa có nghĩa QA đã xác minh.',
    next: [
      ['Tạo bug', 'report'],
      ['Retest và regression', 'checks'],
    ],
  },
  report: {
    label: 'Report',
    vi: 'Tạo bug',
    question: 'How would you create a bug ticket in Jira?',
    translated: 'Bạn tạo ticket báo lỗi trên Jira như thế nào?',
    lines: [
      [
        'Reproduce',
        'I’d reproduce the bug and check for duplicates.',
        'Thử lại và tìm xem lỗi đã được báo chưa.',
      ],
      [
        'Describe',
        'I’d add the build, steps, expected result and actual result.',
        'Ghi bản build, bước tái hiện, kỳ vọng và thực tế.',
      ],
      [
        'Attach',
        'I’d attach evidence and link the bug to the story.',
        'Đính kèm bằng chứng và liên kết với story.',
      ],
    ],
    example:
      'Tạo Bug QA-124 và liên kết Story QA-101. Trên staging build 41, sai 5 lần rồi nhập đúng vẫn vào được. Phải bị khóa 15 phút. Đính kèm video đã che thông tin nhạy cảm.',
    next: [
      ['Đánh giá lỗi', 'triage'],
      ['Không tái hiện được', 'repro'],
    ],
  },
  repro: {
    label: 'Reproduce',
    vi: 'Tái hiện',
    question: 'What if the developer cannot reproduce the issue?',
    translated: 'Nếu dev không tái hiện được lỗi thì sao?',
    lines: [
      [
        'Match',
        'I’d compare our builds, browsers and test data.',
        'So sánh bản build, trình duyệt và dữ liệu.',
      ],
      [
        'Show',
        'I’d share a recording and the network response.',
        'Chia sẻ video và phản hồi API đã ẩn dữ liệu nhạy cảm.',
      ],
      ['Pair', 'I’d try to reproduce it together with the developer.', 'Cùng dev thử lại.'],
    ],
    example:
      'Dev thử trên build 42 nhưng QA thấy lỗi ở build 41. Kiểm tra lại cùng phiên bản, cấu hình khóa và tài khoản có bộ đếm ban đầu bằng 0.',
    next: [
      ['Đã tái hiện', 'report'],
      ['Cần chốt yêu cầu', 'ticket'],
    ],
  },
  triage: {
    label: 'Triage',
    vi: 'Đánh giá',
    question: 'What is the difference between severity and priority?',
    translated: 'Mức độ nghiêm trọng và độ ưu tiên khác nhau thế nào?',
    lines: [
      [
        'Impact',
        'Severity is how much harm the bug can cause.',
        'Severity cho biết lỗi gây ảnh hưởng lớn đến đâu.',
      ],
      ['Urgency', 'Priority is how soon we need to fix it.', 'Priority cho biết cần sửa gấp đến đâu.'],
      [
        'Agree',
        'I’d explain the impact so the team can agree on priority.',
        'Nêu tác động để nhóm thống nhất ưu tiên.',
      ],
    ],
    example:
      'Sai logo trước giờ demo có thể ít ảnh hưởng chức năng nhưng cần sửa ngay. Với lỗi khóa tài khoản, cần đánh giá phạm vi người dùng và rủi ro trước khi xếp mức.',
    next: [
      ['Dev sửa lỗi', 'fix'],
      ['Dev chưa đồng ý', 'repro'],
    ],
  },
  fix: {
    label: 'Fix',
    vi: 'Dev sửa',
    question: 'A developer says the issue is fixed. What do you check first?',
    translated: 'Dev báo đã sửa. Việc đầu tiên cần kiểm tra là gì?',
    lines: [
      ['Build', 'I’d check which build contains the fix.', 'Xác nhận bản build có bản sửa.'],
      ['Deploy', 'I’d verify that it’s on the test environment.', 'Xác minh bản đó đã lên môi trường test.'],
      [
        'Reset',
        'I’d reset the test data before I try again.',
        'Đưa dữ liệu về đúng trạng thái ban đầu trước khi thử lại.',
      ],
    ],
    example:
      'QA-124 đã được sửa ở build 42. Nếu staging còn ở build 41 thì chưa thể kết luận bản sửa thất bại. Báo team và chờ đúng bản.',
    next: [['Đúng build · Retest', 'retest']],
  },
  checks: {
    label: 'Retest vs Regression',
    vi: 'Hai mục đích kiểm tra',
    question: 'How is retesting different from regression testing?',
    translated: 'Kiểm tra lại lỗi khác kiểm thử hồi quy ở điểm nào?',
    lines: [
      [
        'Same bug',
        'Retesting checks whether the original bug is fixed.',
        'Retest kiểm tra đúng lỗi vừa sửa.',
      ],
      [
        'Other flows',
        'Regression testing checks whether a change broke existing features.',
        'Regression xem thay đổi có làm hỏng chức năng vốn hoạt động không.',
      ],
      [
        'Example',
        'I’d retest account locking and also check password reset.',
        'Thử lại lỗi khóa tài khoản rồi kiểm tra thêm đặt lại mật khẩu.',
      ],
    ],
    example:
      'Retest còn gọi là confirmation testing. Regression có thể chạy sau bất kỳ thay đổi nào dựa trên rủi ro, kể cả khi không có bug vừa sửa.',
    next: [
      ['Cùng lỗi', 'retest'],
      ['Luồng liên quan', 'regression'],
    ],
  },
  retest: {
    label: 'Retest',
    vi: 'Thử lỗi cũ',
    question: 'How would you retest this login bug?',
    translated: 'Bạn kiểm tra lại lỗi đăng nhập này thế nào?',
    lines: [
      [
        'Repeat',
        'I’d repeat the original steps on the fixed build.',
        'Lặp đúng các bước cũ trên bản đã sửa.',
      ],
      [
        'Verify',
        'After five failures, I’d check that login stays blocked for fifteen minutes.',
        'Sau 5 lần sai, kiểm tra đăng nhập bị chặn đủ 15 phút.',
      ],
      ['Update', 'I’d record the result in Jira.', 'Cập nhật kết quả lên Jira.'],
    ],
    example:
      'Build 42, thử lại với điều kiện ban đầu như build 41. Nhập đúng ngay sau lần sai thứ 5 vẫn bị chặn. Kiểm tra thêm khả năng đăng nhập sau khi hết thời gian khóa.',
    next: [
      ['Vẫn lỗi · Reopen', 'reopen'],
      ['Đã sửa · Regression', 'regression'],
    ],
  },
  reopen: {
    label: 'Reopen',
    vi: 'Mở lại lỗi',
    question: 'What if the same bug still happens?',
    translated: 'Nếu đúng lỗi cũ vẫn xảy ra thì sao?',
    lines: [
      ['Confirm', 'I’d confirm the build and repeat the steps.', 'Xác nhận bản build rồi thử lại.'],
      ['Evidence', 'I’d add fresh evidence to the original ticket.', 'Thêm bằng chứng mới vào ticket cũ.'],
      [
        'Reopen',
        'I’d reopen it if our workflow allows it and tell the developer.',
        'Mở lại nếu quy trình cho phép và báo dev.',
      ],
    ],
    example:
      'Comment mẫu trên Jira — “Still failing on build 42. I can sign in after five failed attempts. I expected a 15-minute lock. Video attached.”',
    next: [
      ['Dev sửa tiếp', 'fix'],
      ['Xem lại ticket', 'report'],
    ],
  },
  regression: {
    label: 'Regression',
    vi: 'Hồi quy',
    question: 'How would you choose regression tests after this fix?',
    translated: 'Sau bản sửa này bạn chọn ca hồi quy nào?',
    lines: [
      ['Change', 'I’d ask what changed in the login logic.', 'Hỏi phần logic đăng nhập nào đã thay đổi.'],
      [
        'Risk',
        'I’d focus on important flows that use the same logic.',
        'Ưu tiên luồng quan trọng dùng chung logic.',
      ],
      [
        'Check',
        'I’d check normal login, logout and password reset.',
        'Kiểm tra đăng nhập bình thường, đăng xuất và đặt lại mật khẩu.',
      ],
    ],
    example:
      'Quy tắc khóa đã đúng nhưng quên mật khẩu lại lỗi. Xác minh trên bản trước nếu có thể rồi tạo bug riêng nếu đây là lỗi mới. Liên kết với thay đổi liên quan.',
    next: [
      ['Phát hiện lỗi mới', 'report'],
      ['Đạt · Đóng lỗi', 'close'],
    ],
  },
  close: {
    label: 'Close',
    vi: 'Đóng lỗi',
    question: 'When would you close the bug?',
    translated: 'Khi nào bạn đóng bug?',
    lines: [
      ['Verify', 'I’d check that the original issue is resolved.', 'Xác nhận lỗi gốc đã được xử lý.'],
      ['Record', 'I’d add the build number and test result.', 'Ghi số build và kết quả test.'],
      ['Close', 'I’d follow the team’s process to close the bug.', 'Đóng theo quy trình của nhóm.'],
    ],
    example:
      '“Verified on build 42. Login was blocked for 15 minutes after five failed attempts. Retest passed.” Đóng bug không tự động có nghĩa cả story đã hoàn tất.',
    next: [
      ['Tổng kết kiểm thử', 'finish'],
      ['Kể lại từ đầu', 'overview'],
    ],
  },
  agile: {
    label: 'Agile',
    vi: 'Làm việc trong sprint',
    question: 'How would you work as a QA in a Scrum team?',
    translated: 'Bạn sẽ làm QA trong nhóm Scrum thế nào?',
    lines: [
      ['Early', 'I’d ask questions about the story before coding starts.', 'Hỏi rõ yêu cầu từ sớm.'],
      [
        'Together',
        'I’d test small changes and raise blockers with the team.',
        'Kiểm tra từng phần nhỏ và báo vướng mắc cho nhóm.',
      ],
      [
        'Done',
        'I’d check the team’s Definition of Done before calling the work complete.',
        'Đối chiếu tiêu chuẩn hoàn thành chung của nhóm.',
      ],
    ],
    example:
      'AC là quy tắc riêng của story như khóa sau 5 lần sai. Definition of Done là tiêu chuẩn chất lượng chung. Nếu chưa đạt vào cuối sprint, công việc chưa được tính là Done.',
    next: [
      ['Nhận story', 'ticket'],
      ['Báo rủi ro', 'finish'],
    ],
  },
} as const satisfies Record<string, Lesson>
export type Step = keyof typeof lessons
