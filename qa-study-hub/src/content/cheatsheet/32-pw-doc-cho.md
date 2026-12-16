---
group: playwright
icon: pi-clock
title: Playwright: đọc, chờ, assertion
---
| Hàm | Đọc gì |
|---|---|
| `inputValue()` | chữ đã nhập trong ô nhập (`value`). Gõ `Minh` -> `"Minh"` |
| `innerText()` | chữ đang hiển thị (áp CSS). `Đã lưu <b hidden>(nháp)</b>` -> `"Đã lưu"` |
| `textContent()` | chữ thô của node và con. Cùng ví dụ trên -> `"Đã lưu (nháp)"`; trên ô `<input>` -> `""` |
| `allInnerTexts()`, `count()` | đọc **ngay**, không tự chờ |

```java
page.locator("#loadContent").click();                   // hành động: tự chờ nút bấm được rồi mới bấm
Locator items = page.locator("#ajaxContent p");         // giả sử 1 giây sau server trả về 2 đoạn: "Xin chào", "Tạm biệt"
items.allInnerTexts();                                  // đọc ngay -> []  (SAI: dữ liệu chưa về)
items.first().waitFor();                                // chờ đoạn đầu xuất hiện
items.allInnerTexts();                                  // -> ["Xin chào", "Tạm biệt"]

assertThat(page).hasURL(Pattern.compile(".*dashboard.*"));    // thử lại tới khi URL chứa "dashboard" (tối đa 5 giây)
assertThat(page).hasTitle("Automation Testing Practice");     // thử lại tới khi tiêu đề tab đúng
assertThat(locator).hasText("Dropped!");                      // thử lại tới khi chữ trong phần tử là "Dropped!"
assertThat(locator).hasValue("Minh");                         // thử lại tới khi ô nhập có giá trị "Minh"
// Không dùng Thread.sleep; không so page.url().contains(...) ngay sau khi click (URL có thể còn cũ)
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
