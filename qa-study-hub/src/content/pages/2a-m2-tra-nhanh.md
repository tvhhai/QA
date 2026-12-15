---
group: m2
id: m2-tra-nhanh
title: M2 · Tra nhanh XPath
icon: pi pi-bolt
summary: Mở khi cần viết nhanh: công thức nền, các trục, toán tử, hàm count().
---

Trang tra nhanh, ít chữ. Giải thích sâu nằm ở trang **Nguyên tắc**; bài đã làm nằm ở trang **Đáp án**.

## Công thức nền và các trục hay gặp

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

## Toán tử trong XPath 1.0 (đầy đủ)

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

## Hàm `count()`: lấy ô theo tên cột (bảng xáo cột)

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

