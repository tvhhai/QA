---
group: m2
id: m2-loi-hay-gap
title: M2 · Lỗi hay gặp và bài dài
icon: pi pi-exclamation-triangle
summary: Các lỗi đã mắc khi làm XPath Lab và bài thi M2, dạng bài dài phức tạp cần chú ý gì, quy trình 5 bước và danh sách kiểm trước khi nộp.
---

Tổng hợp từ các bài đã làm. Đọc trang này trước khi thi lại, nhìn nhanh bảng **Lỗi hay gặp** rồi **Dạng bài dài**.

## Quy trình 5 bước viết một XPath {#m2-loi-hay-gap-s1}

1. **Chọn neo**: ưu tiên `id` tĩnh, rồi thuộc tính (`name`, `type`, `role`), rồi chữ (`normalize-space()`), rồi 1 token class.
2. **Khoanh khung** nếu chữ hoặc class xuất hiện nhiều chỗ: `table`, `form`, `@role = "dialog"`, `@role = "listbox"`, `header`, `footer`, `#id`.
3. **Đi bằng trục** từ neo tới đích: `following-sibling::`, `preceding-sibling::`, `ancestor::`, rồi xuống bằng `//`.
4. **Bước cuối phải là phần tử cần lấy.** Điều kiện trong `[ ... ]` chỉ để lọc, không đổi phần tử được chọn.
5. **Check** phải ra **1 of 1** (hoặc đúng số phần tử đề nói) và **không có cảnh báo** `XPnnn`. Bấm **New Variant** để xem có bền không rồi mới nộp.

## Lỗi hay gặp {#m2-loi-hay-gap-s2}

| Lỗi | Ví dụ sai | Sửa | Luật / bài |
|---|---|---|---|
| Thiếu tên thẻ hoặc `*` sau dấu `/` | `/following-sibling::*/[@role = 'menu']`, `//[contains(...)` | bỏ `/` thừa: `/following-sibling::*[@role = 'menu']` | lỗi cú pháp, L3-11, L3-13 |
| Gõ sai chính tả trục | `/parrent..` | `/parent::*` hoặc `/..` | L3-11 |
| Trục đã trỏ tới đích mà còn thêm `//input` | `label[...]/preceding-sibling::*//input` | `label[...]/preceding-sibling::input` | ra 0 phần tử, L4-02 |
| Lấy nhầm khung thay vì phần tử đích | `.../following-sibling::*[contains(@class, "dropdown") and .//*[... "Laptops"]]` | thêm bước xuống: `.../following-sibling::*[contains(@class, "dropdown-content")]//a[...]` | khớp 1 nhưng sai node, L4-05 |
| Lấy nhầm lớp bọc ngoài | `.../following-sibling::*[normalize-space()='QA Lead']` | `...//*[contains(@class, "oxd-select-text-input")]` | bài thi Q7: 0/5 |
| Dùng chính giá trị hiện tại làm điều kiện | `[normalize-space()='QA Lead']`, `[normalize-space() = "2000"]` | chọn theo class, vai trò hoặc vị trí cột tính ra | giá trị đổi là hỏng, Q7 và L4-06 |
| `\|` thiếu vế | `... \| [@data-metric = 'memory']` | mỗi vế của `|` là một đường đi đầy đủ | syntax error, TAP-15 |
| Trộn hai đích bằng `or` trong một vế | `[... "Chrome" or ... "Firefox"]/../*[@data-metric = 'cpu']` | tách thành hai vế nối bằng `\|`, mỗi vế có hàng và cột riêng | sai node, TAP-15 |
| Neo bằng thẻ trình bày (`span`, `div`, `p`) | `//span[normalize-space() = '%s']/...` | dùng `*` khi đã có neo chữ hoặc class | **XP008**, L3-13 |
| `//` toàn trang khi đề nói "trong khung" | `//*[normalize-space() = "Admin" and @role='option']` | `//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]` | **XP009**, bài thi Q6 |
| Số thứ tự cột gõ cứng | `td[3]` | `td[count(.../th[...]/preceding-sibling::th) + 1]` | **XP002**, bảng xáo cột |
| Thiếu khoảng trắng quanh `=` và sau `,` | `@role='option'`, `normalize-space()="Job Title"` | `@role = 'option'`, `normalize-space() = "Job Title"` | **XP012**, bài thi Q6 và Q7 |
| Đi `parent::*/following-sibling::*` rồi `//` khi có khung nhóm | `label[...]/parent::*/following-sibling::*//label[...]` | `label[...]/ancestor::*[contains(@class, "oxd-input-group")]//label[...]` | **XP009**, **XP011**, L3-05 (50/100) |
| Dùng `[.//...]` thay cho trục | `//*[@role = "row"][.//*[... "John"]]//button` | `//*[...]/ancestor::*[@role = "row"]//button` | **XP010**, mất điểm |
| Java: số `%s` và số đối số không khớp | `format("...%s...%s", a)` | mỗi `%s`, `%d` một đối số, đúng thứ tự | lỗi chạy |
| Java: nối chuỗi XPath bằng `+` | `"...[" + n + "]"` | `String.format("...[%d]", n)` | XPath 1.0 không nối chuỗi bằng `+` |
| Java: để comment trong code nộp | `// TODO ...` | nộp không comment | Coach chấm kém |

## Dạng bài dài, phức tạp: cần chú ý gì {#m2-loi-hay-gap-s3}

| Dạng | Bài | Điểm cần chú ý |
|---|---|---|
| Bảng xáo cả hàng và cột | TAP-10, TAP-13, TAP-14 | hàng: neo chữ rồi `/ancestor::tr` (hoặc `/..` nếu chữ nằm thẳng trong `td`). Cột: `count(.../th[...]/preceding-sibling::th) + 1`. Đừng gõ `td[3]` |
| Hai đích trong một XPath (`\|`) | TAP-15 | viết **hai đường đi đầy đủ** rồi nối bằng `\|`. Mỗi vế đều phải có khung `#taskTable` (XP009) |
| Java nhiều tham số | L3-12, L3-13, TAP-13, TAP-14 | `%s` cho chữ, `%d` cho số; đúng thứ tự đối số; chữ trong XPath dùng nháy đơn để khỏi escape |
| Nhóm radio hoặc checkbox | L3-05, TAP-17 | neo label của nhóm, `ancestor::` lên khung nhóm (`oxd-input-group`, `#days-group`), rồi xuống label con |
| Hàng bảng có nhiều nút giống nhau | L3-07, L3-08, L3-11 | neo ô chữ, `ancestor::*[@role = "row"]`, rồi chọn nút theo **icon bên trong** (`bi-pencil`, `bi-trash`) |
| Menu hover, dropdown tự vẽ, listbox | L4-05, Q6, Q7 | luôn khoanh khung (`dropdown-content`, `@role = "listbox"`); bước cuối là phần tử đích |
| SVG có namespace | TAP-12 | tên thẻ SVG không viết thẳng được, dùng `name() = 'circle'` hoặc `local-name()` |
| Lịch jQuery | TAP-11 | lịch chỉ có sau khi bấm mở; loại ô tháng khác: `not(contains(@class, 'ui-datepicker-other-month'))` |
| Bảng phân trang | TAP-08, TAP-09, TAP-16 | locator chỉ tìm trên trang đang hiện; đổi trang rồi mới tìm tiếp |

## Từ bài thi M2 (86%, đạt) {#m2-loi-hay-gap-s4}

| Câu | Điểm | Nguyên nhân mất điểm | Sửa |
|---|---|---|---|
| Q6 "Admin" trong listbox | 2.5/5 | `//` toàn trang (XP009 -2), thiếu khoảng trắng (XP012 -0.5) | `//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]` |
| Q7 Job Title (giá trị đang chọn) | 0/5 | lấy lớp bọc ngoài thay vì phần tử có class `oxd-select-text-input`; dùng chữ "QA Lead" làm điều kiện; `div` cụ thể (XP008); thiếu khoảng trắng (XP012) | `//label[normalize-space() = "Job Title"]/parent::*/following-sibling::*//*[contains(@class, "oxd-select-text-input")]` |
| Các câu còn lại | 4.8/5 | lỗi nhỏ về cách viết | giữ khoảng trắng quanh `=` |

Cách rút ra: hai câu mất nhiều nhất đều là **sai node đích** hoặc **thiếu khung**, không phải sai cú pháp. Trước khi nộp hãy tự hỏi "bước cuối của mình có đúng là phần tử đề muốn lấy không, và đã khoanh khung chưa?".

## Danh sách kiểm trước khi nộp {#m2-loi-hay-gap-s5}

- Check ra đúng số phần tử đề nói, và **Exact target match**.
- Không còn cảnh báo `XPnnn` nào.
- Không có `td[3]`, `[N]` trần, id động (`oxd-input-695`).
- Có khung (`table`, `form`, `@role`, `#id`) khi chữ có thể xuất hiện nhiều nơi.
- Khoảng trắng hai bên `=` và sau `,`.
- Bước cuối là phần tử đích, không phải khung hay lớp bọc.
- Với Java: đủ đối số, đúng `%s` hoặc `%d`, không comment.
