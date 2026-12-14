# Ghi chú điểm trừ (Automation Coach)

Tổng hợp các chỗ bị trừ điểm và luật chấm để tham khảo trước khi làm lại. Bản đọc có giao diện đẹp hơn nằm trên web tài liệu (trang "Tóm tắt Automation Coach M1" và "Coach M2 – XPath Lab").

---

# Phần 1. Bài thi M1 (đạt 84%) – chỗ bị trừ điểm, đừng lặp lại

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

# Phần 2. M2 – XPath Lab

Module 2 của Automation Coach là **XPath Lab**: 51 bài (34 OrangeHRM + 17 Automation Testing Practice), level L1–L4. Điều kiện mở khóa kỳ thi M2: **làm đúng ≥ 80% các bài L3–L4, không dùng hint (25 bài)**. Bài L1–L2 chỉ luyện, không tính vào điều kiện đó.


### Giao diện: thao tác từng bước

| Vùng | Là gì | Dùng để |
|---|---|---|
| Trái – **Task & Console** | đề bài + ô đen "YOUR XPATH EXPRESSION" | đọc dòng `Target:`, gõ XPath |
| **Check XPath (Enter)** | kiểm tra thử | xem khớp mấy phần tử, **chưa tính điểm** |
| **Submit Answer** | nộp chính thức | ra điểm /100 ở tab **Score** |
| **Reveal Hint** | gợi ý | **đừng bấm** ở L3–L4: bài đó bị loại khỏi điều kiện thi |
| **New Variant** | xáo lại trang mẫu | kiểm tra xem XPath có bền không |
| Phải trên – **PAGE PREVIEW** | trang web mẫu | phần tử khớp có khung chấm chấm |
| Phải dưới – **ELEMENTS** | cây HTML | tìm thẻ, id, class, text của phần tử cần chọn |

Quy trình mỗi bài: đọc `Target:` → tìm phần tử trong ELEMENTS → gõ XPath, Enter → thấy **"1 of 1 · MATCHED"** → Submit → xem tab **Score** (điểm, mục *Best-practice rules*) → sửa nếu bị trừ (nút **← Edit XPath**).

> **Lỗi 409 khi nộp**
Một lần mình để trang đứng 2 phút rồi Submit thì server trả **409 Conflict**, Check cũng hỏng. Cách tránh: Check xong nộp ngay, đừng để trang đứng. Nếu vẫn bị, thử tải lại trang; vẫn không được thì bấm **Request Help** ở Learning Path.

### Cách được điểm: thứ tự ưu tiên chọn locator

Tên bài L1 cho thấy "thang ưu tiên" của khóa (ưu tiên từ trên xuống):

1. **`@id` tĩnh** (ví dụ `sidenav`, `employeeTable`) – ổn định nhất.
2. **Thuộc tính ngữ nghĩa ổn định**: `@name`, `@type`, `@placeholder`.
3. **Một token class cố định** bằng `contains(@class, "…")` – không dùng `@class = "..."` nguyên chuỗi.
4. **ARIA role** thay cho chuỗi nhiều class dễ vỡ.
5. Text: dùng `normalize-space()`; với bảng, neo vào hàng bằng text của ô rồi đi theo trục (L3–L4).

Tránh: số thứ tự `[1]`/`[N]`, đường dẫn tuyệt đối `/html/body/div/div`, id sinh tự động (`oxd-input-45`).


### Lỗi định dạng bị trừ điểm (đã gặp thật)

| Luật | Lỗi | Trừ | Sai | Đúng |
|---|---|---|---|---|
| **A.4.12** khoảng trắng trong predicate | dấu `=` và `,` dính liền | -3 | `//button[@id="menu_item_logout"]` | `//button[@id = "menu_item_logout"]` |
| **XP008** tag economy | khóa chặt vào thẻ trình bày (`div`, `span`, `h5`, `p`) khi đã có neo | -4 | `//div[@id = "employeeTable"]` | `//*[@id = "employeeTable"]` |

**Khoảng trắng:** có một dấu cách **trước và sau** mỗi `=`, và **sau** mỗi dấu `,`:

| Dính liền (bị trừ) | Đúng chuẩn |
|---|---|
| `//input[@name='username']` | `//input[@name = 'username']` |
| `//div[contains(@class,'spinner')]` | `//*[contains(@class, 'spinner')]` |
| `//td[normalize-space()='John']` | `//td[normalize-space() = 'John']` |

**Khi nào được giữ tên thẻ cụ thể** (4 ngoại lệ của luật XP008, theo ONBOARDING §2.2 A.4.8):

- thẻ nghiệp vụ: `button`, `a`
- thẻ nhập liệu: `input`, `select`, `textarea`, `label`, `option`
- thẻ bảng: `table`, `tr`, `td`, `th`
- thẻ ARIA landmark: `nav`, `header`, `footer`, `main`, `aside`

Ngoài các thẻ này, đã có neo (id/class/text/thuộc tính) thì dùng **`*`**.


### Bảng luật XP và 9 phép thử "trang bị đổi"

Sau khi nộp, hệ thống đổi giao diện theo 9 cách (M1–M9) và kiểm tra xem XPath còn tìm đúng phần tử không:

| Mã | Phép thử | Luật liên quan | Phòng bằng cách |
|---|---|---|---|
| M1 | đảo thứ tự các phần tử anh em | XP002 | không dùng `[1]`, `[N]` |
| M2 | chèn phần tử giống hệt đứng trước | XP002 | neo bằng thuộc tính/text, không dùng vị trí |
| M3 | bọc thêm một `<div>` | XP003 | không dùng đường dẫn tuyệt đối `/html/body/...` |
| M4 | đổi hậu tố id tự sinh (`oxd-input-45` → `-902`) | XP004 | không dùng id động |
| M5 | thêm class trạng thái vào `@class` | XP005 | dùng `contains(@class, "token")`, không `@class = "..."` |
| M6 | thêm xuống dòng/khoảng trắng vào text | XP007 | dùng `normalize-space()` |
| M7 | đảo thứ tự hàng bảng | XP010 | neo hàng bằng text, không bằng số hàng |
| M8 | thêm control trùng ở vùng nền | XP009 | khoanh phạm vi vào dialog/bảng/thẻ chứa nó |
| M9 | đổi thẻ `h1–h6`, `span`, `div`, `p` | XP008 | dùng `*` thay tên thẻ trình bày |

Các mã XP001, XP006, XP011–XP015 còn có luật riêng (hiện trong phần *Rules* của mỗi bài, bấm vào để mở Study Guide); mình chưa ghi nội dung vì chưa gặp lỗi liên quan.


### Nhật ký các bài đã làm

| Bài | Đề | Đáp án đã nộp | Điểm | Điểm trừ |
|---|---|---|---|---|
| XP-L1-01 | thanh menu trái `<aside id="sidenav">` | `//aside[@id = "sidenav"]` (gợi ý) | Solved ✓ | – (`aside` thuộc nhóm được giữ tên thẻ) |
| XP-L1-02 | nút Logout trong sidepanel | `//button[@id="menu_item_logout"]` | 97/100 | thiếu khoảng trắng quanh `=` (A.4.12) |
| XP-L1-03 | bảng nhân viên `id="employeeTable"` | `//div[@id = "employeeTable"]` | 96/100 | dùng `div` thay vì `*` (XP008) |

Gợi ý chuẩn cho hai bài trên: `//button[@id = "menu_item_logout"]` và `//*[@id = "employeeTable"]` (đủ 100/100).

> **Thói quen để được 100/100 từ đầu**
1. Tìm neo ổn định nhất theo thang ưu tiên ở trên.
2. Gõ **có khoảng trắng** quanh `=` và sau `,`.
3. Nếu thẻ không thuộc 4 nhóm ngoại lệ thì thay bằng `*`.
4. Check ra **"1 of 1"** rồi nộp ngay, không để trang đứng.
5. Không dùng Reveal Hint ở L3–L4.
