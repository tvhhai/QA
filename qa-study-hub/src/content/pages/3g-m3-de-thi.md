---
group: m3
id: m3-de-thi
title: M3 · Đề thi 15 câu / 60 phút
icon: pi pi-stopwatch
summary: đủ Q1 đến Q14 (và Q15) của đề thi M3 (Playwright Java 1.31.0), đáp án gõ nhanh, mẫu câu tiếng Anh, cách chia thời gian. Câu 15 (upload bằng FileChooser) chưa thấy đề.
---

Đề thi **15 câu, 60 phút**, tức khoảng 4 phút một câu. Lần đầu mất điểm không phải vì tiếng Anh mà vì **thiếu code** (giải thích đúng nhưng không viết đoạn sửa) và **hết giờ** (bỏ trống 2 câu cuối, mất 20 điểm). Trang này gom lại để gõ nhanh.

## Chiến thuật 60 phút {#m3-de-thi-s1}

1. **Viết code trước, giải thích sau.** Rubric cho điểm phần lớn ở đoạn code sửa. Gõ code xong mới viết 1 đến 2 câu giải thích.
2. **Mỗi câu tối đa 3 phút.** Quá 3 phút thì để lại, chuyển câu sau, quay lại nếu còn giờ.
3. **Làm trước các câu code ngắn** (iframe, upload, select, form): mỗi câu 3 đến 4 dòng, dễ lấy điểm. Câu giải thích dài (vòng đời, trace) làm sau.
4. **Câu trả lời tối thiểu**: một câu "vì sao" + đoạn code. Đừng viết đoạn văn dài.
5. **Chừa 3 phút cuối** soát `;`, dấu ngoặc, lỗi chính tả (mỗi lỗi bị trừ khoảng 1 điểm).
6. Đề ghi **Playwright Java 1.31.0**: dùng API cũ của bản đó (xem câu gõ phím bên dưới).

### Khung câu tiếng Anh dùng lại được

| Dạng câu | Khung câu |
|---|---|
| Vì sao lỗi | `X does not auto-wait, so it runs before Y is ready (race condition).` |
| Vì sao lỗi (strict) | `The locator matches 2 elements, so Playwright throws a strict mode violation.` |
| Cách sửa | `Fix: use X, which auto-waits / is scoped to Y.` |
| So sánh 3 cách | `A checks ..., B skips ..., C does not ...` |
| Hệ quả | `This hides real bugs because the test passes but a user cannot do it.` |

## Đáp án gọn từng câu {#m3-de-thi-s2}

Q5 đến Q10 và Q14 theo bản chấm. Q1 đến Q4 và Q11 đến Q13 mình xếp theo giờ in chìm (watermark) trên ảnh đề, nên số thứ tự rất có thể đúng nhưng không chắc 100%.

### Q1. Vòng đời 4 tầng và `try (Playwright ...)`

```text
Playwright: the driver, starts browsers. Browser: one browser process (chromium/webkit).
BrowserContext: an isolated session (own cookies, storage), like an incognito profile.
Page: one tab. Playwright is AutoCloseable, so try-with-resources always calls close():
it stops the driver and browsers even if an exception happens (no leaked processes).
```

### Q2. Gõ từng phím và Shift + Click

```java
searchBox.type("report", new Locator.TypeOptions().setDelay(50));
thirdRow.click(new Locator.ClickOptions().setModifiers(Arrays.asList(KeyboardModifier.SHIFT)));
```

- `fill()` đặt giá trị một lần, **không** bắn `keydown`/`keyup` từng phím; `type` có `delay` thì có.
- `pressSequentially` là tên mới trong các bản sau; đề ghi **1.31.0** nên dùng `type` (xem lại release notes nếu đề đổi phiên bản).
- Import: `java.util.Arrays`, `com.microsoft.playwright.options.KeyboardModifier`.

### Q3. Trace Viewer

```text
setScreenshots(true): takes screenshots during actions (the film strip in Trace Viewer).
setSnapshots(true): saves DOM snapshots before/after each action so you can inspect the page at that moment.
setSources(true): includes the test source code in trace.zip so the viewer shows the line that ran.
stop() with no StopOptions path: tracing stops and the recorded data is discarded, no trace.zip is written.
```

Gợi ý thực tế: chỉ lưu trace khi test lỗi (`stop` có `setPath` trong nhánh lỗi, còn test pass thì `stop()` không path để khỏi tốn dung lượng).

### Q4. Shadow DOM: CSS xuyên được, XPath không

```text
XPath only walks the normal (light) DOM and cannot enter a shadow root, so it finds 0 elements.
Playwright's CSS engine pierces open shadow roots automatically, so "search-widget #shadowQuery" works.
```

Shadow root **closed** thì cả hai đều không vào được. Fix gọn: `page.locator("#shadowQuery").fill("shoes");` (CSS tự xuyên).

### Q5. `click()` vs `setForce(true)` vs `dispatchEvent("click")`

```text
click() waits for visible, stable, enabled and receives-events (not covered), then sends a real mouse click.
force skips these checks but still sends a real click. dispatchEvent fires a synthetic DOM event, no hit-test.
force hides bugs: an overlay or a disabled button blocks a real user, but the test still passes.
```

### Q6. Strict mode và locator có phạm vi

```text
Strict mode violation: 2 buttons match. .first() takes the first in DOM order = the button in the background panel, not the modal.
```

```java
page.locator("[role=dialog] button:text-is('Confirm')").click();
```

Cách dài hơn nhưng "sạch" theo rubric: `page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Confirm")).click();`

### Q7. `isVisible()` một lần vs `assertThat`

```text
isVisible() and innerText() are one-shot: they check right now, but the badge appears after 400ms, so it fails sometimes (race condition).
```

```java
page.locator("#applyCoupon").click();
assertThat(page.locator("#discountBadge")).hasText("20% OFF");
```

Cần dòng `import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;` nếu khung bài chưa có.

### Q8. Cửa sổ phóng to nhưng web vẫn 1280x720

```text
newContext() uses a default fixed viewport of 1280x720 and ignores the window size. --start-maximized only maximizes the OS window.
```

```java
BrowserContext defaultProfile = desktopChrome.newContext(new Browser.NewContextOptions().setViewportSize(null));
```

`setViewportSize(null)` tắt viewport giả lập, trang dùng đúng kích thước cửa sổ thật.

### Q9. `allInnerTexts()` trả `[]`

```text
allInnerTexts() does not auto-wait: it reads the rows that exist right now, and after the click there are 0 rows (the fetch takes 600ms).
```

```java
Locator codeCells = financeTab.locator("#ledgerGrid tbody tr.ledger-entry td.code-col");
codeCells.first().waitFor();
return codeCells.allInnerTexts();
```

Lưu ý: nếu bảng đã có dòng cũ từ lần lọc trước thì `first().waitFor()` qua ngay với dữ liệu cũ; khi đó chờ điều kiện khác (ví dụ số dòng hoặc nội dung dòng đầu).

### Q10. Tab mới và `waitForPopup`

```text
The new tab opens asynchronously, so pages().get(1) can run before the tab exists, and the list has only 1 page: IndexOutOfBoundsException.
```

```java
public String readTermsHeading(Page page) {
    Page popup = page.waitForPopup(() -> page.locator("#termsLink").click());
    popup.waitForLoadState();
    return popup.locator("h1").innerText();
}
```

`waitForPopup(() -> click)` đã gồm cú click, không click thêm lần nữa. `waitForLoadState()` là tùy chọn (`innerText` đã tự chờ `h1`), thêm cho chắc điểm.

### Q11. Video: `context.close()` trước khi copy

```text
The video file is finalized (flushed to disk) only when the page/context closes. Copying before close gives a 0-byte or truncated file.
```

```java
Path video = page.video().path();
context.close();
Files.copy(video, Paths.get("target/archived/run.webm"));
```

`page.video().path()` lấy trước hay sau đều được (chỉ trả đường dẫn), nhưng **copy phải sau `close()`**. `video.saveAs(path)` thì tự chờ trang đóng, nên gọi sau `context.close()` cũng được.

### Q12. Form: `fill`, checkbox, `Enter`, đọc banner

```java
public String registerSubscriber(Page page, String fullName, boolean optInNewsletter) {
    page.locator("#subscriberName").fill(fullName);
    page.locator("#newsletterCheckbox").setChecked(optInNewsletter);
    page.locator("#subscriberName").press("Enter");
    return page.locator("#confirmationBanner").innerText().trim();
}
```

`setChecked(boolean)` thay cả `check()` lẫn `uncheck()`, không cần `if`.

### Q13. `<select>`: label, value, chọn nhiều

```java
page.locator("#planTier").selectOption(new SelectOption().setLabel("Enterprise Plan"));
page.locator("#addons").selectOption(new String[] {"sso", "audit"});
```

Hai chỗ dễ sai: (1) `Enterprise Plan` là **label** (chữ hiển thị), value thật là `p_ent`; (2) chọn nhiều phải **một lần gọi** với mảng, gọi hai lần thì lần sau thay lần trước.

### Q14. iframe lồng nhau

```java
FrameLocator f = page.frameLocator("#cardFrame").frameLocator("iframe[name='otpChallenge']");
f.locator("#otpCode").fill(otp);
f.locator("#verifyOtp").click();
```

Mỗi tầng iframe là một `frameLocator`, selector của iframe trong là **tương đối** với iframe ngoài.

### Q15 (chưa thấy đề). Upload bằng hộp chọn file

```java
FileChooser c = page.waitForFileChooser(() -> page.locator("#browseCloudUpload").click());
c.setFiles(fileToUpload);
```

Nếu input là `<input type=file>` có sẵn thì ngắn hơn: `page.locator("input[type=file]").setInputFiles(path);`

## Bảng nhớ nhanh: hàm nào có chờ {#m3-de-thi-s3}

| Có tự chờ | Đọc ngay, không chờ |
|---|---|
| `click`, `fill`, `check`, `press`, `selectOption`, `innerText`, `waitFor`, `assertThat(...)` | `isVisible`, `count`, `allInnerTexts`, `pages().get(i)` |

Mọi câu "chạy nhanh thì lỗi, chạy chậm thì qua" (Q7, Q9, Q10) đều thuộc cột phải: đổi sang hàm có chờ, không dùng `Thread.sleep`.
