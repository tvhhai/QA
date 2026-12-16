---
group: xpath
icon: pi-clone
title: XPath: mẫu ghép sẵn
---
```
Ô nhập theo label
→ Từ chữ "Employee Id" đi lên khối cha, sang khối anh em kế bên, rồi xuống ô <input> trong đó
//label[normalize-space() = "Employee Id"]/parent::*/following-sibling::*//input

Nút trong dòng bảng (nút giống nhau thì phân biệt bằng icon)
→ Tìm ô có mã "0312", lên dòng chứa nó, rồi lấy đúng nút có icon cây bút (bi-pencil) trong dòng đó
//*[normalize-space(text()) = "0312"]/ancestor::*[@role = "row"]//button[.//*[contains(@class, "bi-pencil")]]

Nhóm radio
→ Neo chữ "Status" để khoanh đúng nhóm, rồi chọn radio "Enabled" trong nhóm đó (trang có nhiều nhóm cùng có "Enabled")
//label[normalize-space() = "Status"]/ancestor::*[contains(@class, "oxd-input-group")]//label[normalize-space() = "Enabled"]/*[contains(@class, "oxd-radio-input")]

Radio/checkbox đứng TRƯỚC label
→ HTML: <input type="radio"> rồi mới tới <label>Male</label>; từ chữ Male đi lùi sang input đứng trước
//label[normalize-space() = "Male"]/preceding-sibling::input[@type = "radio"]

Menu hover (khoanh khung, bước cuối là phần tử đích)
→ Từ nút "Point Me" sang khối menu bung ra kế bên, rồi lấy đúng link "Laptops" trong khối đó
//*[normalize-space() = "Point Me"]/following-sibling::*[contains(@class, "dropdown-content")]//a[normalize-space() = "Laptops"]

Dropdown listbox
→ Trong danh sách role=listbox, lấy dòng role=option có chữ "Admin"
//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]

Bảng xáo cột: hàng theo tên, cột theo tiêu đề
→ Ví dụ cột Name | CPU (%) | Memory: count(...) = 1 cột đứng trước CPU, cộng 1 = 2, nên lấy ô thứ 2 của hàng Chrome. Cột xáo thì số tự đổi theo
//table[@id = "taskTable"]//td[normalize-space() = "Chrome"]/ancestor::tr/td[count(//table[@id = "taskTable"]//th[normalize-space() = "CPU (%)"]/preceding-sibling::th) + 1]

Hai đích bằng | (mỗi vế đầy đủ)
→ Trả về 2 ô cùng lúc: CPU của Chrome và Memory của Firefox (mỗi vế phải là một đường đi đầy đủ, không viết tắt)
//*[@id = 'taskTable']//*[normalize-space() = "Chrome"]/../*[@data-metric = 'cpu'] | //*[@id = 'taskTable']//*[normalize-space() = "Firefox"]/../*[@data-metric = 'memory']

Lịch: bỏ ngày tháng khác
→ Lịch hiện cả ngày 28-31 của tháng trước (class other-month); loại chúng ra để "15" chỉ khớp đúng 1 ô
//*[@id = "ui-datepicker-div"]//td[not(contains(@class, 'ui-datepicker-other-month'))]/a[normalize-space() = "15"]

SVG có namespace
→ Thẻ trong SVG nằm trong namespace nên //circle không tìm ra; phải so tên bằng name() hoặc local-name()
//*[name() = 'svg' and //*[local-name() = 'circle']]/*[name() = 'circle']

Java: %s cho chữ, %d cho số, nháy đơn trong XPath cho khỏi escape
→ name = "Chrome", col = 3 thì chuỗi thành: ...[normalize-space() = 'Chrome']/ancestor::*[@role = 'row']/*[@role = 'cell'][3]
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
