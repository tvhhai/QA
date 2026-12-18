---
id: thuc-chien
group: foundation
title: Dự án thực chiến Playwright + Java + TestNG
icon: pi pi-sitemap
summary: Tra cứu toàn bộ dự án 03-playwright-thuc-chien - cấu trúc thư mục, vai trò từng file, TestNG, lệnh chạy, xem kết quả và debug, quy trình thêm test case, lỗi hay gặp.
---

## Dự án này là gì? {#thuc-chien-s1}

Thư mục `03-playwright-thuc-chien/` trong repo là một dự án test tự động **bố trí giống dự án thật ở công ty** (cùng kiểu framework M5). Dự án test trang https://testautomationpractice.blogspot.com/.

| Thành phần | Dùng gì | Vai trò |
|---|---|---|
| Ngôn ngữ | Java 21 | Viết code |
| Điều khiển trình duyệt | Playwright 1.65.2 | Mở trang, click, gõ, kiểm tra |
| Chạy và quản lý test | TestNG 7.10.2 | `@Test`, suite, chạy song song, báo cáo |
| Build | Maven | Tải thư viện, biên dịch, chạy `mvn test` |
| Kiểu tổ chức | Page Object Model (POM) một chiều | Tách locator, thao tác trang và test case |

Hai file cần mở đầu tiên:
- `README.md`: lệnh chạy và cấu trúc.
- `BAI-TAP.md`: 19 test case + 5 bài framework, **chỉ có mô tả, không có code**.

Đã có sẵn một test mẫu là `FormSmokeTest` (TC00). Các TC còn lại bạn tự viết.

:::warn Bắt buộc Java 21
Code được build bằng Java 21. Chạy bằng Java 17 sẽ báo `UnsupportedClassVersionError ... class file version 65.0`. Gõ `mvn -v` để xem, dòng `Java version` phải là **21.x**. Xem cách sửa ở mục "Lỗi hay gặp".
:::

## Cấu trúc thư mục {#thuc-chien-s2}

```text
03-playwright-thuc-chien/
├── pom.xml                              thư viện + cấu hình chạy
├── README.md, BAI-TAP.md
├── src/main/java/qa/thucchien/          ===== FRAMEWORK (dùng chung) =====
│   ├── config/ConfigReader.java         đọc cấu hình
│   ├── driver/DriverManager.java        tạo và đóng trình duyệt
│   ├── actions/WebUI.java               lớp bọc Playwright
│   ├── locators/FormLocators.java       chuỗi XPath/CSS
│   ├── pages/BasePage.java, FormPage.java   page object
│   └── utils/Log.java                   ghi log
├── src/main/resources/config.properties cấu hình mặc định
├── src/test/java/qa/thucchien/          ===== TEST =====
│   ├── base/BaseTest.java               mở/đóng trình duyệt quanh mỗi test
│   ├── listeners/TestListener.java      log BẮT ĐẦU / PASS / FAIL / TỔNG KẾT
│   ├── data/                            @DataProvider (đang trống)
│   └── tests/smoke/, tests/regression/  TEST CASE nằm ở đây
└── src/test/resources/
    ├── testng/smoke.xml, regression.xml, all.xml   định nghĩa suite
    └── files/file-one.txt, file-two.txt            file mẫu để upload
```

Vì sao chia `main` và `test`?
- `src/main/java`: **công cụ**, gồm framework, page và locator. Mô tả "trang web có gì, thao tác thế nào".
- `src/test/java`: **kịch bản**, tức các test case. Mô tả "kiểm tra cái gì".

`main` không phải chỗ chỉ chứa cấu hình. Cấu hình thật chỉ có một file là `config.properties`.

## Chiều gọi giữa các tầng {#thuc-chien-s3}

```text
FormSmokeTest  →  FormPage  →  WebUI  →  Playwright (page.locator...)
   (test)          (page)     (bọc)
                     ↓
               FormLocators (chuỗi XPath)
```

Luật: **chỉ gọi từ trên xuống, không gọi ngược, không nhảy tầng.**

| Tầng | Được làm | Không được làm |
|---|---|---|
| Test | Tạo page, gọi thao tác nghiệp vụ, gọi `verify...` | Viết XPath, gọi `page.locator`, `Thread.sleep` |
| Page | Ghép locator, gọi `WebUI`, đặt tên hàm theo nghiệp vụ | Gọi thẳng Playwright, chứa dữ liệu test |
| Locators | Chứa chuỗi XPath/CSS dạng hằng | Chứa logic |
| WebUI | Gọi Playwright, ghi log từng bước | Biết gì về trang cụ thể |

Lợi ích: trang đổi giao diện thì chỉ sửa **một** file locator, hàng chục test dùng nó không phải sửa.

Ví dụ một lệnh đi qua đủ các tầng:

```java
// Test:    form.fillName("Hai Tran");
// Page:    WebUI.fill(FormLocators.NAME, name);            NAME = "#name"
// WebUI:   Log.step("Nhập 'Hai Tran' vào #name"); page().locator("#name").fill("Hai Tran");
// Log in:  14:43:49.340 [main] STEP  Nhập 'Hai Tran' vào #name
```

## Vai trò từng file {#thuc-chien-s4}

### `config.properties` và `ConfigReader`

```properties
base.url=https://testautomationpractice.blogspot.com/
browser=chromium          # chromium | firefox | webkit
headless=true             # false = thấy cửa sổ trình duyệt
timeout.ms=15000          # chờ tối đa mỗi thao tác/assertion
slow.mo.ms=0              # làm chậm mỗi thao tác
trace.on.failure=true     # lưu trace khi fail
```

`ConfigReader` đọc file này. Giá trị truyền bằng `-D` khi chạy sẽ **thắng** giá trị trong file:

```text
config.properties: headless=true
Lệnh:              mvn test -Dheadless=false
ConfigReader.headless()  ->  false
```

### `DriverManager`

- `start()`: tạo Playwright, Browser (theo `browser`, `headless`, `slow.mo.ms`), BrowserContext (cửa sổ 1366x900, timeout mặc định), bật ghi trace, rồi tạo Page.
- `page()`: trả về Page của **luồng hiện tại**.
- `stop(traceFile)`: lưu trace nếu được truyền đường dẫn, rồi đóng hết.

Dùng `ThreadLocal` để mỗi luồng có trình duyệt riêng. Khi chạy song song 3 luồng, có 3 trình duyệt độc lập, test này không bấm nhầm vào trang của test kia.

### `WebUI`

Lớp bọc Playwright. Mỗi hàm ghi một dòng `STEP` rồi mới gọi Playwright.

| Nhóm | Hàm có sẵn |
|---|---|
| Điều hướng | `navigate(url)`, `title()` |
| Thao tác | `click`, `doubleClick`, `fill`, `check`, `selectByValue`, `hover`, `uploadFiles` |
| Đọc | `getText`, `getValue`, `getTexts` (List), `count`, `isChecked` |
| Kiểm tra (tự chờ) | `verifyTitle`, `verifyText`, `verifyContainsText`, `verifyValue`, `verifyChecked`, `verifyVisible`, `verifyCount` |
| Kiểm tra giá trị Java | `verifyEquals(actual, expected, "mô tả")` |

Các hàm `verify...` dùng `assertThat` của Playwright: **tự thử lại tới khi đúng hoặc hết `timeout.ms`**, nên không cần sleep. Thiếu thao tác nào (dialog, tab mới, kéo thả...) thì **thêm vào `WebUI`**. Đó cũng là một phần bài tập.

### `BasePage`, `FormPage`, `FormLocators`

- `BasePage`: việc chung của mọi trang, gồm `openHome()` và `verifyTitle(...)`.
- `FormPage extends BasePage`: page mẫu cho khối Data Entry Form. Các hàm thao tác `return this` để gọi nối tiếp được:

```java
form.fillName("Hai Tran").fillEmail("hai.tran@example.com").chooseGender("Male").tickDay("Sunday");
```

- `FormLocators`: locator có tham số dùng `%s`, page điền giá trị bằng `String.format`:

```text
DAY_BY_LABEL = "//label[normalize-space()='%s']/preceding-sibling::input[@type='checkbox'][1]"
String.format(DAY_BY_LABEL, "Sunday")
-> //label[normalize-space()='Sunday']/preceding-sibling::input[@type='checkbox'][1]
```

### `BaseTest` và `TestListener`

- `BaseTest`: mọi class test `extends BaseTest`.
  - `@BeforeMethod`: gọi `DriverManager.start()`, tức mỗi test có trình duyệt mới, sạch cookie.
  - `@AfterMethod`: nếu test **FAIL** thì chụp ảnh `target/screenshots/<Class>_<method>.png` và lưu trace `target/traces/<Class>_<method>.zip`. Sau đó đóng trình duyệt.
  - `@Listeners(TestListener.class)`: gắn listener cho mọi test, kể cả khi chạy lẻ bằng `-Dtest`.
- `TestListener`: in `BẮT ĐẦU`, `PASS (x ms)`, `FAIL ... -> lý do`, và dòng `TỔNG KẾT 'all': pass=.., fail=.., skip=..`.

### `testng/*.xml` và `pom.xml`

| Suite | Chạy gì | Song song |
|---|---|---|
| `smoke.xml` | test có `groups = {"smoke"}` | không |
| `regression.xml` | test có `groups = {"regression"}` | 3 luồng |
| `all.xml` | mọi test trong `qa.thucchien.tests.*` | 3 luồng |

Trong `pom.xml`, biến `<suite>all</suite>` quyết định file suite mặc định. `mvn test -Dsuite=smoke` đổi thành `smoke.xml`. Vì suite chọn test theo `groups` và package, **test mới tự vào đúng suite**, không phải khai báo thêm.

## TestNG là gì, khác JUnit chỗ nào? {#thuc-chien-s5}

**Playwright bấm nút, còn TestNG quản lý việc chạy test**: hàm nào là test, chạy trước/sau gì, chạy nhóm nào, chạy song song, xuất báo cáo, trả mã lỗi cho Maven/CI.

| | TestNG | JUnit 5 |
|---|---|---|
| Đánh dấu test | `@Test` | `@Test` |
| Trước/sau mỗi test | `@BeforeMethod` / `@AfterMethod` | `@BeforeEach` / `@AfterEach` |
| Trước/sau cả class | `@BeforeClass` / `@AfterClass` | `@BeforeAll` / `@AfterAll` |
| **`assertEquals`** | `(actual, expected)` | `(expected, actual)`: **ngược nhau** |
| Nhiều bộ dữ liệu | `@DataProvider` | `@ParameterizedTest` |
| Nhóm test | `groups = {"smoke"}` | `@Tag("smoke")` |
| Suite | File XML | Cấu hình Maven hoặc `@Suite` |
| Song song | `parallel="methods" thread-count="3"` trong XML | `junit-platform.properties` |
| Test phụ thuộc | `dependsOnMethods` | Không có sẵn |
| Hay gặp ở | Automation UI/API, **framework M5** | Unit test của dev, dự án Spring |

Các thuộc tính `@Test` dùng trong dự án:

```java
@Test(description = "TC08 - BookTable: tổng tiền theo tác giả",   // hiện trong log và báo cáo
      groups = {"regression"},                                    // vào suite regression
      priority = 1,                                               // số nhỏ chạy trước
      dataProvider = "authors", dataProviderClass = BookData.class) // chạy nhiều bộ dữ liệu
```

Không dùng framework test nào cũng chạy được (viết `main`), nhưng phải tự lo: một test lỗi làm dừng cả chương trình, tự mở/đóng trình duyệt, không chọn được test để chạy, không chạy song song, không có báo cáo cho CI, Maven không biết build đỏ hay xanh.

## Lệnh chạy {#thuc-chien-s6}

Mở PowerShell tại thư mục dự án:

```powershell
cd C:\Users\tvhhai\Desktop\WorkSpace\QA\03-playwright-thuc-chien
```

| Việc | Lệnh |
|---|---|
| Kiểm tra Java/Maven | `mvn -v` (Java phải là 21) |
| Chỉ biên dịch | `mvn test-compile` |
| Chạy **tất cả** (song song 3 luồng) | `mvn test` |
| Suite smoke | `mvn test -Dsuite=smoke` |
| Suite regression | `mvn test -Dsuite=regression` |
| Một class | `mvn test -Dtest=FormSmokeTest` |
| Một hàm test | `mvn test "-Dtest=FormSmokeTest#tc00_fillBasicForm"` |
| Thấy trình duyệt, chạy chậm | `mvn test -Dsuite=smoke -Dheadless=false "-Dslow.mo.ms=800"` |
| Đổi trình duyệt | `mvn test -Dbrowser=firefox` (cần cài firefox, xem README) |
| Mạng chậm | `mvn test "-Dtimeout.ms=30000"` |
| Xoá kết quả cũ rồi chạy | `mvn clean test` |

:::tip PowerShell và dấu ngoặc kép
Tham số có `#` hoặc tên khoá có dấu `.` thì bọc cả cụm trong ngoặc kép: `"-Dtest=Class#method"`, `"-Dslow.mo.ms=500"`. Không bọc thì PowerShell cắt sai tham số.
:::

Trong VS Code: cài extension **Test Runner for Java**, mở file test, bấm ▶ cạnh `@Test`. Cách này chạy lẻ từng test, không đi qua file suite.

## Xem kết quả và debug {#thuc-chien-s7}

| Ở đâu | Có gì | Khi nào xem |
|---|---|---|
| Console | `STEP` từng bước, `PASS`/`FAIL`, `TỔNG KẾT` | Luôn luôn |
| `target/surefire-reports/index.html` | Báo cáo HTML của TestNG | Xem tổng thể, lỗi chi tiết |
| `target/surefire-reports/emailable-report.html` | Báo cáo một trang | Gửi người khác |
| `target/screenshots/*.png` | Ảnh toàn trang lúc fail | Test fail |
| `target/traces/*.zip` | Trace Playwright lúc fail | Test fail mà chưa rõ lý do |

**Mở trace**: vào https://trace.playwright.dev rồi kéo file `.zip` vào. Trace được đọc ngay trong trình duyệt, không gửi lên server. Trong trace có: từng bước đã chạy, ảnh DOM trước/sau mỗi bước, console, network, và dòng lỗi.

**Xem trực tiếp khi đang viết test:**

```powershell
mvn test "-Dtest=FormSmokeTest" -Dheadless=false "-Dslow.mo.ms=800"
```

**Playwright Inspector** dừng ở từng bước, có nút sang bước tiếp và tô sáng phần tử đang được thao tác. Hợp để dò locator:

```powershell
$env:PWDEBUG = "1"; mvn test "-Dtest=FormSmokeTest"
```

Xong thì tắt, không thì lần chạy sau vẫn dừng từng bước:

```powershell
Remove-Item Env:PWDEBUG
```

**Thực tế ngoài dự án:**

| Lúc nào | Làm gì |
|---|---|
| Đang viết test mới, dò locator | Bật trình duyệt hoặc Inspector |
| Chạy hằng ngày, chạy trên CI | Headless, không mở trình duyệt |
| Test fail trên CI | Không chạy lại. Đọc theo thứ tự **log, ảnh, trace** |

Chỉ log thường chưa đủ với test giao diện: log cho biết fail ở bước nào, nhưng trace mới cho biết vì sao (popup che, trang chưa tải xong, locator trúng phần tử khác...).

## Quy trình thêm một test case {#thuc-chien-s8}

Lấy ví dụ **TC08 BookTable** trong `BAI-TAP.md`:

1. **Đọc TC**: dữ liệu, các bước, kết quả mong đợi (tổng giá của Mukesh = 3500).
2. **Dò locator** trên trang (F12 hoặc Inspector). Thêm vào `locators/BookTableLocators.java`. Locator theo tác giả dùng `%s`.
3. **Page**: tạo `pages/BookTablePage.java extends BasePage`, thêm hàm nghiệp vụ (đọc giá theo tác giả, cộng tổng) và hàm `verify...`. Chỉ gọi `WebUI`.
4. **Thiếu thao tác** trong `WebUI` thì thêm vào `WebUI` trước.
5. **Test**: tạo `tests/regression/BookTableTest.java extends BaseTest`. Viết hàm `@Test(description = "TC08 - ...", groups = {"regression"})`, trong đó chỉ có page và `verify`.
6. **Chạy riêng**: `mvn test "-Dtest=BookTableTest#tc08..."` tới khi xanh. Lỗi thì đọc log, ảnh, trace.
7. **Chạy cả suite**: `mvn test -Dsuite=regression` để chắc chắn chạy song song vẫn xanh.

Tự kiểm tra trước khi coi là xong:
- File test không có `page.locator`, `Thread.sleep` hay chuỗi XPath.
- Page không gọi `DriverManager.page()` hay Playwright trực tiếp.
- `description` bắt đầu bằng mã TC, có `groups`.
- Đọc log của test lên được như các bước test case thủ công.

## File nào sửa thường xuyên, file nào sửa một lần {#thuc-chien-s9}

| Tần suất | File |
|---|---|
| **Liên tục** (mỗi TC) | `tests/**/*Test.java`, `pages/*Page.java`, `locators/*Locators.java`, `data/*Data.java` |
| **Thỉnh thoảng** | `actions/WebUI.java` (thêm thao tác mới), `testng/*.xml` (suite mới, số luồng), `config.properties` (URL, timeout) |
| **Gần như một lần** | `DriverManager`, `ConfigReader`, `BaseTest`, `TestListener`, `Log`, `BasePage`, `pom.xml` |

Ở dự án thật, nhóm "một lần" thường do trưởng nhóm hoặc người dựng framework giữ. Sửa nhóm này phải qua review vì ảnh hưởng mọi test.

## Lỗi hay gặp {#thuc-chien-s10}

| Lỗi | Nguyên nhân | Cách sửa |
|---|---|---|
| `UnsupportedClassVersionError ... 65.0 ... up to 61.0` | Maven hoặc VS Code đang chạy bằng Java 17 | Tắt hẳn VS Code rồi mở lại. Hoặc gõ trong terminal: `$env:JAVA_HOME="C:\Users\tvhhai\scoop\apps\temurin21-jdk\current"; $env:Path="$env:JAVA_HOME\bin;$env:Path"`, rồi `mvn -v` kiểm tra |
| `TỔNG KẾT 'regression': pass=0, fail=0` | Chưa có test nào `groups = {"regression"}`, hoặc class nằm ngoài package `qa.thucchien.tests` | Thêm `groups`, đặt class đúng thư mục |
| `TimeoutError` ở bước `Mở https://...` | Mạng chậm, trang tải lâu hơn `timeout.ms` | `"-Dtimeout.ms=30000"` |
| `strict mode violation ... resolved to 2 elements` | Locator khớp nhiều phần tử | XPath cụ thể hơn: neo theo khối, theo chữ, theo hàng |
| `Chưa có Page. Test phải kế thừa BaseTest.` | Class test quên `extends BaseTest` | Thêm `extends BaseTest` |
| Test pass khi chạy lẻ, fail khi chạy suite | Dùng biến `static` chung giữa các test chạy song song | Bỏ `static`, mỗi test tự tạo page object |
| Chữ tiếng Việt trong log bị vỡ | Console chưa ở UTF-8 | Dùng terminal của VS Code (đã cấu hình UTF-8) hoặc chạy `chcp 65001` trước |
| `SLF4J: Failed to load class ...` | Cảnh báo của thư viện | Vô hại, bỏ qua |

## Câu hỏi phỏng vấn liên quan {#thuc-chien-s11}

| Câu hỏi | Trả lời ngắn (tiếng Anh) |
|---|---|
| Describe your automation framework. | Java, Playwright and TestNG with a one-way Page Object Model: tests call pages, pages call a WebUI wrapper, locators live in their own classes. Config comes from a properties file and can be overridden with -D. |
| Why a WebUI wrapper? | Every action is logged in one place, and if the Playwright API changes we fix one class instead of every page. |
| How do you run tests in parallel safely? | Each thread gets its own Playwright, browser, context and page through ThreadLocal, and tests share no static state. |
| How do you debug a failure on CI? | I read the log to find the failing step, then the screenshot, then the Playwright trace, which shows the DOM, network and console at each step. |
| Smoke vs regression? | Smoke is a small set of critical checks run first and fast. Regression is the full set that checks nothing old is broken. I separate them with TestNG groups and suite files. |
| Why no Thread.sleep? | A fixed wait is too short on a slow run and wastes time on a fast one. Web-first assertions retry until the condition is true or the timeout ends. |
