---
id: coach-m3
title: Playwright Java – ghi chú Coach M3
icon: pi pi-desktop
summary: Kiến thức rút ra từ M3 (Playwright Java 1.31.0), từng lesson: ý chính, bẫy hay gặp, câu trả lời Q&A đã qua.
---

Ghi chú từ module **M3 Playwright** của Automation Coach (5 lesson: 15 Q&A + 25 Live Coding + 10 lab). Câu trả lời Q&A viết **tiếng Anh, nói đơn giản kiểu hiểu sao nói vậy** là qua (tiếng Việt thì không qua).

## Lesson 1: Browser, BrowserContext, điều hướng, nhập liệu

### Q1. Vì sao mỗi test một BrowserContext, không mở Browser mới?

- `Browser` là tiến trình trình duyệt, nặng. `BrowserContext` giống **hồ sơ ẩn danh** nằm trong đó, nhẹ.
- Tạo context mất vài mili-giây, mở Browser mới mất vài giây và tốn RAM.
- Mỗi context có cookie, localStorage, session riêng, nên test này không làm bẩn test kia, chạy song song an toàn.

```java
BrowserContext context = browser.newContext();
Page page = context.newPage();
```

Áp dụng trong code: `playwright-java-starter/.../BaseUiTest.java` (1 Browser cho cả class, 1 context mới cho mỗi test).

Câu đã qua (10/10): *"A BrowserContext is an isolated, incognito-like profile inside one Browser process. Creating one takes milliseconds, while launching a new Browser takes seconds. Each context has its own cookies and storage, so tests do not leak state, and they can run in parallel."*

### Q2. `assertThat(page).hasURL(...)` hay `page.url().contains(...)`?

- `page.url()` chỉ là **ảnh chụp** URL ở đúng lúc gọi, **không chờ**. Ngay sau `click()` mà trang chưa chuyển xong thì ra `false`, test chạy lúc đúng lúc sai (flaky).
- `assertThat(page).hasURL(...)` là **web-first assertion**: tự thử lại cho đến khi đúng hoặc hết timeout.

```java
page.locator("//button[@type = 'submit']").click();
assertThat(page).hasURL(Pattern.compile(".*dashboard.*"));   // tự chờ
// boolean x = page.url().contains("dashboard");              // không chờ, dễ flaky
```

Quy tắc chung: **đừng dùng `Thread.sleep` hay đọc giá trị ngay rồi so sánh**. Dùng `assertThat(...)` hoặc `waitFor()`.

### Q3. `navigate()` chờ gì?

- Mặc định `page.navigate(url)` chờ sự kiện **`load`**: HTML đã parse **và** ảnh, CSS, iframe tải xong.
- `WaitUntilState.DOMCONTENTLOADED` trả về sớm hơn: chỉ cần HTML parse xong, không chờ ảnh/CSS. Nhanh hơn trên trang nặng, nhưng sau đó phải tự chờ phần tử cần dùng (auto-wait hoặc `waitFor()`).

```java
page.navigate("https://testautomationpractice.blogspot.com/");   // chờ load

page.navigate(
    "https://testautomationpractice.blogspot.com/",
    new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
```

Câu đã qua (10/10): *"By default navigate() waits for the load event: HTML parsed and images, styles and frames finished. With DOMCONTENTLOADED it returns as soon as the HTML is parsed, so it is faster on heavy pages, but you must wait for the elements you need."*

### Live Coding Lesson 1 (4 bài, đã qua)

Locator hay dùng: `page.locator("#id")`. Chỉ cần nhớ 5 hàm: `fill`, `check`, `clear`, `press`, `inputValue`.

| Bài | Làm gì | Code lõi |
|---|---|---|
| 1 Warm-Up | mở trang, kiểm tiêu đề, điền tên, email, chọn radio | `page.navigate(url);` `assertThat(page).hasTitle("Automation Testing Practice");` `page.locator("#name").fill(fullName);` `page.locator("#male").check();` |
| 2 Easy | điền 3 ô, tick `#female`, `#monday`, đọc lại tên | `page.locator("#name").inputValue()` trả về chữ đang nằm trong ô |
| 3 Medium | tick radio/checkbox theo **label** | `//label[normalize-space(.) = '%s']/preceding-sibling::input` (input nằm **trước** label), gọi `.check()`, **không** `.click()` |
| 4 Medium | ô tìm Wikipedia | `input.clear(); input.fill(keyword); input.press("Enter");` rồi `links.first().waitFor();` rồi `links.allInnerTexts()` |

```java
public List<String> searchWikipedia(Page page, String keyword) {
    Locator input = page.locator("#Wikipedia1_wikipedia-search-input");
    input.clear();
    input.fill(keyword);
    input.press("Enter");
    Locator links = page.locator("#Wikipedia1_wikipedia-search-results a");
    links.first().waitFor();
    return links.allInnerTexts();
}
```

Điểm cần nhớ:
- Radio/checkbox dùng `check()`, không dùng `click()`: `check()` tự kiểm tra trạng thái nên bấm hai lần không bị bỏ chọn.
- Kết quả tải chậm sau khi nhấn Enter, nên phải `waitFor()` phần tử đầu tiên rồi mới đọc.
- XPath `preceding-sibling::input` là bài M2 (xem trang XPath): radio đứng trước label cùng cha.
- Mẹo editor Coach: **không để comment** trong code nộp; trang tự nhảy về câu đầu sau vài giây nên kiểm tra đang ở đúng bài rồi mới bấm **Run & Verify Code**.

### Checkpoint Lesson 1 (2 câu, đã qua)

**Thứ tự tạo và đóng đối tượng.** Tạo từ ngoài vào trong, đóng ngược lại:

```java
Playwright playwright = Playwright.create();
Browser browser = playwright.chromium().launch();
BrowserContext context = browser.newContext();
Page page = context.newPage();
// ... chạy test ...
page.close();
context.close();
browser.close();
playwright.close();
```

Đóng context thì các page trong nó cũng đóng. Đóng browser thì giải phóng tiến trình.

**Cho `navigate` trả về sớm mà vẫn kiểm tra an toàn.** Truyền `WaitUntilState.DOMCONTENTLOADED` (xem Q3), rồi **không đọc giá trị ngay**; dùng web-first assertion trên thứ chứng tỏ trang đã sẵn sàng, ví dụ `assertThat(page).hasURL(...)` hoặc `assertThat(page.locator("#title")).isVisible()`.

## Code đầy đủ đã lưu

Thư mục `playwright-java-starter/src/test/java/qa/starter/coach/m3/` (biên dịch được, có comment giải thích):

| File | Nội dung |
|---|---|
| `Lesson1WarmUp.java` | bài 1: mở trang, kiểm tiêu đề, điền, chọn radio |
| `Lesson1BasicContactForm.java` | bài 2: điền 3 ô, tick, đọc lại bằng `inputValue()` |
| `Lesson1GuiChoices.java` | bài 3: radio/checkbox theo label bằng `preceding-sibling::input` |
| `Lesson1WikipediaSearch.java` | bài 4: `clear`, `fill`, `press`, `waitFor`, `allInnerTexts` |
| `Lesson1Checkpoint.java` | thứ tự tạo/đóng đối tượng, `navigate` với `DOMCONTENTLOADED`, `hasURL` |

## Mẹo khi làm bài trên Coach

- Ô Q&A chấm bằng AI theo rubric, nên nêu đủ ý: **cái gì, vì sao, hệ quả**.
- Trang M3 hay tự nhảy về câu Q1 sau vài giây; kiểm tra tiêu đề câu hỏi trước khi bấm **Check Answer**, kẻo chấm nhầm câu.
- Điểm tốt nhất (Best Score) được giữ, nộp lại không làm mất điểm đã qua.
