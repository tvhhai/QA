# Playwright Java · Dự án thực chiến

Dự án test tự động cho https://testautomationpractice.blogspot.com/, bố trí giống một dự án thật (cùng kiểu với framework công ty ở M5): **Java 21 + Playwright + TestNG**, Page Object Model một chiều, chạy song song, ảnh và trace khi fail.

- Đề bài: [BAI-TAP.md](BAI-TAP.md) (19 test case + 5 bài framework, chỉ có mô tả, không có code).
- Test mẫu duy nhất: `tests/smoke/FormSmokeTest.java` (TC00). Đọc nó trước khi làm.

## Cấu trúc dự án

```
03-playwright-thuc-chien/
├── pom.xml                         thư viện + cấu hình chạy (suite mặc định: all)
├── src/main/java/qa/thucchien/     ===== FRAMEWORK =====
│   ├── config/ConfigReader         đọc config.properties, cho ghi đè bằng -D
│   ├── driver/DriverManager        tạo/đóng Playwright, Browser, Context, Page (ThreadLocal)
│   ├── actions/WebUI               lớp bọc Playwright: click, fill, verify... ghi log + step Allure
│   ├── locators/FormLocators, HomeLocators   chuỗi XPath/CSS (kiểu chính)
│   ├── locators/RoleLocators       BẢN THAM KHẢO: lấy theo vai trò (getByRole...)
│   ├── pages/BasePage, FormPage, HomePage    page object: thao tác nghiệp vụ + verify (@Step)
│   ├── pages/RoleFormPage          BẢN THAM KHẢO: page dùng RoleLocators
│   └── utils/Log                   log có giờ + tên luồng
├── src/main/resources/config.properties
├── src/test/java/qa/thucchien/     ===== TEST =====
│   ├── base/BaseTest               @BeforeMethod mở trình duyệt, @AfterMethod chụp ảnh/trace nếu fail
│   ├── listeners/TestListener      log BẮT ĐẦU / PASS / FAIL / TỔNG KẾT
│   ├── data/                       (trống) đặt @DataProvider ở đây
│   └── tests/smoke (FormSmokeTest, HomeSmokeTest, RoleSmokeTest), tests/regression
└── src/test/resources/
    ├── testng/smoke.xml, regression.xml, all.xml
    └── files/file-one.txt, file-two.txt     file mẫu để upload
```

Chiều gọi chỉ đi **một chiều**:

```
tests  →  pages  →  WebUI  →  Playwright
             ↘ locators (chuỗi)
```

## Lệnh chạy

Mở terminal (PowerShell) tại thư mục dự án:

```powershell
cd C:\Users\tvhhai\Desktop\WorkSpace\QA\03-playwright-thuc-chien
```

| Việc cần làm | Lệnh |
|---|---|
| Chỉ biên dịch, xem có lỗi cú pháp không | `mvn test-compile` |
| Chạy **tất cả** test (song song 3 luồng) | `mvn test` |
| Chạy suite **smoke** | `mvn test -Dsuite=smoke` |
| Chạy suite **regression** | `mvn test -Dsuite=regression` |
| Chạy **một class** | `mvn test -Dtest=FormSmokeTest` |
| Chạy **một hàm test** | `mvn test "-Dtest=FormSmokeTest#tc00_fillBasicForm"` |
| **Xem trình duyệt** chạy, chậm lại cho dễ nhìn | `mvn test -Dsuite=smoke -Dheadless=false "-Dslow.mo.ms=500"` |
| Đổi trình duyệt | `mvn test -Dbrowser=firefox` (cần cài firefox của Playwright, xem dưới) |
| Tăng thời gian chờ (mạng chậm) | `mvn test "-Dtimeout.ms=30000"` |
| Xoá kết quả cũ rồi chạy | `mvn clean test` |

Lưu ý PowerShell: tham số có dấu `#` hoặc dấu `.` trong tên khoá thì **bọc cả cụm trong ngoặc kép**, ví dụ `"-Dtest=Class#method"`, `"-Dslow.mo.ms=500"`.

Chạy trong VS Code: cài extension **Test Runner for Java**, mở file test, bấm nút ▶ cạnh `@Test`. Cách này chạy lẻ từng test, không dùng file suite.

## Xem kết quả

| Ở đâu | Có gì |
|---|---|
| Console | Log từng bước: `STEP Nhập 'Hai Tran' vào #name`, `PASS ...`, `FAIL ...`, dòng `TỔNG KẾT` |
| `target/surefire-reports/index.html` | Báo cáo HTML của TestNG (mở bằng trình duyệt) |
| `target/surefire-reports/emailable-report.html` | Báo cáo gọn một trang |
| `target/screenshots/<Class>_<method>.png` | Ảnh toàn trang lúc test **fail** |
| `target/traces/<Class>_<method>.zip` | Trace Playwright lúc test **fail** |
| `target/allure-results/` | Dữ liệu thô cho báo cáo Allure (JSON). Không mở trực tiếp |

Mở trace: vào https://trace.playwright.dev rồi kéo file `.zip` vào. Trace được đọc ngay trong trình duyệt của bạn, không gửi lên server. Trace cho xem lại từng bước, ảnh DOM trước/sau mỗi thao tác, console và network.

## Báo cáo Allure

Allure là báo cáo HTML đẹp, framework công ty ở M5 cũng dùng. Mỗi lần `mvn test` sẽ tự ghi dữ liệu vào `target/allure-results/`. Sau đó sinh báo cáo:

| Việc | Lệnh |
|---|---|
| Sinh báo cáo **và mở luôn** trình duyệt | `mvn allure:serve` (Ctrl+C để tắt) |
| Chỉ sinh ra thư mục HTML | `mvn allure:report` → `target/site/allure-maven-plugin/index.html` |

Lần đầu chạy, Maven sẽ tải công cụ Allure về (mất vài phút). File `index.html` **không mở bằng double click được** (trình duyệt chặn đọc file cục bộ), phải dùng `allure:serve`.

Trong báo cáo có:
- **Suites**: cây suite → class → test, màu xanh/đỏ.
- **Execution** của từng test: các bước `@Step` của page (ví dụ "Nhập tên: Hai Tran"), bên trong là bước của WebUI. Bước lỗi hiện đỏ.
- **Tear down** của test fail: đính kèm **ảnh lúc fail** và **trace** (tải về rồi mở ở trace.playwright.dev).
- **Environment** ở trang Overview: trình duyệt, headless, URL, phiên bản Java.

Báo cáo chỉ gồm dữ liệu của các lần chạy còn trong `target/allure-results/`. Dùng `mvn clean test` để chỉ giữ lần chạy mới nhất.

## Hai cách lấy phần tử: XPath và vai trò (role)

Dự án dùng **XPath làm chính** (giống framework M5). Bản tham khảo lấy theo vai trò để học song song, cùng làm TC00 và TC01:

| | XPath (chính) | Vai trò (tham khảo) |
|---|---|---|
| Locator | `locators/FormLocators`, `HomeLocators` (hằng String) | `locators/RoleLocators` (hàm trả về `Locator`) |
| Page | `FormPage`, `HomePage` | `RoleFormPage` |
| Test | `FormSmokeTest`, `HomeSmokeTest` | `RoleSmokeTest` |
| Chạy | `mvn test -Dtest=FormSmokeTest` | `mvn test -Dtest=RoleSmokeTest` |

Chạy cả hai rồi so log: cùng các bước, chỉ khác dòng locator.

## Cấu hình

`src/main/resources/config.properties`:

| Khoá | Mặc định | Ý nghĩa |
|---|---|---|
| `base.url` | trang testautomationpractice | Trang chủ, `BasePage.openHome()` mở trang này |
| `browser` | `chromium` | `chromium`, `firefox` hoặc `webkit` |
| `headless` | `true` | `false` để thấy cửa sổ trình duyệt |
| `timeout.ms` | `15000` | Thời gian chờ tối đa mỗi thao tác/assertion |
| `slow.mo.ms` | `0` | Làm chậm mỗi thao tác |
| `trace.on.failure` | `true` | Lưu trace khi fail |

Mọi khoá đều ghi đè được bằng `-Dkhoá=giá_trị` khi chạy.

## Cài thêm trình duyệt (khi cần firefox/webkit)

Chromium đã có sẵn trên máy. Firefox và WebKit cần tải về một lần:

```powershell
mvn exec:java -e "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install firefox webkit" "-Dexec.classpathScope=test"
```

## Thêm một test case mới (quy trình)

1. Thêm locator vào `locators/XxxLocators.java` (tạo file mới nếu là khối trang mới).
2. Thêm thao tác + `verify...` vào `pages/XxxPage.java` (kế thừa `BasePage`, chỉ gọi `WebUI`).
3. Thiếu thao tác Playwright nào thì thêm vào `WebUI` trước.
4. Viết hàm `@Test(description = "TCxx - ...", groups = {"regression"})` trong `tests/regression/...`, class kế thừa `BaseTest`.
5. Chạy riêng test đó: `mvn test "-Dtest=TenClass#tenHam"`, xanh rồi mới chạy cả suite.

## Lỗi hay gặp

| Lỗi | Nguyên nhân, cách sửa |
|---|---|
| `UnsupportedClassVersionError ... 65.0` | Đang chạy bằng Java 17. Dự án cần Java 21 (xem `.vscode/settings.json` ở thư mục gốc repo) |
| `TỔNG KẾT 'regression': pass=0, fail=0` | Chưa có test nào khai báo `groups = {"regression"}`, hoặc class test không nằm trong package `qa.thucchien.tests...` |
| `TimeoutError` ở bước `Mở https://...` | Mạng chậm, tăng `-Dtimeout.ms=30000` |
| `strict mode violation: ... resolved to 2 elements` | Locator khớp nhiều phần tử, viết XPath cụ thể hơn (neo theo khối hoặc theo chữ) |
| Dòng `SLF4J: Failed to load class ...` | Cảnh báo vô hại của thư viện, bỏ qua |
