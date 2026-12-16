---
group: playwright
icon: pi-clock
title: Playwright: đọc, chờ, assertion
---
| Hàm | Đọc gì |
|---|---|
| `inputValue()` | chữ đã nhập trong ô nhập (`value`) |
| `innerText()` | chữ đang hiển thị (áp CSS) |
| `textContent()` | chữ thô của node và con |
| `allInnerTexts()`, `count()` | đọc **ngay**, không tự chờ |

```java
page.locator("#loadContent").click();                   // hành động: tự chờ phần tử sẵn sàng
Locator items = page.locator("#ajaxContent p");
items.first().waitFor();                                // đọc thì phải tự chờ trước
List<String> texts = items.allInnerTexts();

assertThat(page).hasURL(Pattern.compile(".*dashboard.*"));    // web-first: tự thử lại
assertThat(page).hasTitle("Automation Testing Practice");
assertThat(locator).hasText("Dropped!");     assertThat(locator).hasValue(v);
// Không dùng Thread.sleep; không so page.url().contains(...) ngay sau khi click
```

:::tip Mẹo
- Kiểm tra bằng `assertThat(locator)`: tự thử lại tới khi đúng hoặc hết thời gian.
- Ô nhập thì đọc bằng `inputValue()`; chữ hiển thị dùng `innerText()`.
:::

:::danger Dễ sai
- `count()`, `allInnerTexts()` đọc **ngay** lúc gọi: dữ liệu tải chậm thì ra 0 hoặc list rỗng; chờ `first().waitFor()` trước.
- `textContent()` trên ô `<input>` ra rỗng; phải dùng `inputValue()`.
- `Thread.sleep(3000)` làm test chậm mà vẫn có thể hỏng; dùng chờ theo điều kiện.
- So `page.url()` ngay sau `click` có thể còn URL cũ; dùng `assertThat(page).hasURL(...)`.
:::
