---
group: m2
id: m2-nguyen-tac
title: M2 · Nguyên tắc viết XPath bền
icon: pi pi-shield
summary: Chọn neo nào, cái gì dễ vỡ, scope, tên thẻ, thuật ngữ. Đọc một lần để hiểu vì sao.
---

Ghi chú từ module **XPath Lab** của Automation Coach. Mục tiêu của XPath tốt không phải "tìm được phần tử hôm nay" mà là **hôm sau dev đổi giao diện vẫn tìm được**. Hệ thống chấm bằng cách đổi giao diện 9 kiểu rồi chạy lại XPath của bạn, nên mỗi nguyên tắc dưới đây đều có một phép thử tương ứng.

:::note Hai tầng quy tắc
**Nguyên tắc chung** (ngoài đời, mục tiêu: dev sửa giao diện thì test ít phải sửa) là phần chính của trang này. **Luật riêng của Coach** (chấm điểm ở XPath Lab) có chỗ chặt hơn, được đánh dấu "[Coach]". Khi làm bài/ thi trên Coach thì theo luật Coach; khi viết test thật thì theo nguyên tắc chung.
:::

## Thang ưu tiên chọn neo (từ bền nhất xuống)

1. **Thuộc tính dành riêng cho test**: `data-testid`, `data-test`, `data-qa`. Dev cam kết không đổi, nên bền nhất. Nếu app chưa có thì **xin dev thêm** (rẻ hơn nhiều so với sửa test mỗi lần dev đổi giao diện). Trong lab Coach thường không có, nên bỏ qua bước này.
2. **`@id` tĩnh** (`sidenav`, `employeeTable`, `menu_item_logout`), miễn là id không sinh tự động.
3. **Thuộc tính ngữ nghĩa**: `@name`, `@type`, `@placeholder`, `@aria-label`, `@role`. Ví dụ ô Username: `//input[@name = "username"]`.
4. **Một token class cố định** với `contains(@class, "…")`, không dùng cả chuỗi class; và chỉ khi class đó mang nghĩa chức năng (ví dụ `spinner`), không phải class trang trí (`mt-2`, `text-lg`).
5. **Text hiển thị** (`normalize-space() = "Save"`): dễ đọc nhưng **vỡ khi đổi câu chữ hoặc đa ngôn ngữ**, nên đứng sau các neo trên.
6. Với bảng/dialog: neo vào **phần tử chứa** rồi đi xuống (xem phần Scope).

:::tip Trong Playwright thì sao?
Playwright ưu tiên locator theo vai trò/nhãn (`getByRole`, `getByLabel`, `getByTestId`) hơn XPath, vì chúng bám vào ý nghĩa của phần tử chứ không bám vào cấu trúc HTML. XPath dùng khi các cách đó không đủ (đi theo trục, bảng phức tạp).
:::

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

## Tên thẻ: nên ghi hay bỏ?

Nguyên tắc chung: **ghi tên thẻ khi tên thẻ là một phần ý nghĩa của phần tử; bỏ (dùng `*`) khi nó chỉ là cách trình bày.**

| Loại thẻ | Ví dụ | Nên |
|---|---|---|
| **Ngữ nghĩa/chức năng**: nút, link, ô nhập, bảng, landmark | `button`, `a`, `input`, `select`, `textarea`, `label`, `option`, `table`, `tr`, `td`, `th`, `nav`, `header`, `footer`, `main`, `aside` | **giữ**: dev ít khi đổi `button` thành thẻ khác, và giữ tên thẻ giúp khỏi bắt nhầm phần tử khác cùng id/text |
| **Trình bày/khung**: chỉ để chia bố cục hoặc định kiểu chữ | `div`, `span`, `p`, `h1`–`h6` | **bỏ** khi đã có neo (id/thuộc tính/text): dev hay đổi `h5` thành `h4` hay `span` thành `div` khi chỉnh CSS |

```
nên:     //button[@id = "menu_item_logout"]      (button: thẻ chức năng)
nên:     //*[@id = "employeeTable"]               (div chỉ là khung)
tránh:   //div[@id = "employeeTable"]             (bám vào thẻ trình bày)
```

**[Coach]** XP008 chấm trừ điểm nếu bạn ghi thẻ trình bày khi đã có neo; 4 nhóm thẻ ngữ nghĩa ở bảng trên được giữ.

## Quy tắc chung để ít phải sửa lại sau này

1. **Một locator chỉ mô tả một điều: phần tử này là gì.** Đừng nhét vị trí, hình dáng, cả chuỗi bố cục vào.
2. **Ngắn và tương đối**: neo ổn định ở gần phần tử rồi đi vài bước, tránh chuỗi dài `//div/div/ul/li/span` (đổi bố cục là vỡ cả chuỗi).
3. **Duy nhất**: chạy thử phải ra **đúng 1 phần tử** ("1 of 1"). Ra 0 là sai, ra nhiều là dễ chọn nhầm khi trang thêm phần tử giống nhau.
4. **Tránh thứ thay đổi theo lần chạy**: id sinh tự động, class có hậu tố số, text có thời gian/ngày/số đếm.
5. **Tránh thứ phụ thuộc dữ liệu**: số thứ tự dòng, "ô đầu tiên". Neo bằng giá trị ổn định của dòng (mã đơn, email).
6. **Khoanh vùng khi có nhiều bản giống nhau** (nút Save ở nhiều dialog): chọn container trước (`//*[@role = "dialog"]`), rồi tìm nút bên trong.
7. **Tập trung một chỗ**: đặt locator vào Page Object (một class cho một trang). Dev đổi giao diện thì chỉ sửa ở một file.
8. **Khi locator hỏng, sửa neo, đừng thêm điều kiện cho "đỡ lỗi"**: thêm `[2]` hay `and ...` chỉ che vấn đề rồi vỡ lại sau.
9. **Trao đổi với dev**: thêm `data-testid` cho các phần tử quan trọng (nút, ô nhập, vùng kết quả) là cách giảm sửa test hiệu quả nhất.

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

**`/` không có hướng.** Nó chỉ là dấu ngăn giữa hai bước, mỗi bước viết dạng `trục::thẻ`. Không ghi trục thì mặc định là `child::` (xuống con trực tiếp), nên `/input` = `/child::input`; `//input` là xuống con cháu mọi cấp. Có ghi trục thì đi theo trục đó: `/parent::*` đi **lên**, `/following-sibling::*` đi **ngang**, `/ancestor::*` đi **lên nhiều cấp**.

`[1]` sau trục là chọn "cái gần nhất" theo thứ tự trục, không phải đếm vị trí trên cả trang, nên vẫn chấp nhận được khi dùng cùng trục với một neo rõ ràng.

:::warn Mẫu `//tr[...]//button` đã chạy thử: không dùng được trên lab
Bảng trong lab là các `<div role="row">`, không có `<tr>`. Gõ `//tr[...]` ra **0 phần tử**. Phải dùng `*[@role = "row"]`. Xem mục "Đáp án đã chạy đúng" bên dưới.
:::

## Thuật ngữ XPath (Việt, Anh, nghĩa)

**Trục** tiếng Anh là **axis** (số nhiều: **axes**). Trục là "hướng đi" từ phần tử hiện tại trong cây HTML: đi lên cha, xuống con, sang anh em... Cú pháp: `tên-trục::thẻ`, ví dụ `parent::div`.

| Tiếng Anh | Tiếng Việt thường gọi | Nghĩa, ví dụ |
|---|---|---|
| **DOM** (Document Object Model) | cây HTML của trang | trang web được trình duyệt xếp thành cây các phần tử lồng nhau |
| **node** | nút | một mắt trong cây: phần tử, thuộc tính hoặc đoạn text |
| **element** | phần tử | một thẻ HTML, ví dụ `<input>` |
| **attribute** | thuộc tính | cặp `tên="giá trị"` trong thẻ: `id`, `name`, `class`... |
| **text node** | nút text | chữ nằm giữa thẻ mở và thẻ đóng |
| **tag name** | tên thẻ | `div`, `button`, `a`... |
| **XPath expression** | biểu thức XPath | cả chuỗi bạn gõ |
| **location path** | đường dẫn định vị | chuỗi các bước nối bằng `/`, chỉ ra phần tử cần tìm |
| **step** | bước | một đoạn `trục::thẻ[điều kiện]` giữa hai dấu `/` |
| **context node** | nút hiện tại | phần tử mà bước kế tiếp xuất phát từ đó |
| **absolute path** | đường dẫn tuyệt đối | bắt đầu bằng `/` từ gốc, kiểu `/html/body/div`; **dễ vỡ** |
| **relative path** | đường dẫn tương đối | bắt đầu bằng `//` hoặc `.`; nên dùng |
| **axis** | trục | hướng đi, xem bảng ngay dưới |
| **predicate** | điều kiện lọc | phần trong `[ ... ]`, ví dụ `[@id = "x"]` |
| **wildcard** | ký tự đại diện | `*` = thẻ nào cũng được |
| **function** | hàm | `contains()`, `starts-with()`, `normalize-space()`, `not()`, `text()` |
| **operator** | toán tử | `=`, `!=`, `and`, `or` |
| **node-set** | tập phần tử khớp | kết quả của biểu thức; mong đợi đúng 1 phần tử |
| **match** | khớp | phần tử nằm trong kết quả; "1 of 1" là khớp đúng 1 |

Bảng các trục nằm ở mục "Công thức nền và các trục hay gặp" phía trên.

Trong `[ ... ]`, muốn nhìn **vào trong phần tử đang xét** thì mở đầu bằng `.//`, ví dụ `button[.//*[contains(@class, 'bi-pencil')]]` = nút có icon bút chì **bên trong nó**. Nếu viết `button[//*[...]]` (không có `.`) thì `//` xuất phát từ gốc trang, điều kiện thành "cả trang có icon" và mọi nút đều thỏa.

**Thuật ngữ về cách viết locator và kiểm thử:**

| Tiếng Anh | Nghĩa |
|---|---|
| **locator** | cách để tìm phần tử (XPath, CSS, id...) |
| **anchor** (neo) | điểm tựa ổn định để bám vào: id, thuộc tính, text |
| **scope / container scoping** | khoanh vùng: tìm trong khung chứa (dialog, form) thay vì cả trang |
| **brittle / fragile** | dễ vỡ: DOM đổi chút là hỏng |
| **resilient / robust** | bền: DOM đổi nhẹ vẫn chạy |
| **flaky test** | test lúc đúng lúc sai, thường do locator hoặc chờ chưa đủ |
| **dynamic id** | id sinh tự động, mỗi lần tải khác nhau (`oxd-input-45`) |
| **positional index** | chỉ mục vị trí `[3]`; thường bị cấm |
| **mutation test** (Coach: M1 đến M9) | đổi giao diện theo 9 kiểu rồi chạy lại XPath để xem còn đúng không |
| **semantic attribute** | thuộc tính mang ý nghĩa: `name`, `type`, `role`, `aria-label` |
| **ARIA role** | thuộc tính `role` cho trình đọc màn hình: `dialog`, `alert`, `listbox`, `row` |
| **Page Object** | một class chứa mọi locator của một trang |
| **data-testid** | thuộc tính dành riêng cho test, dev cam kết không đổi |
| **variant** | bản giao diện bị xáo của lab (nút New Variant) |

## Mẹo nhỏ

- Check ra **"1 of 1"** mới là đúng; "0" là sai, "5" là quá rộng.
- `normalize-space()` (không đối số) là text của chính phần tử; `.` là toàn bộ text gồm cả con cháu.
- Nháy: được dùng `'...'` hoặc `"..."`, chọn cái không trùng với nháy ngoài.
- Dùng **New Variant** để xáo trang mẫu và xem XPath của mình có bền không trước khi nộp.

## Phụ lục ngắn: giao diện XPath Lab

Trái: đề + ô nhập (Check = thử, Submit = nộp, Reveal Hint = gợi ý, **đừng dùng ở L3–L4** vì bài đó bị loại khỏi điều kiện thi). Phải trên: trang mẫu (phần tử khớp có khung chấm chấm). Phải dưới: cây HTML. Mở khóa kỳ thi M2 cần ≥ 80% bài L3–L4 làm không hint (25 bài). Kiểu định dạng: khóa còn trừ điểm nếu `=` và `,` trong predicate viết dính liền, nên viết `[@id = "x"]`, `contains(@class, "x")`.

