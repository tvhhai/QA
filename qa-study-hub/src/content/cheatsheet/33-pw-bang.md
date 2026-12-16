---
group: playwright
icon: pi-table
title: Playwright: đọc bảng web
---
Bảng mẫu `BookTable`: dòng 1 là tiêu đề `BookName | Author | Subject | Price`, dòng 2 là `Learn Java | Mukesh | Java | 500`.

```java
Locator rows = page.locator("//table[@name='BookTable']//tr[td]");     // chỉ dòng dữ liệu (dòng tiêu đề dùng th nên bị loại)
for (int i = 0; i < rows.count(); i++) {
    Locator cells = rows.nth(i).locator("td");                          // nth(i) đếm từ 0 (XPath td[1] đếm từ 1)
    String name  = cells.nth(0).innerText().trim();                     // dòng "Learn Java" -> "Learn Java" (ô đầu)
    int price    = Integer.parseInt(cells.nth(3).innerText().trim());   // ô thứ 4 -> " 500 " trim -> 500
}

// Bảng xáo cột: lấy chỉ số cột từ tiêu đề. Cột Name | CPU (%) | Memory: có 1 cột đứng trước "CPU (%)"
int col = page.locator("//table[@id='taskTable']//th[normalize-space() = 'CPU (%)']/preceding-sibling::th").count();   // = 1 (0-based, dùng thẳng cho nth(1))
double v = Double.parseDouble("2.8 Mbps".replaceAll("[^0-9.]", ""));    // "2.8 Mbps" -> "2.8" -> 2.8 (không bỏ đơn vị thì parseDouble lỗi)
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
