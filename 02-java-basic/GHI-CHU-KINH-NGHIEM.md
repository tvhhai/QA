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

## M2 · Tra nhanh XPath

Trang tra nhanh, ít chữ. Giải thích sâu nằm ở trang **Nguyên tắc**; bài đã làm nằm ở trang **Đáp án**.

### Công thức nền và các trục hay gặp

Chữ in hoa (`ATTR`, `VAL`, `TEXT`, `TOKEN`) là chỗ bạn thay vào. Mỗi dòng là một mảnh, ghép lại thành XPath.

**Công thức nền**

| Cần | Viết | Ví dụ |
|---|---|---|
| tìm ở bất kỳ đâu trên trang | `//` | `//input` |
| bất kỳ tên thẻ | `*` | `//*[@id = "employeeTable"]` |
| lọc theo thuộc tính | `[@ATTR = "VAL"]` | `//input[@name = "username"]` |
| class chứa một token | `[contains(@class, "TOKEN")]` | `//*[contains(@class, "spinner")]` |
| bắt đầu bằng | `[starts-with(@ATTR, "abc")]` | `//*[starts-with(@id, "menu_")]` |
| text, bỏ khoảng trắng thừa | `[normalize-space() = "TEXT"]` | `//button[normalize-space() = "Save"]` |
| text chứa một phần | `[contains(normalize-space(), "TEXT")]` | `//*[contains(normalize-space(), "Saved")]` |
| kết hợp điều kiện | `and`, `or`, `not(...)` | `//*[@role = "option" and normalize-space() = "Admin"]` |
| chứa phần tử con bên trong | `[.//*[...]]` | `button[.//*[contains(@class, "bi-pencil")]]` |
| số thứ tự cột dữ liệu | `[N]` | `/*[@role = "cell"][3]` |
| đếm số phần tử | `count(tập)` | `count(//th[...]/preceding-sibling::th) + 1` = số thứ tự cột của tiêu đề |

**Các trục hay gặp** (cú pháp `trục::thẻ[điều kiện]`, nhớ theo họ hàng)

| Trục | Nghĩa | Hướng | Ví dụ |
|---|---|---|---|
| `child::` (mặc định, viết `/`) | con trực tiếp | xuống 1 cấp | `//form/input` |
| `descendant::` (viết `//`) | con cháu mọi cấp | xuống nhiều cấp | `//form//input` |
| `parent::` (`..`) | cha trực tiếp | lên 1 cấp | `//label/parent::*` |
| `ancestor::` | tổ tiên (cha, ông, cụ...) | lên nhiều cấp | `//td/ancestor::*[@role = "row"]` |
| `following-sibling::` | anh em đứng **sau**, cùng cha | ngang | `//label/parent::*/following-sibling::*` |
| `preceding-sibling::` | anh em đứng **trước**, cùng cha | ngang | `//label/preceding-sibling::input` |
| `self::` (`.`) | chính nó | | `.//*` = mọi con cháu bên trong nó |

Ghi nhớ nhanh:
- `/` chỉ là dấu ngăn giữa các bước, không có hướng. Hướng do **trục** quyết định.
- Sau `trục::` chỉ viết tên thẻ (hoặc `*`) và `[điều kiện]`. Không viết `/[` hay `//[`.
- Trục đã trỏ đúng phần tử đích thì dừng, đừng thêm `//input` (L4-02 ra 0 phần tử vì lỗi này).
- Nhìn vào **bên trong** phần tử đang xét thì dùng `.//` (có dấu `.`). `//` không có `.` là tìm trên cả trang.
- `[1]` ngay sau trục là "cái gần nhất theo trục", khác với đếm vị trí trên trang.

### Toán tử trong XPath 1.0 (đầy đủ)

Toán tử **không có dạng rút gọn**: `and`, `or`, `div`, `mod` là chữ, không có `&&`, `||`, `!`, `%`. Cái được **viết tắt** là các **trục và bước đi** (bảng cuối mục này), không phải toán tử.

| Nhóm | Toán tử | Nghĩa | Ví dụ | Kết quả đã chạy |
|---|---|---|---|---|
| Logic | `and` | và | `//*[@role = "option" and normalize-space() = "Admin"]` | `true() and false()` ra `false` |
| Logic | `or` | hoặc | `//*[@type = "submit" or @type = "button"]` | `true() or false()` ra `true` |
| Logic | `not(...)` | phủ định (là **hàm**, không phải toán tử) | `//input[not(@disabled)]` | |
| So sánh bằng | `=` | bằng | `[@name = "username"]` | |
| So sánh bằng | `!=` | khác | `[@type != "hidden"]` | `1 != 1` ra `false` |
| So sánh thứ tự | `<` `<=` `>` `>=` | nhỏ hơn, nhỏ hơn hoặc bằng, lớn hơn, lớn hơn hoặc bằng | `//tr[td[4] > 1000]` | `1 < 2` ra `true` |
| Cộng trừ | `+` `-` | cộng, trừ | `td[count(...) + 1]` | `7 - 2` ra `5` |
| Nhân | `*` | nhân (cùng ký hiệu với "mọi thẻ", tùy chỗ đứng) | `3 * 2` | ra `6` |
| Chia | `div` | chia (kết quả thập phân) | `7 div 2` | ra `3.5` |
| Chia dư | `mod` | phần dư | `7 mod 3` | ra `1`; hay dùng `[position() mod 2 = 0]` để lấy dòng chẵn |
| Âm | `-x` | đổi dấu | `-(3)` | ra `-3` |
| Gộp tập | `\|` | hợp của hai tập phần tử | `//button \| //input` | 360 nút + 2 ô nhập = 362 phần tử |
| Đường đi | `/` `//` | xuống con, xuống con cháu | `//form/input` | |
| Điều kiện | `[ ]` | lọc theo điều kiện hoặc số thứ tự | `input[@type = "text"]` | |

**Thứ tự ưu tiên (cao xuống thấp):** `*` `div` `mod`, rồi `+` `-`, rồi `<` `<=` `>` `>=`, rồi `=` `!=`, rồi `and`, rồi `or`. `|` và `-x` được tính trước các phép trên. Vì vậy `a or b and c` được hiểu là `a or (b and c)` (đã chạy: `true() or false() and false()` ra `true`). Trộn `and` với `or` thì **luôn đặt ngoặc** cho dễ đọc.

**Không có trong XPath 1.0:**
- `==`, `&&`, `||`, `!`, `%`, `+=`, toán tử nối chuỗi `+`: nối chuỗi dùng `concat(a, b)`.
- `//` **không** phải chia lấy phần nguyên (`7 // 2` báo lỗi cú pháp). Chia nguyên dùng `floor(7 div 2)`.
- Hàm `ends-with` (chỉ có từ XPath 2.0, trình duyệt báo lỗi), `lower-case`, `matches`. `starts-with` thì **có** (`starts-with("abc","a")` ra `true`).
- Trong Java dùng `"..."` thì `"` bên trong XPath phải escape `\"`; dùng `'...'` trong XPath cho khỏi phải escape.

**Lưu ý hay gặp:**
- `-` phải có **khoảng trắng hai bên** khi trừ (`a - 1`). Tên thẻ và thuộc tính được phép chứa dấu `-` (như `data-metric`), nên `a-1` bị hiểu là một cái tên.
- `*` là "mọi thẻ" khi đứng ở chỗ tên thẻ (`//*`), là phép nhân khi đứng giữa hai số (`3 * 2`).
- `!=` với một tập phần tử nghĩa là "**có ít nhất một** phần tử khác". Muốn "không có phần tử nào bằng" thì dùng `not(@type = "text")`, đừng dùng `@type != "text"`.
- `//button[1]` là "nút đầu tiên của **mỗi cha**" (mình chạy ra 341), còn `(//button)[1]` mới là "nút đầu tiên trên cả trang" (ra 1). Thêm ngoặc thì `[1]` áp lên cả tập.
- Dấu `<` trong tài liệu XML phải viết `&lt;`; trong chuỗi XPath ở Java hay Playwright thì viết `<` bình thường.

**Dạng viết tắt (của bước đi, không phải toán tử):**

| Viết tắt | Đầy đủ | Nghĩa |
|---|---|---|
| (bỏ trục) `div` | `child::div` | con trực tiếp (mặc định) |
| `//` | `/descendant-or-self::node()/` | con cháu mọi cấp |
| `.` | `self::node()` | chính nó |
| `..` | `parent::node()` | cha |
| `@id` | `attribute::id` | thuộc tính `id` |
| `[3]` | `[position() = 3]` | phần tử thứ 3 |
| `*` | mọi phần tử | không phân biệt tên thẻ |
| `text()` | (kiểm tra nút) | nút chữ; còn có `node()` (mọi nút) và `comment()` |

### Hàm `count()`: lấy ô theo tên cột (bảng xáo cột)

`count(tập-phần-tử)` trả về **một con số**: tập đó có bao nhiêu phần tử. Con số đặt trong `[ ... ]` thì được hiểu là "phần tử thứ đó". Dùng để hỏi bảng: "tiêu đề này đang ở cột mấy?" rồi lấy ô đúng cột ấy trong hàng cần tìm.

```
//table[@id = "taskTable"]//td[normalize-space() = "Chrome"]/ancestor::tr/td[count(//table[@id = "taskTable"]//th[normalize-space() = "CPU (%)"]/preceding-sibling::th) + 1]
```

| Bước | Viết | Làm gì |
|---|---|---|
| 1 | `//table[@id = "taskTable"]` | khoanh vào đúng bảng (XP009) |
| 2 | `//td[normalize-space() = "Chrome"]` | neo vào ô tên "Chrome" |
| 3 | `/ancestor::tr` | lên đúng hàng của Chrome (XP010: có trục) |
| 4 | `/td[ ... ]` | xuống các ô của hàng đó, chọn ô thứ N |
| 5 | `//th[normalize-space() = "CPU (%)"]` | tìm tiêu đề cột CPU |
| 6 | `/preceding-sibling::th` | các tiêu đề đứng **trước** nó |
| 7 | `count(...)` | đếm chúng, ví dụ ra 2 |
| 8 | `+ 1` | cột đầu có 0 tiêu đề phía trước, nên cộng 1: 2 + 1 = cột thứ 3 |

**Ví dụ số (chạy trên bảng thật, trang gốc).** Tiêu đề: `Name | Memory (MB) | CPU (%) | Disk (MB/s) | Network (Mbps)`.

| Phần | Ra gì |
|---|---|
| `th[normalize-space() = "CPU (%)"]` | 1 phần tử: tiêu đề "CPU (%)" |
| `/preceding-sibling::th` | 2 phần tử đứng trước: `Name`, `Memory (MB)` |
| `count(...)` | **2** |
| `count(...) + 1` | **3** |
| `td[3]` của hàng Chrome (`Chrome | 62.4 MB | 7.2% | 0.40 MB/s | 4.1 Mbps`) | **`7.2%`** |

`+ 1` vì `count` chỉ đếm tiêu đề đứng **trước**, mà vị trí cột còn tính cả chính nó. Cột đầu có 0 tiêu đề phía trước, nếu không cộng 1 thì ra `td[0]` và không có ô nào.

Nếu bảng xáo thành `Disk | CPU (%) | Name | ...` thì `count` ra 1, cộng 1 ra 2, lấy `td[2]`; hàng Chrome cũng xáo theo nên ô thứ 2 của hàng đó là ô CPU (mình chưa xáo thử trên lab). Điều kiện để đúng: tiêu đề `th` và ô `td` phải xáo **cùng một cách**. Nếu chỉ header xáo mà body không đổi thì `td[N]` sẽ lệch.

**Lên hàng: `..` hay `ancestor::tr`?** Xáo hàng hay cột không làm `..` hỏng, vì ô "Chrome" vẫn nằm trong đúng `tr` của nó. Chỗ khác nhau là khi dev bọc thêm thẻ quanh chữ (`<td><span>Chrome</span></td>`): neo khớp `span` thì `..` chỉ lên tới ô, còn `ancestor::tr` vẫn lên đúng hàng. Trên bài này `..` Check vẫn 1/1, không cảnh báo, nhưng bài lấy điểm nên giữ `ancestor::tr` cho bền.

Ý tưởng: thứ tự cột bị xáo thì con số tự đổi theo. XP002 (cấm `[N]` cứng) không trừ điểm vì N ở đây được **tính ra**, không gõ cứng.

Bản gọn khi ô có thuộc tính ổn định: `//table[@id = "taskTable"]//td[normalize-space() = "Chrome"]/following-sibling::*[@data-metric = "cpu"]`. Cả hai bản Check đều 1/1, không cảnh báo (chưa Submit). Bản `count()` dùng được cho mọi bảng và an toàn hơn khi Submit thử 9 biến thể DOM; bản `data-metric` ngắn hơn nhưng phụ thuộc dev giữ thuộc tính đó.

Thực tế: có id hoặc `data-testid` thì dùng thẳng. Không có thì hàng theo tên, cột theo tiêu đề như trên. Đừng dùng `[4]` cứng hay chính giá trị cần lấy làm điều kiện tìm.

## M2 · Nguyên tắc viết XPath bền

Ghi chú từ module **XPath Lab** của Automation Coach. Mục tiêu của XPath tốt không phải "tìm được phần tử hôm nay" mà là **hôm sau dev đổi giao diện vẫn tìm được**. Hệ thống chấm bằng cách đổi giao diện 9 kiểu rồi chạy lại XPath của bạn, nên mỗi nguyên tắc dưới đây đều có một phép thử tương ứng.

> **Hai tầng quy tắc**
> **Nguyên tắc chung** (ngoài đời, mục tiêu: dev sửa giao diện thì test ít phải sửa) là phần chính của trang này. **Luật riêng của Coach** (chấm điểm ở XPath Lab) có chỗ chặt hơn, được đánh dấu "[Coach]". Khi làm bài/ thi trên Coach thì theo luật Coach; khi viết test thật thì theo nguyên tắc chung.

### Thang ưu tiên chọn neo (từ bền nhất xuống)

1. **Thuộc tính dành riêng cho test**: `data-testid`, `data-test`, `data-qa`. Dev cam kết không đổi, nên bền nhất. Nếu app chưa có thì **xin dev thêm** (rẻ hơn nhiều so với sửa test mỗi lần dev đổi giao diện). Trong lab Coach thường không có, nên bỏ qua bước này.
2. **`@id` tĩnh** (`sidenav`, `employeeTable`, `menu_item_logout`), miễn là id không sinh tự động.
3. **Thuộc tính ngữ nghĩa**: `@name`, `@type`, `@placeholder`, `@aria-label`, `@role`. Ví dụ ô Username: `//input[@name = "username"]`.
4. **Một token class cố định** với `contains(@class, "…")`, không dùng cả chuỗi class; và chỉ khi class đó mang nghĩa chức năng (ví dụ `spinner`), không phải class trang trí (`mt-2`, `text-lg`).
5. **Text hiển thị** (`normalize-space() = "Save"`): dễ đọc nhưng **vỡ khi đổi câu chữ hoặc đa ngôn ngữ**, nên đứng sau các neo trên.
6. Với bảng/dialog: neo vào **phần tử chứa** rồi đi xuống (xem phần Scope).

> **Trong Playwright thì sao?**
> Playwright ưu tiên locator theo vai trò/nhãn (`getByRole`, `getByLabel`, `getByTestId`) hơn XPath, vì chúng bám vào ý nghĩa của phần tử chứ không bám vào cấu trúc HTML. XPath dùng khi các cách đó không đủ (đi theo trục, bảng phức tạp).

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

`[1]` sau trục là chọn "cái gần nhất" theo thứ tự trục, không phải đếm vị trí trên cả trang, nên vẫn chấp nhận được khi dùng cùng trục với một neo rõ ràng.

> **Mẫu `//tr[...]//button` đã chạy thử: không dùng được trên lab**
> Bảng trong lab là các `<div role="row">`, không có `<tr>`. Gõ `//tr[...]` ra **0 phần tử**. Phải dùng `*[@role = "row"]`. Xem mục "Đáp án đã chạy đúng" bên dưới.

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

### Mẹo nhỏ

- Check ra **"1 of 1"** mới là đúng; "0" là sai, "5" là quá rộng.
- `normalize-space()` (không đối số) là text của chính phần tử; `.` là toàn bộ text gồm cả con cháu.
- Nháy: được dùng `'...'` hoặc `"..."`, chọn cái không trùng với nháy ngoài.
- Dùng **New Variant** để xáo trang mẫu và xem XPath của mình có bền không trước khi nộp.

### Phụ lục ngắn: giao diện XPath Lab

Trái: đề + ô nhập (Check = thử, Submit = nộp, Reveal Hint = gợi ý, **đừng dùng ở L3–L4** vì bài đó bị loại khỏi điều kiện thi). Phải trên: trang mẫu (phần tử khớp có khung chấm chấm). Phải dưới: cây HTML. Mở khóa kỳ thi M2 cần ≥ 80% bài L3–L4 làm không hint (25 bài). Kiểu định dạng: khóa còn trừ điểm nếu `=` và `,` trong predicate viết dính liền, nên viết `[@id = "x"]`, `contains(@class, "x")`.

## M2 · Đáp án L1 đến L4

Cách dùng: đọc đề, tự gõ lại, rồi đối chiếu cột bên phải. Lỗi hay gặp và bài dài cần chú ý nằm ở trang **Lỗi hay gặp**.

### Bảng đáp án L1 đến L4 (gộp các bài chỉ khác tên)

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

#### Java: viết locator có tham số (L3-09 đến L3-13)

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

## M2 · Lỗi hay gặp và bài dài

Tổng hợp từ các bài đã làm. Đọc trang này trước khi thi lại, nhìn nhanh bảng **Lỗi hay gặp** rồi **Dạng bài dài**.

### Quy trình 5 bước viết một XPath

1. **Chọn neo**: ưu tiên `id` tĩnh, rồi thuộc tính (`name`, `type`, `role`), rồi chữ (`normalize-space()`), rồi 1 token class.
2. **Khoanh khung** nếu chữ hoặc class xuất hiện nhiều chỗ: `table`, `form`, `@role = "dialog"`, `@role = "listbox"`, `header`, `footer`, `#id`.
3. **Đi bằng trục** từ neo tới đích: `following-sibling::`, `preceding-sibling::`, `ancestor::`, rồi xuống bằng `//`.
4. **Bước cuối phải là phần tử cần lấy.** Điều kiện trong `[ ... ]` chỉ để lọc, không đổi phần tử được chọn.
5. **Check** phải ra **1 of 1** (hoặc đúng số phần tử đề nói) và **không có cảnh báo** `XPnnn`. Bấm **New Variant** để xem có bền không rồi mới nộp.

### Lỗi hay gặp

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

### Dạng bài dài, phức tạp: cần chú ý gì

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

### Từ bài thi M2 (86%, đạt)

| Câu | Điểm | Nguyên nhân mất điểm | Sửa |
|---|---|---|---|
| Q6 "Admin" trong listbox | 2.5/5 | `//` toàn trang (XP009 -2), thiếu khoảng trắng (XP012 -0.5) | `//*[@role = "listbox"]//*[@role = "option" and normalize-space() = "Admin"]` |
| Q7 Job Title (giá trị đang chọn) | 0/5 | lấy lớp bọc ngoài thay vì phần tử có class `oxd-select-text-input`; dùng chữ "QA Lead" làm điều kiện; `div` cụ thể (XP008); thiếu khoảng trắng (XP012) | `//label[normalize-space() = "Job Title"]/parent::*/following-sibling::*//*[contains(@class, "oxd-select-text-input")]` |
| Các câu còn lại | 4.8/5 | lỗi nhỏ về cách viết | giữ khoảng trắng quanh `=` |

Cách rút ra: hai câu mất nhiều nhất đều là **sai node đích** hoặc **thiếu khung**, không phải sai cú pháp. Trước khi nộp hãy tự hỏi "bước cuối của mình có đúng là phần tử đề muốn lấy không, và đã khoanh khung chưa?".

### Danh sách kiểm trước khi nộp

- Check ra đúng số phần tử đề nói, và **Exact target match**.
- Không còn cảnh báo `XPnnn` nào.
- Không có `td[3]`, `[N]` trần, id động (`oxd-input-695`).
- Có khung (`table`, `form`, `@role`, `#id`) khi chữ có thể xuất hiện nhiều nơi.
- Khoảng trắng hai bên `=` và sau `,`.
- Bước cuối là phần tử đích, không phải khung hay lớp bọc.
- Với Java: đủ đối số, đúng `%s` hoặc `%d`, không comment.

