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
