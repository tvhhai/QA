# Ghi chú kinh nghiệm viết code (Automation Coach)

Tổng hợp lỗi cú pháp/cách viết rút ra từ bài thi M1 và XPath Lab (M2). Bản đọc có giao diện nằm trên web tài liệu (trang "Tóm tắt Automation Coach M1" và "XPath – kinh nghiệm viết cho bền").

---

# Phần 1. Java: lỗi gõ/cú pháp từ bài thi M1 (đạt 84%) – chỗ bị trừ điểm, đừng lặp lại

Kết quả thi: **67/80 = 84%** (PASSED ≥ 80%). Nhưng topic **Collections Map** chỉ **30%** nên bị gắn nhãn "Reteach", và hai điều kiện phụ "mọi topic ≥ 60%" và "P0 ≥ 70%" ghi ✗ 5/6.

| Câu | Điểm | Mất điểm vì | Cách tránh |
|---|---|---|---|
| Q1 `containsDuplicate` | 8/10 | gõ `Interger`, `reuturn`, `new HashSet()` thiếu `<>` | gõ chậm tên class, dùng `new HashSet<>()` |
| **Q2 `countCharacters`** | **3/10** | **thiếu `}` đóng khối `if`** → vòng `for` và `return` nằm trong `if` (không bao giờ chạy); thêm `toChartArray` và thiếu `;` | đóng ngoặc ngay khi mở; kết thúc bằng đọc lại từng `{` `}` |
| Q4 `findMinAndMax` | 8/10 | thiếu `;` sau `throw` và sau `return` | đọc lại cuối mỗi câu lệnh |
| Q5 `removeVowels` | 8/10 | gõ `StringBuider` | `StringBuilder` (có chữ **l**) |
| Q3, Q6, Q7, Q8 | 10/10 | – | – |

> **Lỗi nặng nhất: ngoặc sai chỗ**
Một dấu `}` thiếu có thể làm cả hàm hỏng logic (Q2 mất 7 điểm), nặng hơn nhiều so với gõ sai chính tả (mỗi lỗi chỉ -1). Với ô nhập là textarea nhỏ, hãy viết xong rồi **đọc lại từ trên xuống**, đếm `{` bằng `}`.

Bản đúng của cả 4 câu (chạy được, in kết quả):

```java
static Map<Character, Integer> countCharacters(String input) {
    Map<Character, Integer> result = new LinkedHashMap<>();
    if (input == null || input.isEmpty()) {
        return result;
    }                                         // <-- đóng if TẠI ĐÂY
    for (char c : input.toCharArray()) {
        result.put(c, result.getOrDefault(c, 0) + 1);
    }
    return result;
}
```
```text
{b=1, a=3, n=2}
{}
{}
```

Cách ngắn hơn: `result.merge(c, 1, Integer::sum)`. Cả 4 hàm nằm trong `02-java-basic/src/main/java/javabasic/vidu/ViDuM1Thi.java`; chạy bằng `.\tools\chay.ps1 vidum1thi`.

> **Checklist trước khi nộp code trên Coach**
1. Đếm `{` và `}` cho bằng nhau, mỗi `if`/`for` đóng đúng chỗ.
2. Mỗi câu lệnh `return` / `throw` / gán có `;`.
3. Tên class và method: `StringBuilder`, `Integer`, `toCharArray`, `HashSet<>`.
4. Có xử lý `null` / rỗng **trước** khi dùng.
5. Không để comment tiếng Việt trong code nộp (từng bị chấm sai).

---

# Phần 2. XPath (M2)

Ghi chú từ module **XPath Lab** của Automation Coach. Mục tiêu của XPath tốt không phải "tìm được phần tử hôm nay" mà là **hôm sau dev đổi giao diện vẫn tìm được**. Hệ thống chấm bằng cách đổi giao diện 9 kiểu rồi chạy lại XPath của bạn, nên mỗi nguyên tắc dưới đây đều có một phép thử tương ứng.

> **Hai tầng quy tắc**
**Nguyên tắc chung** (ngoài đời, mục tiêu: dev sửa giao diện thì test ít phải sửa) là phần chính của trang này. **Luật riêng của Coach** (chấm điểm ở XPath Lab) có chỗ chặt hơn, được đánh dấu "[Coach]". Khi làm bài/ thi trên Coach thì theo luật Coach; khi viết test thật thì theo nguyên tắc chung.

### Công thức nền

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


### Thang ưu tiên chọn neo (từ bền nhất xuống)

1. **Thuộc tính dành riêng cho test**: `data-testid`, `data-test`, `data-qa`. Dev cam kết không đổi, nên bền nhất. Nếu app chưa có thì **xin dev thêm** (rẻ hơn nhiều so với sửa test mỗi lần dev đổi giao diện). Trong lab Coach thường không có, nên bỏ qua bước này.
2. **`@id` tĩnh** (`sidenav`, `employeeTable`, `menu_item_logout`), miễn là id không sinh tự động.
3. **Thuộc tính ngữ nghĩa**: `@name`, `@type`, `@placeholder`, `@aria-label`, `@role`. Ví dụ ô Username: `//input[@name = "username"]`.
4. **Một token class cố định** với `contains(@class, "…")`, không dùng cả chuỗi class; và chỉ khi class đó mang nghĩa chức năng (ví dụ `spinner`), không phải class trang trí (`mt-2`, `text-lg`).
5. **Text hiển thị** (`normalize-space() = "Save"`): dễ đọc nhưng **vỡ khi đổi câu chữ hoặc đa ngôn ngữ**, nên đứng sau các neo trên.
6. Với bảng/dialog: neo vào **phần tử chứa** rồi đi xuống (xem phần Scope).

> **Trong Playwright thì sao?**
Playwright ưu tiên locator theo vai trò/nhãn (`getByRole`, `getByLabel`, `getByTestId`) hơn XPath, vì chúng bám vào ý nghĩa của phần tử chứ không bám vào cấu trúc HTML. XPath dùng khi các cách đó không đủ (đi theo trục, bảng phức tạp).

### Những thứ KHÔNG nên viết (và phép thử bắt lỗi)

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


### Tên thẻ: nên ghi hay bỏ?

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


### Quy tắc chung để ít phải sửa lại sau này

1. **Một locator chỉ mô tả một điều: phần tử này là gì.** Đừng nhét vị trí, hình dáng, cả chuỗi bố cục vào.
2. **Ngắn và tương đối**: neo ổn định ở gần phần tử rồi đi vài bước, tránh chuỗi dài `//div/div/ul/li/span` (đổi bố cục là vỡ cả chuỗi).
3. **Duy nhất**: chạy thử phải ra **đúng 1 phần tử** ("1 of 1"). Ra 0 là sai, ra nhiều là dễ chọn nhầm khi trang thêm phần tử giống nhau.
4. **Tránh thứ thay đổi theo lần chạy**: id sinh tự động, class có hậu tố số, text có thời gian/ngày/số đếm.
5. **Tránh thứ phụ thuộc dữ liệu**: số thứ tự dòng, "ô đầu tiên". Neo bằng giá trị ổn định của dòng (mã đơn, email).
6. **Khoanh vùng khi có nhiều bản giống nhau** (nút Save ở nhiều dialog): chọn container trước (`//*[@role = "dialog"]`), rồi tìm nút bên trong.
7. **Tập trung một chỗ**: đặt locator vào Page Object (một class cho một trang). Dev đổi giao diện thì chỉ sửa ở một file.
8. **Khi locator hỏng, sửa neo, đừng thêm điều kiện cho "đỡ lỗi"**: thêm `[2]` hay `and ...` chỉ che vấn đề rồi vỡ lại sau.
9. **Trao đổi với dev**: thêm `data-testid` cho các phần tử quan trọng (nút, ô nhập, vùng kết quả) là cách giảm sửa test hiệu quả nhất.


### Scope: tìm đúng chỗ khi có nhiều bản trùng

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

> **Mẫu `//tr[...]//button` mình suy ra từ đề, chưa chạy thử trên lab**
Các mẫu ở phần Scope và Trục viết từ cú pháp XPath chuẩn và mô tả đề L3 ("neo vào text rồi đi lên hàng"). Khi làm bài L3–L4 thật mình sẽ chạy thử rồi bổ sung ở đây.

### Mẹo nhỏ

- Check ra **"1 of 1"** mới là đúng; "0" là sai, "5" là quá rộng.
- `normalize-space()` (không đối số) là text của chính phần tử; `.` là toàn bộ text gồm cả con cháu.
- Nháy: được dùng `'...'` hoặc `"..."`, chọn cái không trùng với nháy ngoài.
- Dùng **New Variant** để xáo trang mẫu và xem XPath của mình có bền không trước khi nộp.


### Phụ lục ngắn: giao diện XPath Lab

Trái: đề + ô nhập (Check = thử, Submit = nộp, Reveal Hint = gợi ý, **đừng dùng ở L3–L4** vì bài đó bị loại khỏi điều kiện thi). Phải trên: trang mẫu (phần tử khớp có khung chấm chấm). Phải dưới: cây HTML. Mở khóa kỳ thi M2 cần ≥ 80% bài L3–L4 làm không hint (25 bài). Kiểu định dạng: khóa còn trừ điểm nếu `=` và `,` trong predicate viết dính liền, nên viết `[@id = "x"]`, `contains(@class, "x")`.