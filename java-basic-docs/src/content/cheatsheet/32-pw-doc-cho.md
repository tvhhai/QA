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
