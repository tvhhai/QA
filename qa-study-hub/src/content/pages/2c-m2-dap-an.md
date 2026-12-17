---
group: m2
id: m2-dap-an
title: M2 · Đáp án L1 đến L4
icon: pi pi-check-square
summary: Bảng đáp án đã chạy đúng (gộp bài giống nhau), cách nghĩ từng mẫu, Java locator.
---

Cách dùng: đọc đề, tự gõ lại, rồi đối chiếu cột bên phải. Lỗi hay gặp và bài dài cần chú ý nằm ở trang **Lỗi hay gặp**.

## Bảng đáp án L1 đến L4 (gộp các bài chỉ khác tên) {#m2-dap-an-s1}

Dùng để ôn: đọc đề, tự gõ lại, rồi so với cột bên phải. Các bài chỉ khác tên đã gộp vào một dòng. Mọi dòng L1–L3 đạt 100/100; L3-12, L3-13, L4-02 và các bài L4 được ghi theo đáp án đã lưu trên Coach (51/51 Solved).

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
| L3-01 (L3-02, L3-06) | ô theo label "Employee Id" (L3-02 đổi tên label; L3-06 đích là `textarea` "Comments") | `//label[normalize-space() = "Employee Id"]/parent::*/following-sibling::*//input` | label và ô nằm ở hai khối anh em: label, lên cha, sang khối kế, xuống ô. Đổi `input` thành `textarea` cho L3-06 |
| L3-03 | giá trị đang chọn của "Job Title" | `//label[normalize-space() = "Job Title"]/parent::*/following-sibling::*//*[contains(@class, "oxd-select-text-input")]` | cùng mẫu L3-01, đích là div giá trị đang chọn |
| L3-04 | nút gạt "Create Login Details" | `//*[normalize-space(text()) = "Create Login Details"]/following-sibling::*//*[contains(@class, "oxd-switch-input")]` | chữ ở thẻ `p`, nút gạt nằm trong khối anh em kế sau |
| L3-05 | radio "Enabled" trong nhóm Status | `//label[normalize-space() = "Status"]/ancestor::*[contains(@class, "oxd-input-group")]//label[normalize-space() = "Enabled"]/*[contains(@class, "oxd-radio-input")]` | label "Status", lên khung nhóm, xuống label "Enabled", lấy ô tròn bên trong |
| L3-07 (L3-08) | nút Edit của dòng ID 0312 (L3-08: nút Delete của fiona.grace, đổi `bi-pencil` thành `bi-trash`) | `//*[normalize-space(text()) = "0312"]/ancestor::*[@role = "row"]//button[.//*[contains(@class, "bi-pencil")]]` | neo ô ID, lên dòng, xuống nút có icon bút chì |
| OHRM-07 (bài 31) | nút Edit của "John Smith" | `//*[@role = "table"]//*[normalize-space() = "John Smith"]/following-sibling::*[@role = "cell"]//button[@id = "pim-edit-btn-john-smith"]` | neo ô tên, sang ô anh em, xuống nút; **phải có khung bảng** |
| L3-09 (Java) | mọi ô của cột N | `//*[@role = "table"]//*[@role = "row"]/*[@role = "cell"][%s]` | `%s` là số cột; `[N]` được phép vì là cột dữ liệu |
| L3-10 (Java) | ô nhập theo label bất kỳ | `//label[normalize-space() = "%s"]/parent::*/following-sibling::*//input` | như L3-01, tên label là `%s` |
| L3-11 (Java) | nút Edit theo tên | `//*[@role = 'table']//*[normalize-space() = '%s']/ancestor::*[@role = 'row']//button[.//*[contains(@class, 'bi-pencil')]]` | như L3-07, tên là `%s` |
| L3-12 (Java) | ô theo tên nhân viên và số cột | `//*[@role = 'table']//*[normalize-space() = '%s']/ancestor::*[@role = 'row']/*[@role = 'cell'][%d]` | như L3-11 nhưng dừng ở ô: `%s` tên, `%d` số cột. Bỏ `@role = 'cell'` bị XP002; thay `ancestor::` bằng `[.//...]` bị XP010 |
| L3-13 (Java) | mục menu theo tab topbar | `//*[normalize-space() = '%s']/following-sibling::*[@role = 'menu']//*[@role = 'menuitem' and normalize-space() = '%s']` | neo tab, sang dropdown anh em, xuống menuitem. Neo bằng `span` thì bị XP008, nên dùng `*` |
| L4-02 (`XP-TAP-02`, bài 36) | radio "Male" đứng **trước** label | `//label[normalize-space() = "Male"]/preceding-sibling::input[@type = "radio"]` | trục lùi. Không viết `preceding-sibling::*//input`: trục đã trỏ đúng input, `//input` lại tìm bên trong nó nên ra 0 |
| L4-05 (`XP-TAP-05`, bài 39) | link "Laptops" trong menu hover "Point Me" | `//*[normalize-space() = "Point Me"]/following-sibling::*[contains(@class, "dropdown-content")]//a[normalize-space() = "Laptops"]` | `[...]` chỉ lọc, không đổi phần tử được chọn: muốn lấy link phải đi xuống `//a`. Bước khung cần class cụ thể, nếu chỉ `following-sibling::*` thì dính XP009 |
| L4-06 (`XP-TAP-06`, bài 40) | giá sách "Master In Java" | `//table[@id = "BookTable"]//*[normalize-space() = "Master In Java"]/following-sibling::*[normalize-space() = "2000"]` | đạt 100/100. Ngoài đời bền hơn: hàng theo tên, cột theo tiêu đề (xem mục `count()`) |
| L4 `XP-TAP-10` (bài 44) | ô CPU (%) của hàng Chrome, hàng và cột xáo mỗi lần | `//table[@id = "taskTable"]//td[normalize-space() = "Chrome"]/ancestor::tr/td[count(//table[@id = "taskTable"]//th[normalize-space() = "CPU (%)"]/preceding-sibling::th) + 1]` | neo tên, lên hàng, lấy ô ở cột có số thứ tự tính từ tiêu đề. Bản gọn: `…//td[normalize-space() = "Chrome"]/following-sibling::*[@data-metric = "cpu"]` |
| L4 `XP-TAP-01` (bài 35) | ô Name theo id tĩnh | `//input[@id = "name"]` | id tĩnh có nghĩa là bậc ưu tiên số 1 |
| L4 `XP-TAP-03` (bài 37) | checkbox "Wednesday" theo label | `//label[normalize-space() = 'Wednesday']/preceding-sibling::*` | như TAP-02, input đứng **trước** label |
| L4 `XP-TAP-04` (bài 38, Java) | nút START/STOP đổi chữ | `String.format("//button[normalize-space() = '%s']", status)` | chữ nút đổi theo trạng thái nên là tham số `%s` |
| L4 `XP-TAP-07` (bài 41) | 3 tên sách của tác giả "Mukesh" | `//*[@id = "BookTable"]//*[normalize-space() = "Mukesh"]/preceding-sibling::*` | neo ô tác giả (cột 2), lùi sang ô tên sách (cột 1) |
| L4 `XP-TAP-08` (bài 42) | checkbox của "Smartwatch" | `//*[@id = "productTable"]//*[normalize-space() = "Smartwatch"]/following-sibling::*/input[@type = "checkbox"]` | neo tên, sang ô anh em, xuống ô tick |
| L4 `XP-TAP-09` (bài 43) | ô giá của "Router" | `//*[@id = "productTable"]//*[normalize-space() = "Router"]/following-sibling::td[1]` | `td[1]` ngay sau trục là "ô kế bên gần nhất" |
| L4 `XP-TAP-11` (bài 45) | ngày "15" của tháng đang chọn | `//*[@id = "ui-datepicker-div"]//td[not(contains(@class, 'ui-datepicker-other-month'))]/a[normalize-space() = "15"]` | loại ô tháng khác bằng `not(contains(...))` |
| L4 `XP-TAP-12` (bài 46) | `<circle>` đỏ trong SVG | `//*[name() = 'svg' and //*[local-name() = 'circle']]/*[name() = 'circle']` | SVG có namespace nên viết tên thẻ bằng `name()` / `local-name()` |
| L4 `XP-TAP-13` (bài 47, Java) | ô theo tên process và tiêu đề cột | `String.format("//*[@id = 'taskTable']//td[normalize-space() = '%s']/../td[count(//table[@id = 'taskTable']//th[normalize-space() = '%s']/preceding-sibling::th) + 1]", processName, columnHeader)` | như TAP-10 nhưng cả hai là tham số |
| L4 `XP-TAP-14` (bài 48, Java) | ô theo tên process và số cột (`int`) | `String.format("//*[@id = 'taskTable']//*[normalize-space() = '%s']/../td[%d]", name, i)` | số cột đã tính sẵn ở Java nên dùng `%d` |
| L4 `XP-TAP-15` (bài 49) | ô CPU của Chrome **và** ô Memory của Firefox | `//*[@id = 'taskTable']//*[normalize-space() = "Chrome"]/../*[@data-metric = 'cpu'] \| //*[@id = 'taskTable']//*[normalize-space() = "Firefox"]/../*[@data-metric = 'memory']` | mỗi vế của `\|` là một đường đi **đầy đủ**, có hàng và cột riêng |
| L4 `XP-TAP-16` (bài 50, Java) | checkbox theo tên sản phẩm | `String.format("//*[@id = 'productTable']//*[normalize-space() = '%s']/following-sibling::*//*[@type = 'checkbox']", name)` | như TAP-08 nhưng tên là `%s` |
| L4 `XP-TAP-17` (bài 51) | checkbox "Friday" trong nhóm ngày | `//*[@id = "days-group"]//*[contains(@class, 'form-check')]//*[normalize-space() = "Friday"]/preceding-sibling::input` | khoanh vào `#days-group` rồi lùi từ label |

### Giải thích nhanh các bài L3 (đọc đề rồi nghĩ theo các bước này)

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

### Mấu chốt rút ra

1. **Label + trục**: ô nhập không có id/name thì neo vào `label`, đi `parent::*` rồi `following-sibling::*` rồi xuống ô. Mẫu này dùng cho cả input, textarea, dropdown.
2. **Dòng bảng**: neo vào text của ô, rồi **`ancestor::*[@role = "row"]`**, rồi xuống nút. Phải dùng đúng trục (`ancestor::`), nếu viết kiểu `//*[@role = "row"][.//...]` thì khớp được nhưng **bị trừ còn 50/100** (luật XP010 bắt dùng trục).
3. **Nút trong cùng một dòng giống nhau** (Edit và Delete): phân biệt bằng icon bên trong, `button[.//*[contains(@class, "bi-pencil")]]`.
4. **Scope dialog/listbox/toast**: neo vào `@role = "dialog"`, `@role = "listbox"` hoặc class của container rồi đi xuống.
5. **Dòng của bảng là `div role="row"`**, không phải `tr`.
6. **Nhóm radio/checkbox**: neo vào label của nhóm, `ancestor::` lên khung nhóm (`oxd-input-group`) rồi mới đi xuống label con. Bản đầu của L3-05 (`parent::*/following-sibling::*` rồi `//label`) bị **50/100**: dài thừa (XP011) và `//` đi xuống không có khung chứa (XP009).

### Java: viết locator có tham số (L3-09 đến L3-13)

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
- Sau `//` hoặc `/` phải có tên thẻ hoặc `*`: `//*[...]`, `/following-sibling::*[...]`, không phải `//[...]` hay `/[...]`. Điều kiện `[...]` dính liền bước, không có `/` ở giữa.
- Sau `axis::` chỉ viết tên thẻ và điều kiện. Nếu trục đã trỏ đúng phần tử đích thì dừng, đừng thêm `//input` (L4-02 ra 0 phần tử vì lỗi này).
- Neo bằng `span`, `div`, `p` bị XP008 (thẻ trình bày); neo `*` thì sạch (L3-13).
- Ô soạn Java không có nút format. Có thể xuống dòng, nhưng mình chỉ thử gõ một dòng; chưa kiểm bản nhiều dòng có được chấm hay không.
- Đi lên cha viết `/parent::*` hoặc `/..`, không viết dính `parrent..`.
- Chọn thẳng phần tử đích (nút) bằng điều kiện `button[.//*[...icon...]]` thay vì lấy icon rồi `/parent::*` (bước thừa bị XP011).


