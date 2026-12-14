---
id: coach-m2
title: XPath – kinh nghiệm viết cho bền (Coach M2)
icon: pi pi-sitemap
summary: Các nguyên tắc viết XPath rút ra từ XPath Lab: chọn neo nào, cái gì dễ vỡ và vì sao, đi theo bảng/hàng thế nào.
---

Ghi chú từ module **XPath Lab** của Automation Coach. Mục tiêu của XPath tốt không phải "tìm được phần tử hôm nay" mà là **hôm sau dev đổi giao diện vẫn tìm được**. Hệ thống chấm bằng cách đổi giao diện 9 kiểu rồi chạy lại XPath của bạn, nên mỗi nguyên tắc dưới đây đều có một phép thử tương ứng.

:::note Nguồn của các nguyên tắc
Đa phần là quy tắc của chính khóa Coach (Study Guide, các mã XP001…XP015). Chỗ nào là quy ước riêng của khóa (không phải ai cũng theo ngoài đời) thì có ghi chú.
:::


## Công thức nền

| Cần | Viết | Ví dụ |
|---|---|---|
| tìm ở bất kỳ đâu | `//` | `//input` |
| lọc theo thuộc tính | `[@attr = "giá trị"]` | `//input[@name = "username"]` |
| bất kỳ tên thẻ | `*` | `//*[@id = "employeeTable"]` |
| class chứa một token | `contains(@class, "token")` | `//*[contains(@class, "spinner")]` |
| bắt đầu bằng | `starts-with(@attr, "abc")` | `//*[starts-with(@id, "menu_")]` |
| text, bỏ khoảng trắng thừa | `normalize-space() = "..."` | `//td[normalize-space() = "John"]` |
| kết hợp điều kiện | `and`, `or`, `not(...)` | `//*[@role = "alert" and not(@hidden)]` |
| lên phần tử cha | `..` hoặc `parent::*` | `//td[...]/..` |


## Thang ưu tiên chọn neo (từ tốt nhất xuống)

1. **`@id` tĩnh** (`sidenav`, `employeeTable`, `menu_item_logout`): ổn định nhất.
2. **Thuộc tính ngữ nghĩa**: `@name`, `@type`, `@placeholder`. Ví dụ ô Username: `//input[@name = "username"]`.
3. **Một token class cố định** với `contains(@class, "…")`, không bao giờ dùng cả chuỗi class.
4. **ARIA role** (`@role = "alert"`) thay cho chuỗi nhiều class dễ vỡ.
5. **Text** của phần tử, luôn bọc `normalize-space()`.
6. Với bảng/dialog: neo vào **phần tử chứa** rồi đi xuống (xem phần Scope).


## Những thứ KHÔNG nên viết (và phép thử bắt lỗi)

| Đừng | Vì sao hỏng | Thay bằng | Phép thử |
|---|---|---|---|
| `//li[3]`, `(//td)[2]` (số thứ tự) | dev thêm/đảo phần tử là lệch | neo bằng thuộc tính hoặc text | M1 đảo thứ tự, M2 chèn phần tử giống hệt trước nó |
| `/html/body/div/div/div/...` | chỉ cần bọc thêm một `<div>` là vỡ | `//` + neo ổn định | M3 bọc thêm `<div>` |
| `@id = "oxd-input-45"` (id sinh tự động) | lần tải sau số khác | `@name`, `@placeholder`, hoặc text | M4 đổi hậu tố id |
| `@class = "btn btn-primary active"` (so cả chuỗi) | thêm một class trạng thái là sai | `contains(@class, "btn-primary")` | M5 thêm class trạng thái |
| `text() = "Save"` (so text thô) | text có xuống dòng/khoảng trắng thừa | `normalize-space() = "Save"` | M6 pad khoảng trắng vào text |
| chọn theo "dòng thứ N" của bảng | dữ liệu đổi thứ tự | neo hàng bằng text của ô (xem Scope) | M7 đảo thứ tự hàng |
| tìm nút chung chung trên cả trang | có bản trùng ở nơi khác (nền, dialog ẩn) | khoanh vùng vào container trước | M8 nhân đôi control ở vùng nền |
| gắn chặt `h5`, `span`, `div`, `p` | dev đổi `h5` thành `h4` khi chỉnh CSS | `*` khi đã có neo | M9 đổi thẻ trình bày |


## Khi đã có neo, dùng `*` thay tên thẻ

```
tránh:   //div[@id = "employeeTable"]
nên:     //*[@id = "employeeTable"]
```

Lý do: tên thẻ `div`/`span`/`h5`/`p` là chi tiết **trình bày**, dễ bị đổi. Đây là quy ước của khóa (XP008); nhiều team ngoài đời vẫn viết tên thẻ cho dễ đọc, nên coi đây là cách an toàn khi theo chuẩn Coach.

**4 nhóm thẻ được giữ tên cụ thể** vì ý nghĩa của chúng ổn định:

- thẻ nghiệp vụ: `button`, `a`
- thẻ nhập liệu: `input`, `select`, `textarea`, `label`, `option`
- thẻ bảng: `table`, `tr`, `td`, `th`
- thẻ ARIA landmark: `nav`, `header`, `footer`, `main`, `aside`

Ví dụ hợp lệ: `//aside[@id = "sidenav"]`, `//button[@id = "menu_item_logout"]`, `//input[@name = "username"]`.


## Scope: tìm đúng chỗ khi có nhiều bản trùng

Ví dụ đề L3 "nút Edit trong hàng của John Smith": đừng đếm vị trí hàng. Neo vào **text của ô**, rồi đi lên hàng, rồi đi xuống nút:

```
//tr[.//*[normalize-space() = "John Smith"]]//button
```

Đọc từng khúc:
- `//tr[...]`: chọn các hàng `<tr>` thỏa điều kiện trong `[...]`.
- `.//*[normalize-space() = "John Smith"]`: bên trong hàng đó (`.//`) có phần tử nào mà text sau khi bỏ khoảng trắng thừa đúng là "John Smith".
- `//button`: từ hàng đó đi xuống tìm nút.

Hàng đổi thứ tự thì vẫn đúng (qua phép thử M7), vì không dùng số thứ tự.

**Trục (axes)** hay dùng khi cần đi ngang/lên:

| Trục | Nghĩa | Ví dụ |
|---|---|---|
| `following-sibling::` | anh em đứng sau | `//td[normalize-space() = "John"]/following-sibling::td[1]` (ô kế bên) |
| `preceding-sibling::` | anh em đứng trước | |
| `ancestor::` | tổ tiên | `//button/ancestor::tr` |
| `parent::` hoặc `..` | cha trực tiếp | |

`[1]` sau trục là chọn "cái gần nhất" theo thứ tự trục, không phải đếm vị trí trên cả trang, nên vẫn chấp nhận được khi dùng cùng trục với một neo rõ ràng.

:::warn Mẫu `//tr[...]//button` mình suy ra từ đề, chưa chạy thử trên lab
Các mẫu ở phần Scope và Trục viết từ cú pháp XPath chuẩn và mô tả đề L3 ("neo vào text rồi đi lên hàng"). Khi làm bài L3–L4 thật mình sẽ chạy thử rồi bổ sung ở đây.
:::


## Mẹo nhỏ

- Check ra **"1 of 1"** mới là đúng; "0" là sai, "5" là quá rộng.
- `normalize-space()` (không đối số) là text của chính phần tử; `.` là toàn bộ text gồm cả con cháu.
- Nháy: được dùng `'...'` hoặc `"..."`, chọn cái không trùng với nháy ngoài.
- Dùng **New Variant** để xáo trang mẫu và xem XPath của mình có bền không trước khi nộp.


## Phụ lục ngắn: giao diện XPath Lab

Trái: đề + ô nhập (Check = thử, Submit = nộp, Reveal Hint = gợi ý, **đừng dùng ở L3–L4** vì bài đó bị loại khỏi điều kiện thi). Phải trên: trang mẫu (phần tử khớp có khung chấm chấm). Phải dưới: cây HTML. Mở khóa kỳ thi M2 cần ≥ 80% bài L3–L4 làm không hint (25 bài). Kiểu định dạng: khóa còn trừ điểm nếu `=` và `,` trong predicate viết dính liền, nên viết `[@id = "x"]`, `contains(@class, "x")`.
