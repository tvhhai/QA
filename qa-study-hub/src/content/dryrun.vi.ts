// Bản dịch của dryrun.ts: q = câu hỏi, say[i] dịch đúng câu thứ i, end = câu chốt, words = từ khóa cần thuộc.
export interface Translation {
  q: string
  say: string[]
  end?: string
  words: [string, string][]
}

export const vi: Record<string, Translation> = {
  self: {
    q: 'Bạn giới thiệu về bản thân được không?',
    say: [
      'Tôi tên Hải. Tôi là kỹ sư QA với [..] năm kinh nghiệm.',
      'Tôi làm kiểm thử thủ công: viết test case, báo lỗi, kiểm thử hồi quy.',
      'Tôi đang học tự động hóa với Java và Playwright.',
      'Tôi đã thực hành TestNG, Page Object Model, kiểm thử API và báo cáo Allure.',
      'Tôi làm việc với Jira trong một nhóm Agile.',
    ],
    end: 'Tôi muốn tham gia dự án và phát triển về kiểm thử tự động.',
    words: [['experience', 'kinh nghiệm'], ['bug report', 'báo cáo lỗi'], ['regression testing', 'kiểm thử hồi quy'], ['practiced', 'đã thực hành']],
  },
  ask: {
    q: 'Bạn có câu hỏi nào cho chúng tôi không?',
    say: ['Nhóm đang dùng gì cho tự động hóa và CI?', 'Trong tháng đầu, công việc chính của tôi là gì?'],
    end: 'Cảm ơn anh/chị đã dành thời gian.',
    words: [['main tasks', 'công việc chính'], ['first month', 'tháng đầu tiên']],
  },
  adv: {
    q: 'Playwright có ưu điểm gì khi kiểm thử ứng dụng web?',
    say: [
      'Thứ nhất, Playwright tự chờ, nên test ít bị chập chờn hơn.',
      'Thứ hai, nó hỗ trợ Chromium, Firefox và WebKit với cùng một API.',
      'Thứ ba, mỗi test có thể dùng một browser context mới, nên các test tách biệt và chạy song song được.',
      'Nó còn hỗ trợ kiểm thử API, giả lập mạng và Trace Viewer để gỡ lỗi.',
    ],
    end: 'Vậy Playwright nhanh, ổn định và dễ gỡ lỗi.',
    words: [['advantage', 'ưu điểm'], ['auto-waiting', 'tự động chờ'], ['flaky', 'chập chờn, lúc đậu lúc rớt'], ['isolated', 'tách biệt'], ['in parallel', 'song song'], ['debug', 'gỡ lỗi']],
  },
  visible: {
    q: 'Làm sao kiểm tra một locator có hiển thị trên trang web?',
    say: [
      'Để xác minh, tôi dùng assertThat(locator).isVisible(). Nó tự chờ và thử lại.',
      'locator.isVisible() trả về true hoặc false ngay lập tức. Nó không chờ.',
      'Nếu cần chờ trước, tôi dùng locator.waitFor().',
    ],
    end: 'Vậy khi kiểm tra kết quả, tôi ưu tiên assertThat.',
    words: [['visible', 'hiển thị'], ['verify', 'xác minh'], ['retry', 'thử lại'], ['immediately', 'ngay lập tức'], ['prefer', 'ưu tiên']],
  },
  timeout: {
    q: 'Timeout mặc định cho điều hướng và thao tác là bao nhiêu? Đổi thế nào?',
    say: [
      'Timeout mặc định cho thao tác và điều hướng là 30 giây.',
      'Timeout mặc định cho assertion là 5 giây.',
      'Tôi đổi cho cả page hoặc context bằng setDefaultTimeout và setDefaultNavigationTimeout.',
      'Tôi cũng đổi được cho riêng một bước bằng setTimeout trong options.',
    ],
    end: 'Vậy có hai mức: toàn cục và từng thao tác.',
    words: [['default', 'mặc định'], ['navigation', 'điều hướng (mở trang)'], ['action', 'thao tác (click, fill)'], ['level', 'mức, cấp'], ['per action', 'theo từng thao tác']],
  },
  alert: {
    q: 'Bạn xử lý alert và dialog thế nào?',
    say: [
      'Tôi đăng ký bộ xử lý dialog trước khi bấm nút.',
      'Trong bộ xử lý, tôi gọi accept hoặc dismiss. Với prompt, tôi truyền chữ vào accept.',
      'Nếu không có bộ xử lý, Playwright tự đóng (hủy) dialog.',
      'Trên demoqa, nút cuối mở prompt, nên tôi nhập tên rồi kiểm tra dòng kết quả.',
    ],
    end: 'Điểm mấu chốt: cài bộ xử lý trước, rồi mới bấm.',
    words: [['register', 'đăng ký'], ['handler', 'bộ xử lý'], ['accept', 'đồng ý (OK)'], ['dismiss', 'hủy (Cancel)'], ['automatically', 'tự động']],
  },
  auth: {
    q: 'Bạn xử lý popup xác thực (đăng nhập) thế nào?',
    say: [
      'Đây là xác thực HTTP cơ bản. Nó không phải phần tử HTML, nên không định vị được.',
      'Tôi đặt username và password khi tạo browser context, bằng setHttpCredentials.',
      'Tôi để mật khẩu trong file cấu hình hoặc biến môi trường, không viết trong code.',
    ],
    end: 'Vậy popup sẽ không hiện ra khi chạy test.',
    words: [['authentication', 'xác thực'], ['credentials', 'thông tin đăng nhập'], ['element', 'phần tử'], ['environment variable', 'biến môi trường']],
  },
  download: {
    q: 'Bạn xử lý tải file thế nào?',
    say: [
      'Tôi dùng page.waitForDownload và bấm nút ở bên trong nó.',
      'Sau đó tôi lưu file bằng download.saveAs.',
      'Cuối cùng, tôi kiểm tra file tồn tại và đúng tên.',
      'setAcceptDownloads mặc định đã là true trong context.',
    ],
    end: 'Vậy tôi chờ sự kiện, lưu file, rồi xác minh.',
    words: [['download', 'tải xuống'], ['upload', 'tải lên'], ['save', 'lưu'], ['exists', 'tồn tại'], ['event', 'sự kiện']],
  },
  popup: {
    q: 'Link Policy mở tab mới. Bạn xử lý và kiểm tra tiêu đề thế nào?',
    say: [
      'Tôi dùng page.waitForPopup và bấm link ở bên trong nó.',
      'Nó trả về một đối tượng Page mới.',
      'Sau đó tôi chờ trang tải xong và kiểm tra tiêu đề bằng assertThat hasTitle.',
    ],
    end: 'Xong thì tôi đóng popup và làm tiếp ở trang đầu.',
    words: [['new tab', 'tab mới'], ['return', 'trả về'], ['title', 'tiêu đề'], ['wait for', 'chờ'], ['close', 'đóng']],
  },
  color: {
    q: 'Làm sao lấy chữ của nút "Click me" và kiểm tra nó màu xanh?',
    say: [
      'Tôi lấy chữ bằng textContent hoặc innerText.',
      'Màu là thuộc tính CSS, nên tôi kiểm tra bằng assertThat hasCSS.',
      'Trình duyệt trả màu ở dạng RGB. Tôi xem giá trị thật trong DevTools trước.',
    ],
    end: 'Trên demoqa, màu nền xanh là rgb(13, 110, 253).',
    words: [['property', 'thuộc tính'], ['background', 'nền'], ['format', 'định dạng'], ['real value', 'giá trị thật']],
  },
  placeholder: {
    q: 'Làm sao lấy chữ gợi ý (placeholder) của ô Email?',
    say: ['Placeholder là thuộc tính HTML, nên tôi dùng getAttribute("placeholder").', 'Để xác minh, tôi dùng assertThat hasAttribute.'],
    end: 'Vậy dùng getAttribute để lấy, hasAttribute để kiểm tra.',
    words: [['placeholder', 'chữ mờ gợi ý trong ô'], ['attribute', 'thuộc tính'], ['textbox', 'ô nhập chữ']],
  },
  disabled: {
    q: 'Một ô input bị khóa và có giá trị. Lấy giá trị thế nào?',
    say: [
      'Tôi dùng locator.inputValue. Nó vẫn chạy khi ô bị khóa, vì chỉ đọc.',
      'Tôi xác minh bằng assertThat hasValue và isDisabled.',
      'Tôi không dùng textContent, vì giá trị của input không phải là chữ bên trong nó.',
    ],
    end: 'Vậy inputValue là hàm đúng.',
    words: [['disabled', 'bị khóa, không sửa được'], ['value', 'giá trị'], ['even when', 'ngay cả khi'], ['correct', 'đúng']],
  },
  signup: {
    q: 'Bạn bấm nút "Sign up" thế nào? Có những cách nào?',
    say: [
      'Lựa chọn đầu tiên là getByRole theo tên nút, vì đó là thứ người dùng nhìn thấy.',
      'Cách khác là getByText, CSS hoặc XPath.',
      'Nếu khớp nhiều phần tử, tôi thu hẹp theo vùng cha.',
      'Nếu có gì che nút, ví dụ banner cookie, tôi đóng nó trước.',
      'Force click hoặc click bằng JavaScript là lựa chọn cuối, vì có thể che mất lỗi thật.',
    ],
    end: 'Vậy tôi ưu tiên getByRole.',
    words: [['choice', 'lựa chọn'], ['match', 'khớp'], ['narrow', 'thu hẹp'], ['cover', 'che'], ['hide', 'giấu, che mất']],
  },
  shot: {
    q: 'Chụp màn hình trong Playwright thế nào?',
    say: [
      'Tôi dùng page.screenshot để chụp trang, và setFullPage để chụp cả trang dài.',
      'Tôi dùng locator.screenshot để chụp một phần tử.',
      'Khi test fail, tôi đính ảnh vào báo cáo Allure.',
    ],
    end: 'Ảnh chụp giúp tôi tìm lỗi của test bị fail.',
    words: [['capture', 'chụp'], ['full page', 'cả trang'], ['attach', 'đính kèm'], ['failed', 'bị rớt']],
  },
  methods: {
    q: 'Bạn còn biết hàm dựng sẵn nào khác?',
    say: [
      'Để định vị: getByRole, getByLabel, getByPlaceholder, getByTestId.',
      'Để thao tác: click, fill, check, selectOption, hover, dragTo, setInputFiles.',
      'Để chờ: waitForResponse, waitForURL, waitFor.',
      'Cho trường hợp nâng cao: route để giả lập mạng, storageState để dùng lại đăng nhập, và tracing.',
    ],
    end: 'Khi cần hàm mới, tôi tra tài liệu.',
    words: [['built-in', 'có sẵn'], ['mock', 'giả lập'], ['reuse', 'dùng lại'], ['advanced', 'nâng cao'], ['documentation', 'tài liệu']],
  },
  headless: {
    q: 'Bạn đã dùng chế độ headless chưa?',
    say: [
      'Rồi. Chế độ headless chạy trình duyệt mà không mở cửa sổ.',
      'Nó nhanh hơn và phù hợp cho CI như Jenkins.',
      'Khi gỡ lỗi, tôi dùng chế độ có giao diện để xem từng bước.',
      'Tôi điều khiển bằng một giá trị cấu hình, ví dụ -Dheadless=true.',
    ],
    end: 'Vậy headless cho CI, headed để gỡ lỗi.',
    words: [['headless', 'không hiện cửa sổ'], ['headed', 'có hiện cửa sổ'], ['faster', 'nhanh hơn'], ['steps', 'các bước']],
  },
  auto: {
    q: 'Auto-waiting (tự động chờ) là gì?',
    say: [
      'Trước khi thao tác, Playwright kiểm tra phần tử đã hiển thị, đứng yên, bật được và nhận được sự kiện.',
      'Với fill, nó còn kiểm tra phần tử cho sửa được.',
      'Vì vậy tôi không cần Thread.sleep.',
    ],
    end: 'Tự động chờ giúp test ổn định hơn.',
    words: [['stable', 'đứng yên, ổn định'], ['enabled', 'đang bật, dùng được'], ['editable', 'sửa được'], ['receive events', 'nhận được click/phím']],
  },
  pom: {
    q: 'Page Object Model là gì? Lợi ích là gì?',
    say: [
      'Page Object Model là một mẫu thiết kế.',
      'Mỗi trang là một class. Nó giữ các locator và thao tác của trang đó.',
      'Class test chỉ gọi các hàm này và kiểm tra kết quả.',
      'Lợi ích: dễ bảo trì, tái sử dụng code và test dễ đọc.',
    ],
    end: 'Khi giao diện đổi, tôi chỉ sửa một class trang.',
    words: [['design pattern', 'mẫu thiết kế'], ['maintain', 'bảo trì'], ['reusable', 'dùng lại được'], ['readable', 'dễ đọc'], ['update', 'cập nhật']],
  },
  allure: {
    q: 'Bạn dùng báo cáo gì? Tích hợp Playwright với Allure thế nào?',
    say: [
      'Tôi dùng báo cáo Allure cùng TestNG.',
      'Đầu tiên, tôi thêm dependency allure-testng vào pom.xml.',
      'Thứ hai, tôi thêm AspectJ agent vào plugin surefire để @Step hoạt động.',
      'Rồi tôi thêm @Step và @Description, và đính ảnh chụp khi test fail.',
      'Cuối cùng, tôi chạy mvn test rồi allure serve để mở báo cáo.',
    ],
    end: 'Báo cáo cho thấy đậu, rớt, các bước, ảnh chụp và lịch sử.',
    words: [['integrate', 'tích hợp'], ['dependency', 'thư viện phụ thuộc'], ['report', 'báo cáo'], ['history', 'lịch sử']],
  },
  data: {
    q: 'Bạn lưu dữ liệu test ở đâu? Đọc file JSON thế nào?',
    say: [
      'Tôi lưu dữ liệu test trong file JSON ở src/test/resources.',
      'Tôi đọc bằng thư viện Jackson, dùng ObjectMapper.',
      'Tôi có thể ánh xạ dữ liệu thành Map, JsonNode hoặc đối tượng Java.',
      'Cách này tách dữ liệu test khỏi code test.',
    ],
    end: 'Vậy đổi dữ liệu mà không phải sửa code.',
    words: [['test data', 'dữ liệu kiểm thử'], ['library', 'thư viện'], ['map', 'ánh xạ, chuyển thành'], ['separate', 'tách riêng']],
  },
  exception: {
    q: 'Làm việc với file thì bạn xử lý ngoại lệ thế nào?',
    say: [
      'Tôi dùng try-catch và bắt IOException.',
      'Tôi dùng try-with-resources để file tự đóng.',
      'Tôi ghi log rõ ràng kèm đường dẫn file, rồi ném lỗi tiếp.',
      'Tôi không nuốt lỗi, vì test nên fail sớm.',
    ],
    end: 'Nhờ vậy nhóm tìm ra vấn đề nhanh.',
    words: [['exception', 'ngoại lệ (lỗi)'], ['path', 'đường dẫn'], ['throw', 'ném lỗi'], ['ignore', 'bỏ qua'], ['fail fast', 'báo lỗi ngay']],
  },
  testng: {
    q: 'Bạn biết gì về TestNG?',
    say: [
      'TestNG là framework kiểm thử cho Java.',
      'Các annotation hay dùng là @BeforeSuite, @BeforeClass, @BeforeMethod, @Test, @AfterMethod và @AfterClass.',
      'Nó hỗ trợ @DataProvider cho nhiều bộ dữ liệu, group, priority và chạy song song trong testng.xml.',
    ],
    end: 'Tôi dùng nó để tổ chức và chạy test case.',
    words: [['common', 'thông dụng'], ['data sets', 'bộ dữ liệu'], ['priority', 'độ ưu tiên'], ['organize', 'tổ chức']],
  },
  verify: {
    q: 'Verify và assert khác nhau thế nào? Cho ví dụ.',
    say: [
      'Assert là kiểm tra cứng. Fail thì test dừng.',
      'Verify là kiểm tra mềm. Fail thì test vẫn chạy tiếp, lỗi được báo ở cuối.',
      'Ví dụ, tôi assert đăng nhập thành công, vì các bước sau cần nó.',
      'Tôi verify nhiều nhãn trên trang, để một lần chạy thấy hết nhãn sai.',
    ],
    end: 'Trong TestNG, verify là SoftAssert và gọi assertAll ở cuối.',
    words: [['difference', 'sự khác nhau'], ['hard / soft check', 'kiểm tra cứng / mềm'], ['continue', 'tiếp tục'], ['label', 'nhãn']],
  },
  env: {
    q: 'Bạn quản lý tự động hóa trên nhiều môi trường thế nào?',
    say: [
      'Tôi giữ một file cấu hình cho mỗi môi trường, ví dụ dev, staging và UAT.',
      'Mỗi file có URL và thông tin tài khoản.',
      'Tôi chọn môi trường bằng tham số Maven, như -Denv=staging.',
      'Code test giữ nguyên. Chỉ cấu hình thay đổi.',
      'Mật khẩu được lưu dạng secret trên CI.',
    ],
    end: 'Vậy một bộ test chạy được trên nhiều môi trường.',
    words: [['environment', 'môi trường'], ['config', 'cấu hình'], ['parameter', 'tham số'], ['secret', 'thông tin bí mật'], ['test suite', 'bộ test']],
  },
  jenkins: {
    q: 'Bạn biết Jenkins không? Trong kiểm thử nó dùng làm gì?',
    say: [
      'Jenkins là công cụ CI. Nó chạy các job tự động.',
      'Trong kiểm thử, nó kéo code từ Git, chạy test tự động bằng Maven, và xuất báo cáo Allure.',
      'Job có thể chạy theo lịch, ví dụ mỗi đêm, hoặc sau mỗi commit hay lần deploy.',
    ],
    end: 'Tôi biết ở mức cơ bản và muốn thực hành thêm.',
    words: [['schedule', 'lịch chạy'], ['pull', 'kéo về'], ['publish', 'xuất bản, đăng'], ['deployment', 'triển khai'], ['basic knowledge', 'kiến thức cơ bản']],
  },
  flk: {
    q: 'Bạn xử lý test chập chờn (flaky) trong Playwright thế nào?',
    say: [
      'Flaky test là test lúc đậu lúc rớt dù code không đổi.',
      'Đầu tiên, tôi tìm nguyên nhân gốc bằng log, ảnh chụp và Trace Viewer.',
      'Rồi tôi kiểm tra môi trường và mạng.',
      'Tôi chờ đúng điều kiện và dùng tự động chờ. Tôi không dùng Thread.sleep.',
      'Tôi dùng locator ổn định và làm cho mỗi test độc lập.',
      'Tôi chuẩn bị dữ liệu trước test và dọn sau test.',
    ],
    end: 'Chạy lại (retry) giúp tạm thời, nhưng không sửa được nguyên nhân gốc.',
    words: [['root cause', 'nguyên nhân gốc'], ['sometimes', 'thỉnh thoảng'], ['condition', 'điều kiện'], ['independent', 'độc lập'], ['clean', 'dọn dẹp']],
  },
  choose: {
    q: 'Bạn chọn test case nào để tự động, cái nào làm tay?',
    say: [
      'Tôi tự động hóa các test chạy thường xuyên, như smoke và hồi quy.',
      'Tôi cũng chọn luồng nghiệp vụ quan trọng, tính năng ổn định, và test có nhiều bộ dữ liệu.',
      'Tôi làm tay với tính năng mới còn đổi nhiều, kiểm tra giao diện và tính dễ dùng, kiểm thử khám phá và test chỉ chạy một lần.',
    ],
    end: 'Tôi cân nhắc giá trị mang lại và chi phí bảo trì.',
    words: [['business flow', 'luồng nghiệp vụ'], ['feature', 'tính năng'], ['usability', 'tính dễ dùng'], ['exploratory', 'kiểm thử khám phá'], ['cost', 'chi phí']],
  },
  ai: {
    q: 'Bạn đã dùng AI hỗ trợ kiểm thử tay và tự động thế nào?',
    say: [
      'Ở kiểm thử tay, tôi dùng AI gợi ý test case và trường hợp biên từ yêu cầu, và viết báo cáo lỗi rõ ràng.',
      'Ở tự động hóa, tôi dùng AI giải thích lỗi, review code và gợi ý locator.',
      'Tôi luôn tự xem lại và tự chạy kết quả.',
      'Tôi không đưa dữ liệu riêng của dự án vào công cụ AI.',
    ],
    end: 'AI tiết kiệm thời gian, nhưng tôi chịu trách nhiệm chất lượng.',
    words: [['suggest', 'gợi ý'], ['edge case', 'trường hợp biên'], ['requirements', 'yêu cầu'], ['responsible', 'chịu trách nhiệm']],
  },
  validate: {
    q: 'Kiểm thử API thì bạn kiểm tra những gì?',
    say: [
      'Thứ nhất, mã trạng thái, ví dụ 200, 201, 400, 401 hoặc 404.',
      'Thứ hai, nội dung trả về: giá trị, kiểu dữ liệu và trường bắt buộc.',
      'Thứ ba, schema, header và thời gian phản hồi.',
      'Tôi cũng test trường hợp sai, như đầu vào sai hoặc không có quyền.',
    ],
    end: 'Khi cần, tôi kiểm tra thêm dữ liệu đã được lưu đúng.',
    words: [['status code', 'mã trạng thái'], ['response body', 'nội dung trả về'], ['required field', 'trường bắt buộc'], ['negative case', 'trường hợp sai'], ['permission', 'quyền']],
  },
  getapi: {
    q: 'Có API lấy thông tin một study. Xử lý trong Playwright thế nào?',
    say: [
      'Tôi dùng APIRequestContext của Playwright.',
      'Tôi đặt base URL và token trong header.',
      'Tôi gửi request GET kèm ID của study.',
      'Rồi tôi kiểm tra mã 200, đọc JSON và xác minh các trường.',
    ],
    end: 'Tôi cũng test ID sai, và mong đợi 404.',
    words: [['send', 'gửi'], ['request', 'yêu cầu gửi đi'], ['field', 'trường dữ liệu'], ['expect', 'mong đợi']],
  },
  ticket: {
    q: 'Được giao ticket mới thì bạn làm những bước nào?',
    say: [
      'Đầu tiên, tôi đọc ticket, tiêu chí nghiệm thu và thiết kế.',
      'Thứ hai, tôi hỏi nếu có gì chưa rõ.',
      'Thứ ba, tôi viết test case và chuẩn bị dữ liệu.',
      'Khi build sẵn sàng, tôi test và log bug trên Jira.',
      'Sau khi sửa, tôi test lại và test hồi quy các vùng liên quan.',
    ],
    end: 'Cuối cùng, tôi cập nhật trạng thái ticket và ghi kết quả test.',
    words: [['assigned', 'được giao'], ['acceptance criteria', 'tiêu chí nghiệm thu'], ['clear', 'rõ ràng'], ['retest', 'test lại'], ['related areas', 'phần liên quan']],
  },
  jira: {
    q: 'Bạn làm việc với Jira thế nào?',
    say: [
      'Tôi dùng Jira để quản lý story, task và bug.',
      'Quy trình thường là: Chờ làm, Đang làm, Review code, Sẵn sàng test, Đang test, Xong.',
      'Khi thấy bug, tôi tạo ticket bug và liên kết với story.',
      'Nếu sửa chưa được, tôi mở lại ticket kèm ghi chú rõ ràng.',
      'Tôi dùng bộ lọc và board để theo dõi công việc.',
    ],
    end: 'Jira giúp cả nhóm nắm cùng một thông tin.',
    words: [['manage', 'quản lý'], ['workflow', 'quy trình trạng thái'], ['reopen', 'mở lại'], ['link', 'liên kết'], ['track', 'theo dõi']],
  },
  agile: {
    q: 'Bạn biết mô hình Agile không? QA làm gì trong Scrum?',
    say: [
      'Trong Scrum, chúng tôi làm theo sprint, thường là hai tuần.',
      'Có họp lập kế hoạch, họp hằng ngày, họp review và họp cải tiến.',
      'Khi lập kế hoạch, tôi ước lượng công test và kiểm tra tiêu chí nghiệm thu.',
      'Trong họp hằng ngày, tôi nói hôm qua làm gì, hôm nay làm gì, và đang vướng gì.',
      'Trong sprint, tôi test mỗi story ngay khi nó sẵn sàng.',
    ],
    end: 'QA tham gia từ đầu, không chỉ ở cuối.',
    words: [['estimate', 'ước lượng'], ['blocker', 'việc đang chặn'], ['retrospective', 'họp rút kinh nghiệm'], ['as soon as', 'ngay khi']],
  },
  bug: {
    q: 'Báo cáo bug gồm những thông tin gì?',
    say: [
      'Tiêu đề rõ ràng.',
      'Môi trường: phiên bản build, trình duyệt và thiết bị.',
      'Điều kiện trước và các bước tái hiện.',
      'Kết quả thực tế và kết quả mong đợi.',
      'Mức nghiêm trọng và độ ưu tiên.',
      'Bằng chứng: ảnh chụp, video hoặc log.',
    ],
    end: 'Báo cáo tốt giúp dev tái hiện lỗi nhanh.',
    words: [['precondition', 'điều kiện trước'], ['reproduce', 'tái hiện'], ['actual / expected', 'thực tế / mong đợi'], ['severity', 'mức nghiêm trọng'], ['evidence', 'bằng chứng']],
  },
  regbug: {
    q: 'Đang test hồi quy không kịch bản mà thấy bug thì bạn làm gì?',
    say: [
      'Đầu tiên, tôi tái hiện bug và thu thập bằng chứng.',
      'Rồi tôi kiểm tra bug đã được báo chưa.',
      'Tôi thử trên bản cũ để biết có phải lỗi mới phát sinh không.',
      'Tôi log lên Jira kèm mức nghiêm trọng và độ ưu tiên.',
      'Nếu nghiêm trọng, tôi báo ngay cho team lead và dev.',
      'Sau khi sửa, tôi test lại và thêm test case vào bộ hồi quy.',
    ],
    end: 'Tôi vẫn báo dù nó không nằm trong test case của mình.',
    words: [['informal', 'không theo kịch bản'], ['collect', 'thu thập'], ['already reported', 'đã được báo'], ['serious', 'nghiêm trọng'], ['at once', 'ngay lập tức']],
  },
  regression: {
    q: 'Kiểm thử hồi quy là gì? Khác test lại và smoke thế nào?',
    say: [
      'Hồi quy kiểm tra các tính năng cũ vẫn chạy sau khi thay đổi.',
      'Test lại kiểm tra bug đã sửa thật chưa.',
      'Smoke là kiểm tra nhanh chức năng chính của bản build mới.',
      'Test không chính thức (ad-hoc) không có test case viết sẵn. Tôi dùng kinh nghiệm.',
    ],
    end: 'Test hồi quy rất hợp để tự động hóa.',
    words: [['still work', 'vẫn chạy'], ['really', 'thật sự'], ['quick check', 'kiểm tra nhanh'], ['candidate', 'ứng viên, cái phù hợp']],
  },
  figma: {
    q: 'Bạn biết Figma không? Thiết kế mâu thuẫn với ticket thì sao?',
    say: [
      'Có. Figma là công cụ thiết kế. Tôi dùng để kiểm tra bố cục, chữ, màu và luồng.',
      'Nếu thiết kế khác ticket, tôi không tự đoán.',
      'Tôi chụp màn hình và hỏi BA hoặc PO cái nào đúng.',
      'Rồi tôi nhờ họ cập nhật ticket hoặc thiết kế, và tôi cập nhật test case.',
    ],
    end: 'Cả nhóm nên thống nhất một nguồn đúng duy nhất.',
    words: [['conflict', 'mâu thuẫn'], ['layout', 'bố cục'], ['guess', 'đoán'], ['agree', 'thống nhất'], ['source of truth', 'nguồn chuẩn']],
  },
  design: {
    q: 'Bạn dùng kỹ thuật thiết kế test nào?',
    say: [
      'Phân vùng tương đương: chia đầu vào thành nhóm, test một giá trị mỗi nhóm.',
      'Phân tích giá trị biên: với 1 đến 100, tôi test 0, 1, 2, 99, 100 và 101.',
      'Bảng quyết định: cho các tổ hợp điều kiện.',
      'Chuyển trạng thái: cho việc đổi trạng thái.',
    ],
    end: 'Chúng cho độ phủ tốt với ít test case hơn.',
    words: [['equivalence', 'tương đương'], ['boundary', 'biên'], ['combination', 'tổ hợp'], ['coverage', 'độ phủ'], ['fewer', 'ít hơn']],
  },
  severity: {
    q: 'Severity và priority khác nhau thế nào?',
    say: [
      'Severity là bug ảnh hưởng hệ thống nặng tới đâu.',
      'Priority là cần sửa gấp tới đâu.',
      'Ví dụ, sai logo công ty thì severity thấp nhưng priority cao.',
    ],
    end: 'QA thường đặt severity. PO thường quyết priority.',
    words: [['badly', 'nặng'], ['affect', 'ảnh hưởng'], ['soon', 'sớm, gấp'], ['decide', 'quyết định']],
  },
  trello: {
    q: 'Trên trello.com, viết XPath động cho các mục header: Features, Solutions, Plans...',
    say: [
      'Tôi viết một XPath có tham số là tên menu.',
      'Pricing là link còn lại là button, nên tôi nhận cả hai loại thẻ.',
      'Tôi dùng normalize-space để bỏ qua khoảng trắng thừa.',
      'Nó tìm ra hai phần tử, cho menu máy tính và điện thoại, nên tôi lấy cái đang hiển thị.',
    ],
    end: 'Chỉ một hàm mà định vị được mọi mục header.',
    words: [['dynamic', 'động (truyền tham số)'], ['accept', 'chấp nhận'], ['ignore', 'bỏ qua'], ['extra spaces', 'khoảng trắng thừa'], ['tag', 'thẻ HTML']],
  },
  xp: {
    q: 'Bạn viết XPath động thế nào?',
    say: [
      'Tôi tránh XPath tuyệt đối và đường dẫn đánh số dài.',
      'Tôi dùng thuộc tính ổn định như id, name hoặc data-testid.',
      'Tôi dùng các hàm như contains, starts-with và normalize-space.',
      'Tôi dùng trục như following-sibling và ancestor để tìm phần tử liên quan.',
    ],
    end: 'Trong Playwright, tôi ưu tiên getByRole trước, rồi mới CSS hoặc XPath.',
    words: [['avoid', 'tránh'], ['absolute', 'tuyệt đối'], ['stable', 'ổn định'], ['axes', 'trục XPath'], ['related', 'liên quan']],
  },
}
