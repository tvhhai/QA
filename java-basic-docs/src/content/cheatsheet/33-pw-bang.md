---
group: playwright
icon: pi-table
title: Playwright: đọc bảng web
---
```java
Locator rows = page.locator("//table[@name='BookTable']//tr[td]");     // dòng dữ liệu (dòng tiêu đề dùng th)
for (int i = 0; i < rows.count(); i++) {
    Locator cells = rows.nth(i).locator("td");                          // nth(i) đếm từ 0 (XPath td[1] đếm từ 1)
    String name  = cells.nth(0).innerText().trim();
    int price    = Integer.parseInt(cells.nth(3).innerText().trim());   // trim() trước khi parse
}
// bảng xáo cột: chỉ số cột lấy từ tiêu đề
int col = page.locator("//table[@id='taskTable']//th[normalize-space() = 'CPU (%)']/preceding-sibling::th").count();   // 0-based, dùng cho nth()
double v = Double.parseDouble(text.replaceAll("[^0-9.]", ""));          // bỏ đơn vị ("2.8 Mbps") trước khi parse
```

:::tip Mẹo
- Lấy chỉ số cột từ tiêu đề, không gõ cứng: bảng xáo cột vẫn đúng.
- `trim()` mọi chữ đọc từ ô trước khi so hoặc parse.
:::

:::danger Dễ sai
- `nth()` đếm từ 0, còn XPath `td[1]` đếm từ 1: lẫn hai cái là lệch một cột.
- `count(preceding-sibling::th)` ra số 0-based: dùng thẳng cho `nth()`, cộng 1 khi đặt vào `td[N]`.
- Ô có đơn vị (`"2.8 Mbps"`, `"$10"`) → `parseDouble` lỗi; bỏ ký tự không phải số trước.
- Bảng phân trang: locator chỉ thấy trang đang hiện.
:::
