---
group: m2
id: m2-tra-nhanh
title: M2 · XPath: tra nhanh và nguyên tắc
icon: pi pi-bolt
summary: XPath là cách mô tả phần tử cần tìm trên trang web. Thử chọn đúng nút Lưu khi hai khu vực có nút giống hệt nhau.
---

Bạn muốn đổi tên trong **Hồ sơ**. Trang còn có phần **Thanh toán** cũng có nút **Lưu**. Bạn nhìn vị trí để phân biệt. Muốn máy chọn đúng, hãy mô tả cả nơi chứa nút và chữ trên nút. Bấm lần lượt 5 bước dưới đây.

::xpath-lab intro | Tìm nút Lưu trong Hồ sơ

## Công thức nền {#m2-tra-nhanh-s1}

### Đọc một câu XPath từ trái sang phải

```xpath
//section[@id='profile']/button[.='Lưu']
```

1. **Tìm vùng.** Trong HTML, `<section id="profile">` mở một vùng và `</section>` đóng vùng ấy. `//section` tìm các vùng này ở mọi độ sâu.
2. **Lọc vùng.** Ngoặc vuông nghĩa là “chỉ giữ lại nếu…”. `@id` đọc thuộc tính tên là `id` trên từng thẻ. Dấu nháy bao lấy giá trị cần so sánh. `[@id='profile']` giữ vùng Hồ sơ.
3. **Đi xuống một cấp.** `/button` chọn những nút nằm trực tiếp trong vùng vừa giữ. Nếu nút được bọc thêm bằng `<div>`, thử `//button` sau điều kiện của vùng để tìm sâu hơn.
4. **Lọc theo chữ.** `.` là nút đang xét. Khi so sánh với chuỗi, XPath dùng cả chữ bên trong thẻ con. `[.='Lưu']` loại nút Hủy. Nếu HTML có xuống dòng, thử `[normalize-space(.)='Lưu']`.

XPath chỉ **tìm**. Việc bấm nút là bước khác. Khi kiểm thử, hãy nhìn xem có đúng **một** kết quả và nó có nằm đúng khu vực không. Một kết quả vẫn có thể là nút Lưu của Thanh toán.

:::quiz Muốn hủy thay đổi trong Thanh toán, cần sửa gì ở bước 5?
- [ ] Chỉ đổi Lưu thành Hủy | Vẫn đang ở Hồ sơ. Hãy xem thuộc tính id của vùng.
- [ ] Chỉ đổi profile thành billing | Đúng khu vực nhưng vẫn chọn nút Lưu.
- [x] Đổi profile thành billing và Lưu thành Hủy | Sửa cả điều kiện của vùng lẫn điều kiện của nút. Hãy thử nhập lại ở trên.
:::

:::js Nếu bạn đã biết JavaScript
`document.querySelectorAll('#profile > button')` tìm cùng hai nút với `//section[@id="profile"]/button` trên trang mẫu. Muốn lọc theo chữ, JS có thể dùng `Array.from(buttons).filter(b => b.textContent === "Lưu")`. XPath đặt điều kiện ngay sau tên thẻ. Vị trí đầu tiên trong XPath là `[1]`, còn mảng JS dùng `[0]`.
:::

### Tra nhanh khi tự viết

Lần đầu học, chỉ cần thử **DOM**, **phạm vi tìm** và **gỡ lỗi** trong mục lục. Khi cần đi từ nhãn sang ô nhập, mở **Bản đồ 13 trục**. Các phòng thử ở dưới dùng XPath 1.0 của trình duyệt. Hàm như `matches()` và `ends-with()` thuộc phiên bản mới hơn.

Chữ in hoa (`ATTR`, `VAL`, `TEXT`, `TOKEN`) là chỗ bạn thay vào. Mỗi dòng là một mảnh, ghép lại thành XPath.

| Cần | Viết | Ví dụ |
|---|---|---|
| tìm ở bất kỳ đâu trên trang | `//` | `//input` |
| bất kỳ tên thẻ | `*` | `//*[@id = "employeeTable"]` |
| lọc theo thuộc tính | `[@ATTR = "VAL"]` | `//input[@name = "username"]` |
| class chứa một đoạn chữ | `[contains(@class, "TOKEN")]` | `//*[contains(@class, "spinner")]` |
| class có đúng tên, tránh nhầm spinner với spinner-old | `contains(concat(" ", normalize-space(@class), " "), " spinner ")` | `//*[contains(concat(" ", normalize-space(@class), " "), " spinner ")]` |
| bắt đầu bằng | `[starts-with(@ATTR, "abc")]` | `//*[starts-with(@id, "menu_")]` |
| text, bỏ khoảng trắng thừa | `[normalize-space() = "TEXT"]` | `//button[normalize-space() = "Save"]` |
| text chứa một phần | `[contains(normalize-space(), "TEXT")]` | `//*[contains(normalize-space(), "Saved")]` |
| kết hợp điều kiện | `and`, `or`, `not(...)` | `//*[@role = "option" and normalize-space() = "Admin"]` |
| chứa phần tử con bên trong | `[.//*[...]]` | `button[.//*[contains(@class, "bi-pencil")]]` |
| số thứ tự cột dữ liệu | `[N]` | `/*[@role = "cell"][3]` |
| đếm số phần tử | `count(tập)` | `count(//th[...]/preceding-sibling::th) + 1` = số thứ tự cột của tiêu đề |

Ghi nhớ nhanh:
- `/` chỉ là dấu ngăn giữa các bước, không có hướng. Hướng do **trục** quyết định.
- Sau `trục::` viết tên thẻ hoặc phép thử như `*`, `text()`, rồi có thể thêm `[điều kiện]`. Không viết `/[` hay `//[`.
- Trục đã trỏ đúng phần tử đích thì dừng, đừng thêm `//input` (L4-02 ra 0 phần tử vì lỗi này).
- Nhìn vào **bên trong** phần tử đang xét thì dùng `.//` (có dấu `.`). `//` không có `.` là tìm trên cả trang.
- `[1]` ngay sau trục là "cái gần nhất theo trục", khác với đếm vị trí trên trang.

## DOM là cây node: hiểu trước khi viết XPath {#m2-tra-nhanh-s2}

XPath **không đọc chuỗi HTML**. Trình duyệt đọc HTML, dựng thành **cây DOM**, rồi XPath đi trên cây đó. Tab **Elements** trong DevTools là cây DOM hiện tại (đã bị JavaScript sửa), còn **View source** chỉ là HTML lúc tải, có thể khác hẳn.

Mỗi điểm trên cây là một **node** (nút trong sơ đồ, có thể là thẻ, chữ hoặc chú thích). Thẻ bao ngoài là **cha**, thẻ nằm ngay bên trong là **con**. Hai thẻ cùng cha là **anh em**. Trong ví dụ trên, Lưu và Hủy của Hồ sơ cùng cha. Hai nút Lưu khác cha. XPath gọi tên từng loại bằng một "phép thử node":

| Loại node | Ví dụ trong HTML | XPath chọn nó | Ghi chú |
|---|---|---|---|
| element | `<p class="title">` | `p`, `*` | `*` chỉ là element, không gồm chữ |
| attribute | `class="title"` | `@class`, `@*` | không phải con của element, chỉ đi tới bằng trục `attribute::` |
| text | `Xin chào ` | `text()` | cả khoảng trắng xuống dòng cũng là text node |
| comment | `<!-- ... -->` | `comment()` | |
| mọi loại (trừ attribute) | | `node()` | `//p/node()` = mọi con của p, cả chữ lẫn thẻ |
| gốc | | `/` | `document`, cha của thẻ `html` |

**Chữ của một element** (string-value) là mọi text node con cháu nối lại. Với `<p>Xin chào <b>Login</b> ngay</p>`:
- `string(//p)` ra `"Xin chào Login ngay"`: có cả chữ trong `<b>`.
- `//p/text()` ra 2 node: `"Xin chào "` và `" ngay"`. Chữ `Login` là text node của `b`, không phải của `p`.
- Đó là lý do `.` và `normalize-space()` an toàn hơn `text()`.

::xpath-lab dom | Nhìn thấy text node, attribute và comment

Gợi ý dùng lab: bấm `//p/node()` rồi đếm, sẽ thấy cả text node `"Xin chào "` lẫn thẻ `b`. Bỏ tick "Hiện text node" để xem cây như DevTools. Bấm `count(...)` để thấy khoảng trắng xuống dòng cũng là node.

:::warn Trình duyệt tự sửa HTML
- Bảng viết `<table><tr>` không có `<tbody>` thì trình duyệt **tự thêm** `<tbody>`. Vì vậy `//table/tr` ra **0**, phải viết `//table//tr` hoặc `//table/tbody/tr` (thử ở lab bảng phía dưới).
- Thẻ đóng sai, `<p>` lồng `<div>`... cũng bị dựng lại. Luôn viết XPath theo tab **Elements**, không theo View source.
:::

:::note Chỗ XPath không đi tới được
- **Shadow DOM** (web component): XPath không xuyên qua shadow root. CSS và `getBy...` của Playwright thì xuyên được shadow DOM dạng open.
- **iframe**: là một document khác. Phải vào frame trước (`page.frameLocator("#f")` hoặc `locator.contentFrame()`) rồi mới viết XPath bên trong.
- DOM đổi liên tục: XPath chỉ chụp kết quả **tại một thời điểm**. Locator của Playwright tính lại mỗi lần dùng và tự chờ, còn `findElement` của Selenium trả về phần tử có thể bị "stale".
:::

## Bảng rút gọn ↔ đầy đủ {#m2-tra-nhanh-s3}

| Rút gọn | Đầy đủ | Nghĩa | Ví dụ rút gọn |
|---|---|---|---|
| `.` | `self::node()` | node đang đứng | `.//input` |
| `..` | `parent::node()` | cha trực tiếp | `//input[@name = "username"]/..` |
| `@name` | `attribute::name` | thuộc tính | `//input[@name = "username"]` |
| `input` | `child::input` | con trực tiếp (trục mặc định) | `//form/input` |
| `*` | `child::*` | mọi phần tử con | `//form/*` |
| `//` | `/descendant-or-self::node()/` | xuống mọi cấp | `//form//input` |
| `[@id]` | `[attribute::id]` | **có** thuộc tính `id` | `//input[@disabled]` |
| `[2]` | `[position() = 2]` | vị trí thứ 2 | `//tr[2]` |
| `[last()]` | `[position() = last()]` | vị trí cuối | `(//input)[last()]` |
| `normalize-space()` | `normalize-space(.)` | chữ của node, bỏ khoảng trắng thừa | `//button[normalize-space() = "Login"]` |
| `string()` | `string(.)` | toàn bộ chữ của node | ít dùng, `.` đã đủ |
| `text()` | (phép thử node) | các text node con trực tiếp | `//p/text()`; còn có `node()`, `comment()` |

Chỉ có **4 trục có viết tắt**: `self` (`.`), `parent` (`..`), `child` (bỏ trống), `attribute` (`@`). `//` không phải trục `descendant::` mà là viết tắt của cả một bước `descendant-or-self::node()`. Gõ một XPath rút gọn vào bất kỳ phòng thử nào, ô **Viết đầy đủ** sẽ dịch ra dạng dài.

## Bản đồ 13 trục {#m2-tra-nhanh-s4}

Hãy coi thẻ đang chọn là chỗ bạn đứng. **Trục** là hướng đi từ đó. Ví dụ ô nhập và nhãn cùng cha, nhãn đứng trước ô nhập. Từ ô nhập, dùng `preceding-sibling::label[1]` để tìm nhãn gần nhất phía trước. Hãy thử ba hướng cha, con và anh em trước khi học các trục khác.

Cú pháp `trục::thẻ[điều kiện]`. `/` chỉ là dấu ngăn bước, **hướng do trục quyết định**.

::diagram xpath-axes-map | Đứng ở node cam: lên là parent / ancestor, ngang là sibling, xuống là child / descendant

| Trục | Viết tắt | Lấy gì (so với node đang đứng) | Hay dùng? |
|---|---|---|---|
| `self::` | `.` | chính nó | thường, trong `.//` |
| `parent::` | `..` | cha trực tiếp | thường |
| `child::` | bỏ trống | con trực tiếp | luôn luôn |
| `attribute::` | `@` | thuộc tính | luôn luôn |
| `ancestor::` | không | cha, ông, cụ... | rất thường (khoanh khung) |
| `ancestor-or-self::` | không | tổ tiên và chính nó | hiếm |
| `descendant::` | không (gần giống `//`) | con cháu mọi cấp | thỉnh thoảng |
| `descendant-or-self::` | là phần của `//` | con cháu và chính nó | ẩn trong `//` |
| `following-sibling::` | không | anh em **cùng cha** đứng sau | rất thường |
| `preceding-sibling::` | không | anh em **cùng cha** đứng trước | thường |
| `following::` | không | mọi node phía sau trong trang, trừ con cháu | hiếm, dễ ra nhiều kết quả |
| `preceding::` | không | mọi node phía trước, trừ tổ tiên | hiếm |
| `namespace::` | không | namespace (XML) | không dùng với HTML |

- Sau `trục::` chỉ viết tên thẻ (hoặc `*`) và `[điều kiện]`. Không viết `/[` hay `//[`.
- Trục đã trỏ đúng phần tử đích thì dừng, đừng thêm `//input` (L4-02 ra 0 phần tử vì lỗi này).
- `following-sibling::*` chỉ tìm anh em **cùng cha**, không tìm cháu của anh em.

:::warn Thứ tự `[1]` trên trục ngược
Trục **ngược** (`ancestor`, `preceding-sibling`, `preceding`, `parent`) đếm `[1]` từ node **gần nhất**, không phải đầu trang.
- `//input/ancestor::div[1]` → div tổ tiên **gần nhất**.
- `(//input/ancestor::div)[1]` → div tổ tiên **xa nhất** (vì `( )` xếp lại theo thứ tự trong trang).
- `//input/preceding-sibling::*[1]` → anh em đứng **ngay trước**.
:::

::xpath-lab axes | Đứng ở ô Password, bấm từng trục để thấy nó lấy những node nào

## Khác nhau giữa / // .// ..// {#m2-tra-nhanh-s5}

HTML mẫu:

```html
<div id="container">
  <input name="username">
  <div id="password-group">
    <input name="password">
  </div>
  <button>Login</button>
</div>
```

::diagram xpath-dom-container | Cây DOM của HTML mẫu; node cam là context node cho 3 dòng cuối bảng

| XPath | Đứng ở đâu | Kết quả | Vì sao |
|---|---|---|---|
| `//*[@id = "container"]/input` | cả trang | **1**: `username` | `/` chỉ xuống con trực tiếp; `password` là cháu |
| `//*[@id = "container"]//input` | cả trang | **2**: `username`, `password` | `//` xuống mọi cấp |
| `.//input` | `#password-group` | **1**: `password` | chỉ tìm bên trong node đang đứng |
| `..//input` | `#password-group` | **2**: `username`, `password` | lên cha (`container`) rồi tìm mọi cấp |
| `//input` | `#password-group` | **2** | bắt đầu bằng `/` là quay về gốc trang, bỏ qua node đang đứng |

::xpath-lab scope | Đổi chỗ đứng rồi so / // .// ..//

### Selenium và Playwright xử lý `//` lồng nhau khác nhau

Đây là điểm hay bị dạy sai: **Selenium** chạy XPath đúng chuẩn, còn **Playwright** tự sửa giúp.

```java
// Selenium: //input vẫn tìm CẢ TRANG
WebElement container = driver.findElement(By.id("container"));
container.findElements(By.xpath("//input"));   // 2 phần tử, kể cả ngoài container
container.findElements(By.xpath(".//input"));  // chỉ phần tử bên trong container

// Playwright: locator lồng nhau tự thêm "." vào XPath bắt đầu bằng "/"
Locator group = page.locator("#password-group");
group.locator("xpath=//input").count();   // 1: Playwright đổi thành .//input
group.locator("xpath=.//input").count();  // 1: giống hệt dòng trên
group.locator("xpath=..//input").count(); // 2: vẫn lên cha rồi tìm
```

:::tip Thói quen an toàn
Luôn viết `.//` khi tìm bên trong một phần tử đã có. Code chạy đúng ở cả Selenium lẫn Playwright, và người đọc thấy ngay là tìm trong khung.
:::

## Toán tử trong XPath 1.0 (đầy đủ) {#m2-tra-nhanh-s6}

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

## Hàm và kiểu dữ liệu: những chỗ hay vấp {#m2-tra-nhanh-s7}

XPath 1.0 chỉ có 4 kiểu: **tập node**, **chuỗi**, **số**, **true/false**. Phần lớn lỗi "chạy được mà sai" đến từ việc XPath **tự đổi kiểu** ngầm.

### Hàm chuỗi dùng nhiều

| Hàm | Ví dụ | Kết quả |
|---|---|---|
| `normalize-space(s)` | `normalize-space("  Lưu   tệp ")` | `"Lưu tệp"` |
| `contains(a, b)` | `contains("save-btn-42", "btn")` | `true` |
| `starts-with(a, b)` | `starts-with("save-btn-42", "save")` | `true` |
| `substring(s, từ, dài)` | `substring("save-btn-42", 1, 4)` | `"save"` (đếm từ **1**) |
| `substring-before(s, x)` / `substring-after(s, x)` | `substring-after("save-btn-42", "btn-")` | `"42"` |
| `string-length(s)` | `string-length("abc")` | `3` |
| `concat(a, b, ...)` | `concat("It", "'", "s me")` | `"It's me"` |
| `translate(s, từ, thành)` | `translate("LOGIN", "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "abcdefghijklmnopqrstuvwxyz")` | `"login"` |
| `number(s)` | `number("1,234")` | `NaN`, vì có dấu phẩy |
| `local-name()`, `name()` | `//*[local-name() = "svg"]` | tên thẻ, bỏ namespace |

### Mẹo thay cho hàm XPath 1.0 không có

| Cần | XPath 2.0 (trình duyệt **không** có) | Viết bằng XPath 1.0 |
|---|---|---|
| Không phân biệt hoa thường | `lower-case(.) = "login"` | `translate(normalize-space(), "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "abcdefghijklmnopqrstuvwxyz") = "login"` (chỉ đổi chữ không dấu) |
| Kết thúc bằng | `ends-with(@id, "-42")` | `substring(@id, string-length(@id) - string-length("-42") + 1) = "-42"` |
| Chuỗi có cả `'` lẫn `"` | | `concat("It", "'", "s me")`: tách chỗ có nháy ra |
| Số có dấu phẩy | | `number(translate(., ",", "")) > 1000` |

### Bốn bẫy về kiểu

- **`=` với tập node là "có ít nhất một"**: `//tr[td = "Chrome"]` đúng nếu **một ô bất kỳ** trong hàng bằng "Chrome".
- **`!=` cũng là "có ít nhất một"**: `//tr[td != "Chrome"]` lấy **cả hàng Chrome** (vì hàng đó có ô khác "Chrome"). Muốn loại hàng Chrome: `//tr[not(td = "Chrome")]`.
- **So sánh số với chữ có định dạng**: `//td[. > 1000]` bỏ sót ô `"1,234"` vì đổi ra `NaN`, mà `NaN` so với gì cũng là false.
- **SVG không khớp tên thẻ**: icon `<svg>` nằm trong namespace khác, nên `//svg` ra **0**. Dùng `//*[local-name() = "svg"]` (hay gặp khi tìm nút theo icon).

::xpath-lab functions | Thử hàm chuỗi, so sánh không phân biệt hoa thường, SVG và các bẫy kiểu

## Các cách viết tương đương (ngắn hơn, cùng kết quả) {#m2-tra-nhanh-s8}

| Dài | Ngắn | Ghi chú |
|---|---|---|
| `//div[@id = "form" and @class = "login"]` | `//div[@id = "form"][@class = "login"]` | tương đương **chỉ khi** điều kiện không có số vị trí |
| `//div[child::p]` | `//div[p]` | có con `p` trực tiếp |
| `//div[count(p) > 0]` | `//div[p]` | node-set không rỗng = true |
| `//div[count(p) = 0]` | `//div[not(p)]` | không có con `p` |
| `//input[boolean(@disabled)]` | `//input[@disabled]` | có thuộc tính, bất kể giá trị |
| `//p[normalize-space(string(.)) = "Login"]` | `//p[normalize-space() = "Login"]` | |

:::warn `[a and b]` khác `[a][b]` khi có số vị trí
- `//li[@class = "on"][2]` → lọc ra các `li` class `on`, rồi lấy **cái thứ 2 trong số đó**.
- `//li[2][@class = "on"]` → lấy `li` thứ 2, rồi **kiểm** nó có class `on` không.
- Thứ tự các `[ ]` quyết định `position()` đếm trên tập nào.
:::

## Những cặp dễ nhầm {#m2-tra-nhanh-s9}

### `//div[1]` và `(//div)[1]`

```html
<section><div>A</div><div>B</div></section>
<section><div>C</div><div>D</div></section>
```

::xpath-lab position | Đếm riêng từng nhóm hay đếm cả trang?

| XPath | Kết quả | Vì sao |
|---|---|---|
| `//div[1]` | **A, C** | `[1]` gắn vào bước `child::div`, nên đếm riêng trong từng cha |
| `(//div)[1]` | **A** | `( )` gom hết div trong trang thành một tập, rồi mới lấy cái đầu |
| `(//div)[last()]` | **D** | cái cuối của cả trang |

### `text()` và `.`

```html
<p>Xin chào <b>Login</b> ngay</p>
```

| XPath | Kết quả | Vì sao |
|---|---|---|
| `//p[contains(text(), "Login")]` | **0** | `text()` là các mảnh chữ **trực tiếp**: `"Xin chào "`, `" ngay"`. Trong XPath 1.0, `contains()` chỉ lấy mảnh **đầu tiên** |
| `//p[contains(., "Login")]` | **1** | `.` là toàn bộ chữ, gồm cả chữ trong `<b>`: `"Xin chào Login ngay"` |
| `//p[text()[contains(., "ngay")]]` | **1** | kiểm **từng** mảnh text, mảnh nào khớp cũng được |

### `//div[p]` và `//div[.//p]`

| XPath | Nghĩa |
|---|---|
| `//div[p]` | `div` có `p` là **con trực tiếp** |
| `//div[.//p]` | `div` có `p` **ở bất kỳ cấp nào** bên trong |

### `/..` và `/ancestor::div[1]`

| XPath | Nghĩa |
|---|---|
| `//input/..` | cha trực tiếp, thẻ gì cũng được |
| `//input/ancestor::div[1]` | `div` tổ tiên gần nhất, cách mấy cấp cũng được |

### `contains(@class, "x")` và token class

`//div[contains(@class, "login")]` khớp cả `class="login-form"` và `class="nologin"`. Muốn đúng **một token** class:

```
//div[contains(concat(" ", normalize-space(@class), " "), " login ")]
```

::xpath-lab pitfalls | Thử các cặp dễ nhầm

## Hàm `count()`: lấy ô theo tên cột (bảng xáo cột) {#m2-tra-nhanh-s10}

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

::xpath-lab table | Bảng: tính số cột bằng count(), và chuyện tbody tự thêm

## Nguyên tắc viết XPath bền {#m2-tra-nhanh-s11}

Ghi chú từ module **XPath Lab** của Automation Coach. Mục tiêu của XPath tốt không phải "tìm được phần tử hôm nay" mà là **hôm sau dev đổi giao diện vẫn tìm được**. Hệ thống chấm bằng cách đổi giao diện 9 kiểu rồi chạy lại XPath của bạn, nên mỗi nguyên tắc dưới đây đều có một phép thử tương ứng.

:::note Hai tầng quy tắc
**Nguyên tắc chung** (ngoài đời, mục tiêu: dev sửa giao diện thì test ít phải sửa) là phần chính của trang này. **Luật riêng của Coach** (chấm điểm ở XPath Lab) có chỗ chặt hơn, được đánh dấu "[Coach]". Khi làm bài/ thi trên Coach thì theo luật Coach; khi viết test thật thì theo nguyên tắc chung.
:::

### Thang ưu tiên chọn neo (từ bền nhất xuống)

1. **Thuộc tính dành riêng cho test**: `data-testid`, `data-test`, `data-qa`. Dev cam kết không đổi, nên bền nhất. Nếu app chưa có thì **xin dev thêm** (rẻ hơn nhiều so với sửa test mỗi lần dev đổi giao diện). Trong lab Coach thường không có, nên bỏ qua bước này.
2. **`@id` tĩnh** (`sidenav`, `employeeTable`, `menu_item_logout`), miễn là id không sinh tự động.
3. **Thuộc tính ngữ nghĩa**: `@name`, `@type`, `@placeholder`, `@aria-label`, `@role`. Ví dụ ô Username: `//input[@name = "username"]`.
4. **Một token class cố định** với `contains(@class, "…")`, không dùng cả chuỗi class; và chỉ khi class đó mang nghĩa chức năng (ví dụ `spinner`), không phải class trang trí (`mt-2`, `text-lg`).
5. **Text hiển thị** (`normalize-space() = "Save"`): dễ đọc nhưng **vỡ khi đổi câu chữ hoặc đa ngôn ngữ**, nên đứng sau các neo trên.
6. Với bảng/dialog: neo vào **phần tử chứa** rồi đi xuống (xem phần Scope).

:::tip Trong Playwright thì sao?
Playwright ưu tiên locator theo vai trò/nhãn (`getByRole`, `getByLabel`, `getByTestId`) hơn XPath, vì chúng bám vào ý nghĩa của phần tử chứ không bám vào cấu trúc HTML. XPath dùng khi các cách đó không đủ (đi theo trục, bảng phức tạp).
:::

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

## Quy tắc chung và scope {#m2-tra-nhanh-s12}

### Quy tắc chung để ít phải sửa lại sau này

1. **Một locator chỉ mô tả một điều: phần tử này là gì.** Đừng nhét vị trí, hình dáng, cả chuỗi bố cục vào.
2. **Ngắn và tương đối**: neo ổn định ở gần phần tử rồi đi vài bước, tránh chuỗi dài `//div/div/ul/li/span` (đổi bố cục là vỡ cả chuỗi).
3. **Khi cần thao tác với một phần tử**, chạy thử phải ra **đúng 1 phần tử** ("1 of 1"). Ra 0 là sai, ra nhiều là dễ chọn nhầm khi trang thêm phần tử giống nhau.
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

:::warn Mẫu `//tr[...]//button` đã chạy thử: không dùng được trên lab
Bảng trong lab là các `<div role="row">`, không có `<tr>`. Gõ `//tr[...]` ra **0 phần tử**. Phải dùng `*[@role = "row"]`. Xem trang **Đáp án**.
:::

## Kiểm và gỡ lỗi XPath trên trang thật {#m2-tra-nhanh-s13}

Đừng đoán, hãy **chạy thử** XPath ngay trên trang trước khi đưa vào code.

| Công cụ | Cách dùng | Ra gì |
|---|---|---|
| DevTools, tab **Elements** | `Ctrl + F`, gõ XPath | tô phần tử, góc phải hiện `1 of 3` |
| DevTools, tab **Console** (Chrome) | `$x('//button[normalize-space() = "Login"]')` | mảng phần tử khớp, rê chuột để thấy trên trang |
| Console, mọi trình duyệt | `document.evaluate('count(//tr)', document, null, XPathResult.ANY_TYPE, null).numberValue` | chạy được cả hàm trả số, chuỗi |
| Console, thử trong một khung | `$x('.//input', $0)` | `$0` là phần tử đang chọn ở tab Elements, giống chỗ đứng trong lab |
| Playwright Inspector | chạy test với `PWDEBUG=1`, bấm **Pick locator** | Playwright đề xuất locator, có ô gõ thử locator |
| Playwright codegen | `mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://..."` | bấm trên trang, sinh code Java |
| Trong test | `System.out.println(page.locator("xpath=...").count());` hoặc `.highlight()` | đếm, hoặc tô phần tử khi chạy chế độ có giao diện |

**Quy trình khi XPath ra sai:**
1. Ra **0**: cắt XPath dần từ phải sang trái, chạy lại từng khúc (lab gọi là "Chạy từng bước") để biết bước nào làm rơi hết node.
2. Ra **nhiều**: thêm khung (`//*[@role = "dialog"]//...`) hoặc thêm điều kiện neo, đừng thêm `[1]`.
3. Ra 1 nhưng **sai phần tử**: kiểm bước cuối, điều kiện trong `[ ]` không đổi phần tử được chọn.
4. Chạy tay đúng mà test sai: phần tử chưa xuất hiện (chờ), nằm trong iframe, nằm trong shadow DOM, hoặc bị ẩn.

:::note Chữ Ctrl + F khác $x
Ô `Ctrl + F` ở tab Elements nhận cả chữ thường, CSS và XPath, nên gõ `Login` cũng ra kết quả. Muốn chắc là đang thử XPath thì dùng `$x(...)` ở Console.
:::

## Playwright: cú pháp thay thế XPath {#m2-tra-nhanh-s14}

Playwright vẫn chạy XPath, nhưng tài liệu chính thức xếp CSS và XPath **sau cùng** vì chúng gắn vào cấu trúc DOM. Ưu tiên các locator gắn với **thứ người dùng nhìn thấy**: vai trò, tên, label, chữ, `data-testid`.

**Thứ tự nên thử:** `getByRole` → `getByLabel` → `getByPlaceholder` → `getByText` → `getByTestId` → CSS → XPath.

| Muốn | XPath | Playwright (Java) |
|---|---|---|
| Nút theo chữ | `//button[normalize-space() = "Login"]` | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login").setExact(true))` |
| Ô nhập theo label | `//label[normalize-space() = "Email"]/following-sibling::input` | `page.getByLabel("Email")` |
| Ô nhập theo placeholder | `//input[@placeholder = "you@example.com"]` | `page.getByPlaceholder("you@example.com")` |
| Theo `data-testid` | `//*[@data-testid = "login-btn"]` | `page.getByTestId("login-btn")` |
| Chữ chính xác | `//*[normalize-space() = "Quên mật khẩu?"]` | `page.getByText("Quên mật khẩu?", new Page.GetByTextOptions().setExact(true))` |
| Dòng chứa chữ | `//li[contains(., "Firefox")]` | `page.getByRole(AriaRole.LISTITEM).filter(new Locator.FilterOptions().setHasText("Firefox"))` |
| Dòng **không** chứa chữ | `//li[not(contains(., "Firefox"))]` | `.filter(new Locator.FilterOptions().setHasNotText("Firefox"))` |
| Cha có con thỏa điều kiện | `//li[.//button]` | `.filter(new Locator.FilterOptions().setHas(page.getByRole(AriaRole.BUTTON)))` |
| Nút "Xóa" của dòng Firefox | `//li[contains(., "Firefox")]//button` | `rows.filter(...setHasText("Firefox")).getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Xóa"))` |
| Tìm bên trong khung (`.//`) | `xpath=.//input` | `form.locator("input")`, `form.getByRole(...)`: nối locator là tự tìm bên trong |
| Đầu / cuối / thứ N | `(//li)[1]`, `(//li)[last()]`, `(//li)[3]` | `.first()`, `.last()`, `.nth(2)`: **`nth` đếm từ 0**, XPath đếm từ 1 |
| Thỏa cả hai | `//button[@type = "submit"][normalize-space() = "Login"]` | `page.getByRole(AriaRole.BUTTON).and(page.locator("[type=submit]"))` |
| Một trong hai | `//input \| //button` | `page.locator("input").or(page.locator("button"))` |
| Lên cha | `//input/..` | `input.locator("xpath=..")`: Playwright không có hàm lấy cha riêng |
| Chỉ phần tử đang hiện | không có | `.filter(new Locator.FilterOptions().setVisible(true))` |
| Ô theo tên cột (bảng xáo) | `count(.../preceding-sibling::th) + 1` | không có sẵn, **giữ XPath** |

::xpath-lab playwright | Chọn một phần tử bằng XPath, xem cách viết Playwright tương ứng

Khi XPath khớp đúng **1** phần tử, lab gợi ý cách viết Playwright và kiểm xem mỗi cách có khớp duy nhất không. Thử `//button[normalize-space() = "Xóa"]`: khớp 2 nên không có gợi ý, thêm dòng `//li[contains(., "Firefox")]//button` thì có.

:::warn Viết XPath trong Playwright
- Chuỗi bắt đầu bằng `//` hoặc `..` được tự nhận là XPath. Bắt đầu bằng `.//` thì bị hiểu là CSS và báo lỗi, phải thêm `xpath=`: `page.locator("xpath=.//input")`.
- Lồng locator: Playwright **tự thêm `.`** vào XPath bắt đầu bằng `/`, nên `group.locator("//input")` chỉ tìm trong `group`. Selenium thì không.
- **Strict mode**: `click()`, `fill()` báo lỗi nếu locator khớp hơn 1 phần tử. `.or()` rất dễ khớp cả hai vế, thêm `.first()` khi chấp nhận lấy cái đầu.
- XPath không xuyên shadow DOM. Trang có web component thì dùng `getBy...` hoặc CSS.
:::

:::tip Khi nào vẫn dùng XPath
- Đi theo **quan hệ** khó diễn tả bằng vai trò: anh em đứng sau label, lên tổ tiên gần nhất có class nào đó.
- Bảng có cột đổi vị trí: tính số cột bằng `count()`.
- Trang cũ không có label, role, testid; bài XPath Lab của khóa.
:::

## Cheat sheet khi viết locator {#m2-tra-nhanh-s15}

| Mục đích | XPath |
|---|---|
| Theo id | `//*[@id = "login"]` |
| Theo name | `//input[@name = "username"]` |
| Có / không có thuộc tính | `//input[@disabled]`, `//input[not(@disabled)]` |
| Chữ chính xác | `//button[normalize-space() = "Login"]` |
| Chữ chứa một phần | `//p[contains(., "Login")]` |
| Chữ bắt đầu bằng | `//p[starts-with(normalize-space(), "Login")]` |
| Thuộc tính bắt đầu bằng | `//*[starts-with(@id, "login")]` |
| Phần tử đầu / cuối / áp cuối của trang | `(//input)[1]`, `(//input)[last()]`, `(//input)[last() - 1]` |
| Cha / ông | `//input/..`, `//input/../..` |
| Con trực tiếp / mọi cấp | `//div/input`, `//div//input` |
| Tổ tiên gần nhất | `//input/ancestor::div[1]` |
| Anh em ngay sau / ngay trước | `//label/following-sibling::*[1]`, `//input/preceding-sibling::*[1]` |
| AND / OR | `//input[@type = "text"][@name = "username"]`, `//input[@type = "text" or @type = "email"]` |
| Gộp hai tập | `//input \| //button` |
| Tìm cha nhờ con | `//div[p[normalize-space() = "Login"]]` |

:::tip Ngắn chưa chắc tốt
Ưu tiên XPath **đọc hiểu được, bền khi DOM đổi, trúng đúng 1 phần tử**. Hạn chế số vị trí gõ cứng (`[3]`) và chuỗi `/../..`: chỉ cần thêm một lớp `div` bọc là hỏng. Muốn lên khung thì dùng `ancestor::*[điều kiện]` thay vì đếm `..`.
:::

## Thuật ngữ XPath (Việt, Anh, nghĩa) {#m2-tra-nhanh-s16}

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

Bảng các trục nằm ở mục **Bản đồ 13 trục** phía trên.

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

## Mẹo và giao diện XPath Lab {#m2-tra-nhanh-s17}

### Thử ngay trên trang này

Trong phòng thử, bấm một thẻ để chọn điểm xuất phát. Nếu XPath gồm nhiều bước, bấm từng dòng trong phần kết quả để xem cây thay đổi sau mỗi bước. Bấm lại để trở về kết quả cuối.

[Luyện trả lời 6 câu XPath bằng tiếng Anh](#/phong-van/xpath)

### Khi làm bài trên Automation Coach

- Khi đề cần một phần tử, “1 of 1” mới chỉ cho biết số lượng. Kiểm tra thêm khung đánh dấu có đúng đích không. Nếu đề yêu cầu cả danh sách, hãy đối chiếu từng kết quả.
- Với một thẻ, `normalize-space()` tương đương `normalize-space(.)`. Hàm này lấy cả chữ bên trong thẻ con, cắt khoảng trắng ở hai đầu và gộp các khoảng trắng liên tiếp.
- Nháy: được dùng `'...'` hoặc `"..."`, chọn cái không trùng với nháy ngoài.
- Dùng **New Variant** để xáo trang mẫu và xem XPath của mình có bền không trước khi nộp.

### Phụ lục ngắn: giao diện XPath Lab

Trái: đề + ô nhập (Check = thử, Submit = nộp, Reveal Hint = gợi ý, **đừng dùng ở L3–L4** vì bài đó bị loại khỏi điều kiện thi). Phải trên: trang mẫu (phần tử khớp có khung chấm chấm). Phải dưới: cây HTML. Mở khóa kỳ thi M2 cần ≥ 80% bài L3–L4 làm không hint (25 bài). Kiểu định dạng: khóa còn trừ điểm nếu `=` và `,` trong predicate viết dính liền, nên viết `[@id = "x"]`, `contains(@class, "x")`.
