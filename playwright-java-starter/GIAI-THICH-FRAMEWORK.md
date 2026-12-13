# Giải thích framework mini trong `playwright-java-starter`

Đọc file này **sau** khi đã làm Bài 1–7 trong `01-lam-quen`. Mục tiêu: hiểu mỗi mảnh của framework **giải quyết vấn đề nào** mà `01-lam-quen` đang gặp.

## Bức tranh tổng thể

```
TodoMvcTest (test)            <- chỉ nói "làm gì": todo.add("A"); assertThat(...)
      |  gọi
      v
TodoPage (Page Object)        <- biết "tìm ở đâu": selector, các thao tác trên trang
      |  dùng page do
      v
BaseUiTest (lớp nền)          <- lo "môi trường": mở trình duyệt, tab riêng, lưu bằng chứng khi lỗi
      |
      v
Playwright + JUnit + Maven    <- công cụ có sẵn
```

Ba tầng, mỗi tầng một trách nhiệm. Test ở trên cùng ngắn và dễ đọc như văn xuôi.

---

## 1. Lớp nền: `base/BaseUiTest.java`

**Vấn đề ở `01-lam-quen`:** Bài 3, 4, 6 mỗi file đều chép lại đoạn mở/đóng trình duyệt. Muốn đổi cách mở (cỡ cửa sổ, ngôn ngữ...) phải sửa nhiều file.

**Cách giải quyết:** gom vào một class `abstract`, các test chỉ việc `extends BaseUiTest` (kế thừa) là có sẵn `page` để dùng.

Các quyết định thiết kế trong đó và lý do:

| Quyết định | Vì sao |
|---|---|
| `@BeforeAll` mở **một trình duyệt cho cả class** | Mở trình duyệt chậm (vài giây). Mở một lần rồi dùng chung cho cả class thì nhanh hơn nhiều. |
| `@BeforeEach` tạo **một BrowserContext mới cho mỗi test** | Context là "hồ sơ trình duyệt riêng" (cookie, localStorage tách biệt). Tạo context rất nhanh và giúp **mỗi test độc lập**, test này không để rác cho test kia. Đây là cách cân bằng giữa tốc độ và độ sạch. |
| `setViewportSize(1280, 720)`, `setLocale("vi-VN")` | Cố định cỡ màn hình và ngôn ngữ để kết quả **giống nhau trên mọi máy** (tránh "máy tôi chạy được"). |
| `BASE_URL = System.getProperty("baseUrl", "...")` | Địa chỉ ứng dụng lấy từ tham số: cùng một bộ test, đổi `-DbaseUrl=...` là chạy trên môi trường khác (dev, staging) mà không sửa code. |
| `headed` đọc từ tham số | Giống `-Dheaded=true` bạn đã dùng. |
| Luôn **ghi trace** | Cần trace để điều tra, nhưng không muốn lưu hàng trăm file khi test đều đạt. |
| `FailureFlag` + `TestExecutionExceptionHandler` | JUnit gọi đoạn này khi test **ném lỗi**; nó chỉ bật cờ `failed` rồi ném lỗi tiếp. Nhờ đó `@AfterEach` biết test vừa rồi có hỏng không. |
| `@AfterEach`: nếu `failed` thì chụp ảnh + lưu `trace.zip` vào `target/playwright/` | **Chỉ giữ bằng chứng khi test lỗi.** Đây chính là phần "improvement" mà `HUONG-DAN.md` nhắc ở Bài 3 và 4. |
| `finally { context.close(); }` | Dù có lỗi hay không, luôn đóng context để không rò rỉ tài nguyên. |

**Đọc thử:** mở file, tìm đúng 4 chỗ: `@BeforeAll`, `@BeforeEach`, `@AfterEach`, `FailureFlag`. Đó là toàn bộ "vòng đời".

---

## 2. Page Object: `pages/TodoPage.java`

**Vấn đề ở `01-lam-quen`:** locator `page.getByTestId("todo-item")` xuất hiện **lặp lại ở hàng chục chỗ**. Nếu dev đổi `data-testid`, bạn sửa cả chục chỗ, sót một chỗ là test đỏ vô cớ.

**Cách giải quyết:** gom mọi thứ liên quan đến **một trang** vào một class.

Class này có ba nhóm hàm:

| Nhóm | Ví dụ | Ghi chú |
|---|---|---|
| Locator | `newTodoInput()`, `items()`, `counter()` | Trả về `Locator`, **không kiểm tra gì**. Test tự dùng với `assertThat`. |
| Hành động | `add(text)`, `complete(text)`, `delete(text)`, `filter(name)` | Làm việc như người dùng, có tên dễ hiểu. |
| Mở trang | `open()` | Mở và chờ ô nhập xuất hiện để biết trang đã sẵn sàng. |

Hai chi tiết đáng chú ý:

1. **Hàm hành động `return this;`**. Nhờ vậy viết nối tiếp được: `todo.add("A").add("B");`. Đọc như một câu.
2. **Assertion không nằm trong Page Object**, chỉ nằm trong test. Lý do: Page Object trả lời "có gì trên trang và làm gì được", còn test mới quyết định "kết quả đúng là gì". Trộn hai thứ lại thì khó dùng lại cho nhiều test.

So sánh trực tiếp cho thấy lợi ích:

| `01-lam-quen` (không Page Object) | `starter` (có Page Object) |
|---|---|
| `page.getByPlaceholder("What needs to be done?").fill("A"); ...press("Enter");` | `todo.add("A");` |
| `page.getByTestId("todo-item").filter(...setHasText("A")).getByRole(CHECKBOX).check();` | `todo.complete("A");` |

---

## 3. Test: `tests/TodoMvcTest.java`

Đây là nơi mọi thứ ráp lại. Các điểm cần để ý:

- **`extends BaseUiTest`**: có sẵn `page`, `BASE_URL`, trace.
- **`@BeforeEach openApp()`**: tạo `TodoPage` và mở trang trước mỗi test (một dòng thay cho đoạn mở trang lặp).
- **`@Tag("smoke")`**: gắn nhãn nhóm. Chạy riêng nhóm này bằng `mvn test -Dgroups=smoke`. Dùng để có một bộ **test nhanh, quan trọng nhất** chạy trước mỗi lần release, còn bộ đầy đủ chạy chậm hơn (regression).
- **`@DisplayName("...")`**: tên hiển thị bằng tiếng Việt trong báo cáo, dễ đọc hơn tên hàm.
- **`@ParameterizedTest` + `@ValueSource(strings = {...})`**: **một hàm test chạy với nhiều dữ liệu**. Ví dụ danh sách ký tự đặc biệt chỉ cần viết một test thay vì bảy. Đây cũng là bước giảm lặp mà bạn sẽ dùng nhiều.
- **Test XSS** dùng `AtomicBoolean` để bắt hộp thoại alert (cùng ý với Bài 4, viết gọn hơn).

---

## 4. `ApiExampleTest.java`

Test API không cần trình duyệt, dùng `APIRequestContext` (giống Bài 5). Có `@BeforeAll/@AfterAll` vì tạo một client dùng chung cho cả class (nhanh hơn, và request không làm bẩn lẫn nhau như UI).

---

## 5. `pom.xml` và các tham số

- `systemPropertyVariables` trong cấu hình surefire truyền `headed` và `baseUrl` vào test. Nhờ vậy `mvn test -DbaseUrl=https://staging...` thật sự đổi được địa chỉ.
- `maven.compiler.release=17`: biên dịch ở mức Java 17 để chạy được trên nhiều JDK.
- Phiên bản thư viện nằm ở `<properties>` (một chỗ), dễ nâng cấp.

---

## Những thứ framework này **chưa có** (để thấy giới hạn)

| Thiếu | Khi nào cần |
|---|---|
| Báo cáo đẹp (Allure, HTML) | Khi cần gửi kết quả cho người không code. |
| Chạy song song | Khi bộ test chạy mất quá lâu. Cần mỗi luồng một đối tượng Playwright (README đã ghi). |
| Chạy lại có kiểm soát test chập chờn | Khi bắt đầu có test flaky. |
| Dữ liệu test (tạo/dọn) | Khi ứng dụng có tài khoản, đơn hàng, dữ liệu thật. |
| Đăng nhập dùng lại giữa các test | Khi mọi test đều cần đăng nhập (lưu trạng thái đăng nhập, không bấm lại mỗi lần). |
| CI | Khi muốn test tự chạy mỗi lần dev đẩy code (README gợi ý GitHub Actions/GitLab CI). |
| Nhiều trình duyệt, nhiều môi trường | Khi cần test Firefox/WebKit hoặc staging/prod. |

Mỗi thứ trên là một bài "improvement" riêng, làm khi dự án thật sự đau chỗ đó, không làm trước.

## Bài tập đề xuất (theo thứ tự)

1. Chạy `mvn test -Dgroups=smoke` rồi `mvn test`. So thời gian và số test.
2. Cố tình làm test đỏ (sửa một chữ mong đợi), chạy, rồi mở `target/playwright/` xem ảnh và trace.
3. Thêm một hành động vào `TodoPage`, ví dụ `clearCompleted()` (bấm nút "Clear completed"), rồi viết test dùng nó.
4. Đổi `data-testid` giả định (sửa `getByTestId("todo-item")` thành sai tên ở **một** chỗ trong `TodoPage`) và quan sát: tất cả test đỏ, nhưng bạn chỉ cần sửa **một dòng** để xanh lại. Đó là lý do Page Object tồn tại.
5. Chuyển một test của `01-lam-quen` sang dùng `TodoPage` và `BaseUiTest`.
