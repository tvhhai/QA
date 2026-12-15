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


### Thuật ngữ XPath (Việt, Anh, nghĩa)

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

**Các trục hay gặp** (nhớ theo quan hệ họ hàng):

| Tiếng Anh | Nghĩa | Hướng |
|---|---|---|
| `child::` (mặc định) | con trực tiếp | xuống 1 cấp |
| `descendant::` (`//`) | con cháu mọi cấp | xuống nhiều cấp |
| `parent::` (`..`) | cha trực tiếp | lên 1 cấp |
| `ancestor::` | cha, ông, cụ... (tổ tiên) | lên nhiều cấp |
| `following-sibling::` | anh em đứng **sau**, cùng cha | ngang |
| `preceding-sibling::` | anh em đứng **trước**, cùng cha | ngang |
| `following::` | mọi phần tử đứng sau trong tài liệu | sau |
| `self::` (`.`) | chính nó | |
| `.//*` | mọi con cháu **bên trong phần tử hiện tại** (dấu `.` đặt điểm xuất phát tại đó) | xuống nhiều cấp |
| `//*` (không có `.`) | mọi phần tử **trên toàn trang** (xuất phát từ gốc) | cả trang |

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

**`/` không có hướng.** Nó chỉ là dấu ngăn giữa hai bước, mỗi bước viết dạng `trục::thẻ`. Không ghi trục thì mặc định là `child::` (xuống con trực tiếp), nên `/input` = `/child::input`; `//input` là xuống con cháu mọi cấp. Có ghi trục thì đi theo trục đó: `/parent::*` đi **lên**, `/following-sibling::*` đi **ngang**, `/ancestor::*` đi **lên nhiều cấp**.

**Trục (axes)** hay dùng khi cần đi ngang/lên:

| Trục | Nghĩa | Ví dụ |
|---|---|---|
| `following-sibling::` | anh em đứng sau | `//td[normalize-space() = "John"]/following-sibling::td[1]` (ô kế bên) |
| `preceding-sibling::` | anh em đứng trước | |
| `ancestor::` | tổ tiên | `//button/ancestor::tr` |
| `parent::` hoặc `..` | cha trực tiếp | |

`[1]` sau trục là chọn "cái gần nhất" theo thứ tự trục, không phải đếm vị trí trên cả trang, nên vẫn chấp nhận được khi dùng cùng trục với một neo rõ ràng.

> **Mẫu `//tr[...]//button` đã chạy thử: không dùng được trên lab**
Bảng trong lab là các `<div role="row">`, không có `<tr>`. Gõ `//tr[...]` ra **0 phần tử**. Phải dùng `*[@role = "row"]`. Xem mục "Đáp án đã chạy đúng" bên dưới.


### Đáp án đã chạy đúng trên lab (L1–L3, đều 100/100)

Dùng để ôn: đọc đề, tự gõ lại, rồi so với cột bên phải.

| Bài | Đề tóm tắt | XPath | Cách nghĩ |
|---|---|---|---|
| L1-04 (và L1-05) | ô Username (Password đổi `name`) | `//input[@name = "username"]` | thuộc tính `name` ổn định, ghi thẻ `input` vì là ô nhập |
| L1-06 | nút Login | `//button[@type = "submit"]` | nút đăng nhập có `type="submit"` |
| L1-07 | ô search ở sidebar | `//input[@placeholder = "Search"]` | ô chỉ có placeholder là dấu hiệu duy nhất |
| L1-08 | spinner | `//*[contains(@class, "spinner-container")]` | lấy 1 token class chức năng; thẻ là `div` (trình bày) nên dùng `*` |
| L1-09 | banner lỗi | `//*[@role = "alert"]` | banner lỗi có `role="alert"`, không dùng chuỗi class dài |
| L1-10 | dropdown user | `//*[contains(@class, "oxd-userdropdown-tab")]` | 1 token class cố định, thẻ `span` nên dùng `*` |
| L2-01 | "Forgot your password?" | `//*[normalize-space(text()) = "Forgot your password?"]` | `normalize-space` bỏ khoảng trắng/xuống dòng; `*` vì dev có thể đổi `p` thành `span` |
| L2-02 | link trong footer | `//footer//a[normalize-space() = "OrangeHRM, Inc"]` | cùng chữ xuất hiện nhiều nơi, khoanh vào `footer` trước |
| L2-03 | breadcrumb "PIM" ở header | `//header//*[normalize-space(text()) = "PIM"]` | "PIM" có cả ở sidebar, khoanh vào `header` |
| L2-04 | menu "PIM" ở sidebar | `//*[@id = "sidenav"]//a[normalize-space() = "PIM"]` | khoanh vào `#sidenav` để không lẫn với breadcrumb |
| L2-05 | tab "Employee List" | `//header//a[normalize-space() = "Employee List"]` | khoanh vào `header`, chọn link theo text |
| L2-06 | tiêu đề dialog | `//*[@role = "dialog"]//*[normalize-space(text()) = "Confirm Leave Assignment"]` | có nhiều "title", chỉ lấy cái nằm trong dialog |
| L2-07 | nút Save trong dialog | `//*[@role = "dialog"]//button[normalize-space() = "Save"]` | có 2 nút Save, chỉ lấy nút trong dialog |
| L2-08 | nội dung toast | `//*[contains(@class, "oxd-toast")]//*[normalize-space(text()) = "Successfully Saved"]` | khoanh vào container toast rồi lấy text |
| L2-09 | option "Admin" trong listbox | `//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]` | "Admin" xuất hiện nhiều nơi, lấy đúng cái là `option` trong `listbox` |
| L2-10 | ô First Name trong form | `//form//input[@name = "firstName"]` | khoanh vào `form`, dùng `name` thay vì `@value` (value thay đổi) |
| L3-01 (và L3-02) | ô theo label "Employee Id" (L3-02 đổi tên label) | `//label[normalize-space() = "Employee Id"]/parent::*/following-sibling::*//input` | label và ô nằm ở hai khối anh em: label, lên cha, sang khối kế, xuống input |
| L3-03 | giá trị đang chọn của "Job Title" | `//label[normalize-space() = "Job Title"]/parent::*/following-sibling::*//*[contains(@class, "oxd-select-text-input")]` | cùng mẫu L3-01 nhưng đích là div giá trị đang chọn (class `oxd-select-text-input`) |
| L3-04 | nút gạt "Create Login Details" | `//*[normalize-space(text()) = "Create Login Details"]/following-sibling::*//*[contains(@class, "oxd-switch-input")]` | chữ ở thẻ `p`, nút gạt nằm trong khối anh em kế sau |
| L3-05 | radio "Enabled" trong nhóm Status | `//label[normalize-space() = "Status"]/ancestor::*[contains(@class, "oxd-input-group")]//label[normalize-space() = "Enabled"]/*[contains(@class, "oxd-radio-input")]` | label "Status", lên khung nhóm, xuống label "Enabled", lấy ô tròn bên trong |
| L3-06 | textarea "Comments" | `//label[normalize-space() = "Comments"]/parent::*/following-sibling::*//textarea` | cùng mẫu L3-01, đích là `textarea` |
| L3-07 | nút Edit của dòng ID 0312 | `//*[normalize-space(text()) = "0312"]/ancestor::*[@role = "row"]//button[.//*[contains(@class, "bi-pencil")]]` | neo ô ID, lên dòng, xuống nút có icon bút chì |
| L3-08 | nút Delete của dòng fiona.grace | `//*[normalize-space(text()) = "fiona.grace"]/ancestor::*[@role = "row"]//button[.//*[contains(@class, "bi-trash")]]` | như L3-07 nhưng icon thùng rác |
| L3-09 | (Java) mọi ô của cột N | xem phần Java bên dưới | Java trả về chuỗi XPath, `%s` là số cột |
| L3-10 | (Java) ô nhập theo label bất kỳ | `//label[normalize-space() = "%s"]/parent::*/following-sibling::*//input` | như L3-01 nhưng tên label là tham số `%s` |
| L3-11 | (Java) nút Edit theo tên | `//*[@role = 'table']//*[normalize-space() = '%s']/ancestor::*[@role = 'row']//button[.//*[contains(@class, 'bi-pencil')]]` | như L3-07 nhưng tên là `%s` |
| OHRM-07 (bài 31) | nút Edit của "John Smith" | `//*[@role = "table"]//*[normalize-space() = "John Smith"]/following-sibling::*[@role = "cell"]//button[@id = "pim-edit-btn-john-smith"]` | neo ô tên, sang ô anh em, xuống nút; **phải có khung bảng** |

#### Giải thích nhanh các bài L3 (đọc đề rồi nghĩ theo các bước này)

**Mẫu A: ô nhập theo nhãn (L3-01, 02, 03, 06).** Đề: ô không có id/name/placeholder, chỉ có nhãn nằm bên cạnh.
Trong HTML, `label` và ô nằm ở **hai khối anh em**:
```
<div> <label>Employee Id</label> </div>     <- khối nhãn
<div> <input> </div>                        <- khối ô
```
Cách giải: tìm label bằng text, `parent::*` lên khối nhãn, `following-sibling::*` sang khối kế, `//input` xuống ô. Đích khác (textarea, div giá trị chọn) thì chỉ đổi phần cuối.

**Mẫu B: nút gạt (L3-04).** Chữ "Create Login Details" nằm ở `p`, nút gạt ở khối anh em ngay sau. Chỉ cần `following-sibling::*` rồi xuống phần tử có class `oxd-switch-input`.

**Mẫu C: nhóm radio (L3-05).** Hai lựa chọn Enabled/Disabled nằm trong cùng một khung nhóm. Neo vào label "Status", `ancestor::` lên khung nhóm, xuống label "Enabled", lấy ô tròn bên trong. Nếu viết thiếu khung nhóm sẽ bị lỗi XP009; viết dư bước `parent::`/`following-sibling::` bị lỗi XP011.

**Mẫu D: nút trong dòng bảng (L3-07, 08).** Nhiều dòng đều có nút giống nhau. Cách giải: neo vào **text của ô** (mã ID hay username), `ancestor::*[@role = "row"]` lên **đúng dòng đó**, rồi xuống nút. Mỗi dòng có Edit và Delete, nên thêm điều kiện icon (`bi-pencil` hoặc `bi-trash`) để chọn đúng 1 nút. Bản ngắn hơn cho L3-07 cũng được **100/100** (bạn tự làm): `//*[normalize-space(text()) = "0312"]/ancestor::*[@role = "row"]//button[@id = "pim-edit-btn-rebecca"]`. Dùng được vì id nút là id tĩnh có nghĩa, nên không cần xét icon. Lưu ý id này chứa tên người trong dòng, nên nếu dữ liệu đổi tên thì id đổi theo; bản dùng icon (`bi-pencil`) không bị vậy. L3-08 cũng vậy: `.../ancestor::*[@role = "row"]//button[@id = "admin-delete-btn-fiona"]` Check ra 1 phần tử, không báo lỗi (mình chỉ Check, chưa Submit bản này).

**Còn các bài label (L3-01 đến L3-06) thì sao?** Mình đã đối chiếu HTML: L3-01 và L3-02 chỉ có id động (`oxd-input-695`, `leave-emp-autocomplete-791`), bắt buộc đi theo label + trục. L3-03, 04, 05, 06 có id tĩnh (`job-title-selected-value`, `create-login-details-switch`, `status-radio-enabled-span`, `leave-comments-textarea`), nhưng viết thẳng `//textarea[@id = "leave-comments-textarea"]` thử Check ở L3-06 thì khớp 1 phần tử mà **vẫn bị luật XP010** (bài này bắt neo vào label rồi đi bằng trục). Nên các bài label giữ cách label + trục như đã làm; không có bản ngắn hơn đúng luật. L3-03, 04, 05 mình chưa Check riêng bản id-only, suy theo L3-06.

**Mẫu E: Java (L3-09).** Đề cần một hàm nhận số cột trả về XPath. Chữ `%s` trong chuỗi là chỗ điền số, `String.format` thay vào. Số thứ tự `[2]` bình thường bị cấm, nhưng ở đây là ngoại lệ được phép vì đề yêu cầu "cột thứ N".

#### Mấu chốt rút ra

1. **Label + trục**: ô nhập không có id/name thì neo vào `label`, đi `parent::*` rồi `following-sibling::*` rồi xuống ô. Mẫu này dùng cho cả input, textarea, dropdown.
2. **Dòng bảng**: neo vào text của ô, rồi **`ancestor::*[@role = "row"]`**, rồi xuống nút. Phải dùng đúng trục (`ancestor::`), nếu viết kiểu `//*[@role = "row"][.//...]` thì khớp được nhưng **bị trừ còn 50/100** (luật XP010 bắt dùng trục).
3. **Nút trong cùng một dòng giống nhau** (Edit và Delete): phân biệt bằng icon bên trong, `button[.//*[contains(@class, "bi-pencil")]]`.
4. **Scope dialog/listbox/toast**: neo vào `@role = "dialog"`, `@role = "listbox"` hoặc class của container rồi đi xuống.
5. **Dòng của bảng là `div role="row"`**, không phải `tr`.
6. **Nhóm radio/checkbox**: neo vào label của nhóm, `ancestor::` lên khung nhóm (`oxd-input-group`) rồi mới đi xuống label con. Bản đầu của L3-05 (`parent::*/following-sibling::*` rồi `//label`) bị **50/100**: dài thừa (XP011) và `//` đi xuống không có khung chứa (XP009).

#### Java: viết locator có tham số (L3-09, 10, 11)

Đề yêu cầu một phương thức Java trả về XPath, dùng `String.format` với `%s`. Ô soạn thảo là textarea, **gõ trên một dòng, không để comment**, Ctrl+Enter để kiểm tra:

```java
public static String allValuesOfSpecificColumnInTable(String columnIndex) {
    return String.format("//*[@role = \"table\"]//*[@role = \"row\"]/*[@role = \"cell\"][%s]", columnIndex);
}
```

Với tham số cột = `2` ra 3/3 phần tử, đúng đề. Dùng số thứ tự ở đây là ngoại lệ được phép (cột dữ liệu, "data-index"). Check khớp 3/3.

L3-10: tham số là tên label.

```java
public static String specificInputField(String label) {
    return String.format("//label[normalize-space() = \"%s\"]/parent::*/following-sibling::*//input", label);
}
```

L3-11: tham số là tên nhân viên. Trong chuỗi Java dùng nháy đơn trong XPath cho khỏi phải escape.

```java
public static String employeeEditButtonByName(String name) {
    return String.format("//*[@role = 'table']//*[normalize-space() = '%s']/ancestor::*[@role = 'row']//button[.//*[contains(@class, 'bi-pencil')]]", name);
}
```

Lỗi hay gặp khi viết hàm Java locator:
- Mỗi `%s` phải có một đối số tương ứng trong `String.format`.
- `%s` nằm **trong dấu nháy** của XPath: `"%s"` hoặc `'%s'`, không để trần.
- XPath 1.0 **không có `+` để nối chuỗi**, dùng `concat(...)` hoặc truyền đủ `%s`.
- XPath 1.0 **không có hàm lowercase**: đổi chữ thường ở Java bằng `name.toLowerCase()`, hoặc dùng `translate(...)`.
- Sau `//` phải có tên thẻ hoặc `*`: `//*[...]`, không phải `//[...]`.
- Đi lên cha viết `/parent::*` hoặc `/..`, không viết dính `parrent..`.
- Chọn thẳng phần tử đích (nút) bằng điều kiện `button[.//*[...icon...]]` thay vì lấy icon rồi `/parent::*` (bước thừa bị XP011).

### Còn dang dở (làm tiếp lần sau)

- **L3-09** (Java): đã nộp (cổng thi đếm được 9/25).
- **L3-10, L3-11, OHRM-07 (bài 30, 32, 31)**: mình mới Check khớp, không Submit. Cần vào nộp.
- Còn từ **bài 33** đến L4 và 17 bài Automation Testing Practice (tổng 51 bài, đã Solved 29).
- Cổng thi M2: **9/25** bài L3–L4 không hint. Không dùng Reveal Hint.


### Mẹo nhỏ

- Check ra **"1 of 1"** mới là đúng; "0" là sai, "5" là quá rộng.
- `normalize-space()` (không đối số) là text của chính phần tử; `.` là toàn bộ text gồm cả con cháu.
- Nháy: được dùng `'...'` hoặc `"..."`, chọn cái không trùng với nháy ngoài.
- Dùng **New Variant** để xáo trang mẫu và xem XPath của mình có bền không trước khi nộp.


### Phụ lục ngắn: giao diện XPath Lab

Trái: đề + ô nhập (Check = thử, Submit = nộp, Reveal Hint = gợi ý, **đừng dùng ở L3–L4** vì bài đó bị loại khỏi điều kiện thi). Phải trên: trang mẫu (phần tử khớp có khung chấm chấm). Phải dưới: cây HTML. Mở khóa kỳ thi M2 cần ≥ 80% bài L3–L4 làm không hint (25 bài). Kiểu định dạng: khóa còn trừ điểm nếu `=` và `,` trong predicate viết dính liền, nên viết `[@id = "x"]`, `contains(@class, "x")`.
