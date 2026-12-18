---
group: m2
id: m2-de-thi
title: M2 · Đề thi XPath (12 câu)
icon: pi pi-stopwatch
summary: 12 câu đề thi M2 (XPath), đề viết ngắn và đáp án đúng chuẩn rule XP001 đến XP015. Lần thi được 86% (51.5/60), mất điểm ở Q6, Q7 và lỗi khoảng trắng.
---

Đề thi M2 gồm **12 câu viết XPath**, mỗi câu 5 điểm, cần từ **85%** tổng điểm. Lần thi được **86%** (51.5/60). Chấm bằng cách chạy XPath trên trang thật: phải trúng đúng phần tử và còn sống sau 9 lần đổi DOM, đồng thời đúng các rule XP001 đến XP015.

## 3 điều làm mất điểm {#m2-de-thi-s1}

| Rule | Lỗi | Sửa |
|---|---|---|
| **XP012** | Thiếu dấu cách quanh `=` và sau `,` (`@role='option'`, `@id="sidenav" ]`). Trừ 0.5 điểm mỗi câu, mất tổng khoảng 3 điểm | Luôn viết `@role = 'option'`, `contains(@class, 'x')`. Cuối predicate không có dấu cách thừa |
| **XP008** | Khoá cứng thẻ trình bày (`h6`, `div`, `span`) khi đã có text hoặc class để bám | Đã bám bằng text/class thì dùng `*`. Chỉ giữ thẻ `button, a, input, select, textarea, label, option, table, tr, td, th, nav, header, footer, main, aside` |
| **XP009** | Dùng `//` toàn trang để tìm phần tử nằm trong một vùng (dropdown, bảng, footer) | Bọc vùng cha trước, rồi mới đi xuống phần tử con |

## Đề và đáp án {#m2-de-thi-s2}

Cột "Đáp án" là bản đã sửa đúng 3 rule trên. Câu bạn được điểm tuyệt đối vẫn ghi lại bản sửa khoảng trắng.

| Câu | Đề (rút gọn) | Đáp án | Điểm |
|---|---|---|---|
| Q1 | Ô Name trong form GUI Elements, bước 1 của thang ưu tiên (`@id` tĩnh `name`) | `//*[@id = "name"]` | 5/5 |
| Q2 | Link `OrangeHRM, Inc` trong `<footer>` trang Login (XP009) | `//footer//a[normalize-space() = "OrangeHRM, Inc"]` | 5/5 |
| Q3 | Nút Edit (bút chì) trong dòng `John Smith` ở PIM, không dùng `[N]` | `//*[@role = "row"]//*[normalize-space() = "John Smith"]/..//button[@id = "pim-edit-btn-john-smith"]` | 5/5 |
| Q4 | `<textarea>` của nhãn `Comments` ở Assign Leave (parent/following-sibling/ancestor) | `//*[normalize-space() = "Comments"]/..//textarea[@id = "leave-comments-textarea"]` | 5/5 |
| Q5 | Ô Username trang Login, bỏ `id="oxd-input-45"` vì là id tự sinh (XP004) | `//input[@name = "username"]` | 5/5 |
| Q6 | Option `Admin` (`@role='option'`) chỉ trong listbox đang mở (`@role='listbox'`) | `//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]` | 2.5/5 |
| Q7 | Phần tử `.oxd-select-text-input` hiển thị giá trị đã chọn (`QA Lead`) của dropdown `Job Title` | `//label[normalize-space() = "Job Title"]/ancestor::*[contains(@class, "oxd-input-group")]//*[contains(@class, "oxd-select-text-input")]` | 0/5 |
| Q8 | Tiêu đề breadcrumb `PIM` trong `<header>` | `//header//*[normalize-space() = "PIM"]` | 4.8/5 |
| Q9 | Sidepanel `<aside>` có id tĩnh `sidenav` | `//aside[@id = "sidenav"]` | 4.8/5 |
| Q10 | 3 ô BookName trong `BookTable` mà cột Author là `Mukesh`, dùng `preceding-sibling::td` | `//table[@id = "BookTable"]//*[normalize-space() = "Mukesh"]/preceding-sibling::td` | 4.8/5 |
| Q11 | Checkbox `Friday` trong `#days-group`, scope bằng `form-check` + label | `//*[@id = "days-group"]//*[contains(@class, "form-check")]/label[normalize-space() = "Friday"]/preceding-sibling::input` | 4.8/5 |
| Q12 | Thẻ `<a>` ngày `15` của tháng đang chọn trong `#ui-datepicker-div`, loại ô `ui-datepicker-other-month` | `//*[@id = "ui-datepicker-div"]//td[not(contains(@class, "ui-datepicker-other-month"))]//a[normalize-space() = "15"]` | 4.8/5 |

Q3, Q11, Q12 trên màn thi bị tự xuống dòng giữa chừng. Khi gõ thì viết liền một dòng.

## Hai câu mất điểm nhiều {#m2-de-thi-s3}

**Q6: được 2.5/5.** Bạn viết `//*[normalize-space() = "Admin" and @role='option']`. Đúng phần tử, nhưng:
- Không bọc `@role = "listbox"` ở ngoài (XP009), nên 1 trong 9 lần đổi DOM nó trúng nhầm chỗ khác.
- `@role='option'` thiếu dấu cách (XP012).

**Q7: được 0/5.** Bạn viết `//*[normalize-space()="Job Title"]/../div/following-sibling::*[normalize-space()='QA Lead']`. Nó trúng 1 phần tử nhưng **sai nút**: chấm trúng thẻ `<div>` chứa chữ `QA Lead` chứ không phải phần tử `.oxd-select-text-input` mà đề yêu cầu. Còn một lỗi nữa: bám vào chữ `QA Lead` là giá trị đang chọn, đổi giá trị là locator hỏng. Phải bám nhãn `Job Title` rồi đi xuống theo **class**.

:::warn Đáp án Q7 là suy ra, chưa kiểm
Ảnh DOM không hiện trên trang kết quả, nên mình dựa theo cấu trúc OrangeHRM quen thuộc (`oxd-input-group` bọc nhãn và `oxd-select-text-input`). Chạy thử trong XPath Lab trên trang PIM Employee List trước khi thuộc.
:::

## Cách nhớ {#m2-de-thi-s4}

1. Có vùng chứa (dropdown, bảng, footer, header) thì **bọc vùng trước**: `//*[@role = "listbox"]//...`.
2. Đã bám bằng text hoặc class thì dùng `*`, đừng viết `h6`, `div`, `span`.
3. **Dấu cách**: `=` hai bên, `,` bên phải, không có dấu cách thừa trong ngoặc.
4. Câu hỏi nói "hiển thị giá trị đang chọn" thì bám **class** của ô đó, không bám giá trị.
