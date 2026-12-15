---
group: xpath
icon: pi-clone
title: XPath: mẫu ghép sẵn
---
```
Ô nhập theo label
//label[normalize-space() = "Employee Id"]/parent::*/following-sibling::*//input

Nút trong dòng bảng (nút giống nhau thì phân biệt bằng icon)
//*[normalize-space(text()) = "0312"]/ancestor::*[@role = "row"]//button[.//*[contains(@class, "bi-pencil")]]

Nhóm radio
//label[normalize-space() = "Status"]/ancestor::*[contains(@class, "oxd-input-group")]//label[normalize-space() = "Enabled"]/*[contains(@class, "oxd-radio-input")]

Radio/checkbox đứng TRƯỚC label
//label[normalize-space() = "Male"]/preceding-sibling::input[@type = "radio"]

Menu hover (khoanh khung, bước cuối là phần tử đích)
//*[normalize-space() = "Point Me"]/following-sibling::*[contains(@class, "dropdown-content")]//a[normalize-space() = "Laptops"]

Dropdown listbox
//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]

Bảng xáo cột: hàng theo tên, cột theo tiêu đề
//table[@id = "taskTable"]//td[normalize-space() = "Chrome"]/ancestor::tr/td[count(//table[@id = "taskTable"]//th[normalize-space() = "CPU (%)"]/preceding-sibling::th) + 1]

Hai đích bằng | (mỗi vế đầy đủ)
//*[@id = 'taskTable']//*[normalize-space() = "Chrome"]/../*[@data-metric = 'cpu'] | //*[@id = 'taskTable']//*[normalize-space() = "Firefox"]/../*[@data-metric = 'memory']

Lịch: bỏ ngày tháng khác
//*[@id = "ui-datepicker-div"]//td[not(contains(@class, 'ui-datepicker-other-month'))]/a[normalize-space() = "15"]

SVG có namespace
//*[name() = 'svg' and //*[local-name() = 'circle']]/*[name() = 'circle']

Java: %s cho chữ, %d cho số, nháy đơn trong XPath cho khỏi escape
String.format("//*[@role = 'table']//*[normalize-space() = '%s']/ancestor::*[@role = 'row']/*[@role = 'cell'][%d]", name, col)
```

:::tip Mẹo
- Viết theo khung: **khoanh khung → neo chữ → đi trục → bước cuối là đích**.
- Trong Java dùng `String.format`, chữ trong XPath dùng nháy đơn để khỏi escape.
:::

:::danger Dễ sai
- Bước cuối dừng ở **khung** (div bọc ngoài) thay vì phần tử đích → khớp 1 nhưng sai node.
- Dùng chính giá trị đang hiện (`'QA Lead'`, `'2000'`) làm điều kiện → đổi dữ liệu là hỏng.
- `|` mà một vế thiếu khung (`#taskTable`) → Coach trừ XP009.
- Số `%s` và số đối số `String.format` không khớp → `MissingFormatArgumentException`.
:::
