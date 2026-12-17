---
group: m1
id: coach-m1
title: Tóm tắt Automation Coach M1
icon: pi pi-bolt
summary: Ôn nhanh 10 lesson M1 (Java basic): ý chính, bẫy hay gặp, ví dụ và code mẫu — kèm bảng chỉ tới bài tập trong từng chương.
---

10 lesson · 30 câu Q&A · 10 bài Live Coding. Mỗi lesson bên dưới có: **ý chính → bẫy hay gặp → ví dụ → code mẫu**.
Bài tập tương ứng nằm rải trong các chương (xem bảng ở cuối trang).


## Bảng nhớ nhanh (nhìn cái này trước) {#coach-m1-s1}

| # | Chủ đề | Nhớ 1 câu |
|---|---|---|
| 1 | String / null | So chuỗi dùng `equals`, đừng dùng `==`. Muốn khỏi NPE thì để literal đứng trước: `"Active".equals(x)` |
| 2 | Toán tử | `&&` dừng sớm (vế trái sai thì vế phải không chạy). `&` đơn thì luôn chạy cả hai vế |
| 3 | Luồng | `continue` = bỏ vòng này; `break` = thoát cả vòng. Sau `throw` đừng viết `return` (unreachable) |
| 4 | Method/String | Overload = cùng tên, khác **danh sách tham số**. `trim().split("\\s+")` |
| 5 | OOP | Field `private` + method giữ luật. Con phải gọi `super(...)` ở dòng đầu |
| 6 | Kế thừa | Gọi cha bằng `super.method()`; gọi trần thì đệ quy vô hạn. Đa hình theo kiểu **thật** của object |
| 7 | Object | `instanceof` trước rồi mới ép kiểu. `String.valueOf` và `Boolean.TRUE.equals` không bao giờ ném lỗi |
| 8 | Collections | `HashMap` không giữ thứ tự, `LinkedHashMap` giữ. `indexOf` không thấy = -1 |
| 9 | Ngày giờ/Exception | `LocalDate` bất biến. `Error` không phải `Exception`. `finally` luôn chạy |
| 10 | Maven/ThreadLocal | GAV = địa chỉ artifact. `-Dkey=value` đọc bằng `System.getProperty`. `ThreadLocal` phải `remove()` trong `finally` |


## L1 – Biến, kiểu dữ liệu, scope, so sánh String {#coach-m1-s2}

- **primitive** (int, boolean...) lưu giá trị; **reference** (String, List...) lưu địa chỉ tới object.
- `==` so **địa chỉ**, `.equals()` so **nội dung**. `new String("Admin")` luôn ra object mới.
- Tham số trùng tên field: viết `this.env = env;`. Viết `env = env;` là gán cho chính nó, field không đổi.
- `x.equals("A")` mà `x` là null → **NPE**. `"A".equals(x)` → false, an toàn.

```java
String expected = "Admin";
String actual = new String("Admin");
System.out.println((expected == actual) + " / " + expected.equals(actual)); // false / true
```

```java
public static boolean isStatusActive(String s) {
    return s != null && "Active".equalsIgnoreCase(s.trim());
}
```

## L2 – Toán tử, short-circuit, ternary, static & final {#coach-m1-s3}

- `&&`: vế trái sai → **bỏ luôn vế phải**. Nhờ vậy `text != null && text.contains("x")` không NPE.
- `&` đơn: **luôn chạy cả hai vế** → `text.contains` trên null → NPE.
- Ternary: `điềuKiện ? khiĐúng : khiSai`.
- `public static final` = hằng số: `static` (gọi qua tên class, không cần `new`), `final` (không gán lại).
- Method `static` khi nó không dùng trạng thái của object nào.

```java
int timeoutSec = isSlowReport ? defaultTimeout * 6 : defaultTimeout + 5; // false → 10+5 = 15 → "Timeout=15"
public static int resolveTimeout(int customSec) { return customSec > 0 ? customSec : 15; }
```

## L3 – Luồng điều khiển {#coach-m1-s4}

- **Guard clause**: gặp dữ liệu xấu (null/rỗng) thì `continue` hoặc return sớm, đừng lồng if sâu.
- Trace mẫu (`i<5`, `i==2` continue, `i==4` break, cộng `i` và in `i `) → in `0 1 3 Done:4`.
- Sau `throw` mà viết `return;` → lỗi biên dịch **unreachable statement**.
- Quên `break` khi tìm "cái đầu tiên": vòng lặp chạy tiếp và ghi đè thành kết quả cuối (sai) + duyệt thừa.

```java
for (String code : orderCodes) {
    if (code == null || code.isBlank()) continue;
    String t = code.trim();
    if (t.startsWith(prefix)) return t;
}
throw new IllegalArgumentException("No matching order: " + prefix); // không có return sau dòng này
```

## L4 – Method, overloading, String {#coach-m1-s5}

- **Overload**: cùng tên, khác số lượng/kiểu/thứ tự tham số. Kiểu trả về và tên biến **không** tính → hai method chỉ khác kiểu trả về là lỗi "already defined".
- `" Minh   Van   Nguyen ".trim().split("\\s+")` → `[Minh, Van, Nguyen]`. Dùng `split(" ")` sẽ sinh phần tử rỗng.
- `String.format("INV-%s-%04d", "qa".toUpperCase(), 42)` → `INV-QA-0042` (`%s` chuỗi, `%04d` số đủ 4 chữ số đệm 0).

```java
public static final String BADGE_TPL = "[%s-%04d]";
String[] p = fullName.trim().split("\\s+"); return p[p.length - 1];
return String.format(BADGE_TPL, dept, sequence);   // [QA-0042]
```

## L5 – OOP: class, constructor, đóng gói {#coach-m1-s6}

- Field `public` thì ai cũng gán `stock = -500`. **Đóng gói** = field `private` + method tự kiểm tra luật (`deductStock` ném lỗi nếu số lượng sai).
- Cha chỉ có `Vehicle(String brand)`, con bỏ `super(brand)` → Java tự chèn `super()` → **lỗi biên dịch**. `super(...)` phải là **dòng đầu** constructor.
- `private final List<String> members`: `final` chỉ khóa **tham chiếu**, không khóa nội dung. Trả thẳng list ra ngoài thì người khác `clear()` được. Sửa: `new ArrayList<>(members)` / `List.copyOf(members)`.

```java
public SavingsAccount(String ownerName, double interestRate) {
    super(ownerName);
    this.interestRate = interestRate;
}
```

## L6 – Kế thừa, @Override, abstract, đa hình {#coach-m1-s7}

- Trong method override, gọi `calculateTotal(x)` trần = gọi chính nó → `StackOverflowError` (vẫn compile!). Phải `super.calculateTotal(x)`.
- **Đa hình lúc chạy**: `PaymentProcessor p = new CardPaymentProcessor(); p.processPayment();` → chạy bản của `Card` ("Card Payment Approved"), vì Java nhìn kiểu **thật**.
- **Template Method**: lớp cha `abstract` viết khung chung một lần (`export()`), lớp con chỉ điền chỗ khác (`formatRow()` abstract). Đỡ lặp code (DRY).

```java
@Override public double calculatePay() { return super.calculatePay() + bonus; } // 2000 + 500 = 2500.0
```

## L7 – Dữ liệu kiểu Object {#coach-m1-s8}

- Giá trị trong `Map<String,Object>` có thể là String/Integer/Boolean/null. Ép kiểu bừa → `ClassCastException`; `(Boolean) null` rồi unbox → NPE.
- `String.valueOf(v)`: không bao giờ ném (`null` → `"null"`). `Boolean.TRUE.equals(v)`: chỉ true khi đúng `Boolean.TRUE`, còn lại false, null-safe.
- Ép kiểu: **`instanceof` kiểm tra trước**, rồi mới ép. `null instanceof X` luôn là false.
- **Gom lỗi**: trong vòng lặp chỉ `errors.add(...)`; sau vòng mới `throw new IllegalArgumentException(String.join("\n", errors))` → người dùng thấy hết lỗi một lần.

```java
if (Boolean.TRUE.equals(value)) return key + "=ENABLED";
return key + "=" + String.valueOf(value);
```

## L8 – Collections {#coach-m1-s9}

- `HashMap`: duyệt không đảm bảo thứ tự. `LinkedHashMap`: đúng thứ tự `put`. `TreeMap`: theo key.
- `indexOf`: phần tử đầu = 0, **không có = -1**. Hiển thị 1-based thì `+1`, nhưng phải check `< 0` trước (nếu không, -1+1 = 0 nhìn như vị trí hợp lệ).
- Map lồng: `grid.get("Department").get(2)` → `"QA"` (list đếm từ 0). `get(3)` → `IndexOutOfBoundsException`.

```java
int idx = headers.indexOf(target);
if (idx < 0) return -1;
return idx + 1;
```

## L9 – Date-Time & Exception {#coach-m1-s10}

- `LocalDate` **bất biến**: `startDate.plusDays(3);` mà không gán lại thì bị vứt. Ví dụ trên Coach: `startDate=2026-11-10`, `dueDate = startDate.plusDays(5)` → in `2026-11-10 -> 2026-11-15`.
- **Checked** (bắt buộc `throws`/`try-catch`): con của `Exception` nhưng không phải `RuntimeException`, ví dụ `IOException`. **Unchecked**: `RuntimeException` và con (`IllegalArgumentException`, NPE...).
- `Error` (OutOfMemoryError, StackOverflowError) và `Exception` là **anh em** dưới `Throwable`. `catch (Exception e)` **không bắt được** `Error`. `finally` **luôn chạy**.
  - `try { throw new OutOfMemoryError(); } catch (Exception e) { "Caught Exception" } finally { "Cleanup" }` → chỉ in **Cleanup**, rồi lỗi tiếp tục bay lên và chương trình dừng.

```java
return baseDate.plusDays(daysAhead).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
try { return Integer.parseInt(rawPort.trim()); } catch (NumberFormatException e) { return fallback; }
```

## L10 – Maven & ThreadLocal {#coach-m1-s11}

- **GAV** = `groupId:artifactId:version` = địa chỉ duy nhất của artifact (`com.acme.billing:invoice-engine:1.2.0`).
- `mvn clean package` theo thứ tự: **clean** xóa `target/` cũ → **package** biên dịch, chạy test, đóng gói `.jar` (`target/invoice-engine-1.2.0.jar`).
- `-Dapp.region=apac` → trong code `System.getProperty("app.region", "us-east")` ra `apac`; không truyền `app.tier` thì `getProperty("app.tier","standard")` ra `standard` → in `apac:standard`.
- **ThreadLocal<T>**: mỗi thread một bản giá trị riêng (static thường thì dùng chung → request ghi đè nhau). Server dùng **thread pool** (thread được tái sử dụng) nên cuối request phải `remove()` **trong `finally`**, nếu không request sau đọc nhầm giá trị cũ và bị rò bộ nhớ.

```java
CURRENT_TRACE_ID.set(id);   CURRENT_TRACE_ID.get();   CURRENT_TRACE_ID.remove();
```


## Cách trả lời Q&A trên Coach cho nhanh {#coach-m1-s12}

- Trả lời tiếng Việt kiểu nói chuyện vẫn được 10/10. Cứ có đủ: **kết quả in ra** + **vì sao** + **cách sửa/bẫy**.
- Với câu "in ra gì": nêu đúng chuỗi in ra trước, rồi mới giải thích.


## Phụ lục – Các câu checkpoint (hay lặp lại ở bài kiểm tra) {#coach-m1-s13}

| Lesson | Ví dụ | Đáp án nhớ nhanh |
|---|---|---|
| 2 | `int x=5; int y = x++ + ++x;` | `x++` dùng 5 rồi mới tăng; `++x` tăng lên 7 rồi dùng → `y=12`, in `7 12` |
| 2 | `static int count` tăng trong constructor, `new` 3 lần | in `3` (một bản dùng chung cho class) |
| 3 | `switch` không có `break` (status = FAILED) | in `FS` (fall-through: chạy tuột xuống case dưới tới khi gặp `break`) |
| 3 | `do { print("R"); } while (retries < 0)` | in `R` đúng 1 lần (kiểm tra điều kiện SAU); `while` thì 0 lần |
| 4 | `name.trim(); name.toUpperCase();` không gán lại | `name` vẫn y nguyên (String bất biến, phải `name = name.trim()...`) |
| 4 | `log(byte b)` với overload `int`/`long`/`Integer` | chọn `int` (widening đi trước boxing) |
| 5 | Class chỉ có `User(String)`, gọi `new User()` | không compile (có constructor rồi thì Java không tự tạo constructor rỗng) |
| 5 | `username = username;` trong setter | gán tham số cho chính nó → sửa `this.username = username;` |
| 6 | `new Child()` với `Base()` in B, `Child()` in C | in `BC` (cha chạy trước vì `super()` được tự chèn) |
| 6 | `Notification n = new EmailNotification(); n.send();` | chạy bản `EmailNotification` (kiểu thật của object) |
| 7 | `Object v = 42; (String) v` | `ClassCastException`; sửa bằng `instanceof String` hoặc `String.valueOf` |
| 7 | `null instanceof String` rồi `(String) null` | in `false`, rồi `null` (ép null không lỗi) |
| 8 | `m.put("A",1); m.put("A",2);` | `size=1`, `get("A")=2` (key trùng thì ghi đè) |
| 8 | `List.of("Id","Name").add("Role")` | `UnsupportedOperationException`; dùng `new ArrayList<>(List.of(...))` |
| 8 | `names.remove(n)` trong for-each | `ConcurrentModificationException`; dùng `Iterator.remove()` hoặc `removeIf` |
| 9 | `LocalDate.of(2026,1,31).plusMonths(1)` | `2026-02-28` (lùi về ngày cuối tháng, start không đổi) |
| 9 | `catch (Exception)` rồi `catch (NumberFormatException)` | không compile: catch **con** phải đứng **trước** catch cha |
| 10 | `static { print("S"); }` + constructor in `C`, `new` 3 lần | `SCCC` (static chạy 1 lần lúc nạp class) |
| 10 | `static StringBuilder` dùng chung giữa 2 thread | trộn dữ liệu, không thread-safe → dùng `ThreadLocal<StringBuilder>` + `remove()` |

Code checkpoint đã làm: `shouldRetry` (`isFlaky && attempts < 3`), `countPassed` (`"PASSED".equals(r)`), `extractDomain` (trim → substring sau `@` → lowercase), class `Credentials` (private + `this`), `SalesReport extends BaseReport` (`super("Sales")`, override `getTitle()` viết hoa), `describe` (instanceof String/Integer), `countByStatus` (LinkedHashMap + `getOrDefault`), `parsePort` (catch `NumberFormatException` → -1), `readEnvOrDefault` (`System.getProperty`, null/blank → fallback, else trim).

> Mẹo khi nộp code trên Coach: để code sạch, **đừng chèn comment tiếng Việt** vào bài checkpoint, lần có comment bị chấm hụt 1/3.

## Bài thi M1 (đạt 84%) – chỗ bị trừ điểm, đừng lặp lại {#coach-m1-s14}

Kết quả thi: **67/80 = 84%** (PASSED ≥ 80%). Nhưng topic **Collections Map** chỉ **30%** nên bị gắn nhãn "Reteach", và hai điều kiện phụ "mọi topic ≥ 60%" và "P0 ≥ 70%" ghi ✗ 5/6.

| Câu | Điểm | Mất điểm vì | Cách tránh |
|---|---|---|---|
| Q1 `containsDuplicate` | 8/10 | gõ `Interger`, `reuturn`, `new HashSet()` thiếu `<>` | gõ chậm tên class, dùng `new HashSet<>()` |
| **Q2 `countCharacters`** | **3/10** | **thiếu `}` đóng khối `if`** → vòng `for` và `return` nằm trong `if` (không bao giờ chạy); thêm `toChartArray` và thiếu `;` | đóng ngoặc ngay khi mở; kết thúc bằng đọc lại từng `{` `}` |
| Q4 `findMinAndMax` | 8/10 | thiếu `;` sau `throw` và sau `return` | đọc lại cuối mỗi câu lệnh |
| Q5 `removeVowels` | 8/10 | gõ `StringBuider` | `StringBuilder` (có chữ **l**) |
| Q3, Q6, Q7, Q8 | 10/10 | – | – |

:::danger Lỗi nặng nhất: ngoặc sai chỗ
Một dấu `}` thiếu có thể làm cả hàm hỏng logic (Q2 mất 7 điểm), nặng hơn nhiều so với gõ sai chính tả (mỗi lỗi chỉ -1). Với ô nhập là textarea nhỏ, hãy viết xong rồi **đọc lại từ trên xuống**, đếm `{` bằng `}`.
:::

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
```output
{b=1, a=3, n=2}
{}
{}
```

Cách ngắn hơn: `result.merge(c, 1, Integer::sum)`. Cả 4 hàm nằm trong `02-java-basic/src/main/java/javabasic/vidu/ViDuM1Thi.java`; chạy bằng `.\tools\chay.ps1 vidum1thi`.

:::tip Checklist trước khi nộp code trên Coach
1. Đếm `{` và `}` cho bằng nhau, mỗi `if`/`for` đóng đúng chỗ.
2. Mỗi câu lệnh `return` / `throw` / gán có `;`.
3. Tên class và method: `StringBuilder`, `Integer`, `toCharArray`, `HashSet<>`.
4. Có xử lý `null` / rỗng **trước** khi dùng.
5. Không để comment tiếng Việt trong code nộp (từng bị chấm sai).
:::

## Bài tập tương ứng (đã gộp vào 02-java-basic) {#coach-m1-s15}

Mỗi bài ghi "bổ sung từ Automation Coach M1" trong javadoc. Làm trong file khung của chương, chạy file `<TênClass>Chay.java` (hoặc `.\tools\chay.ps1 chNN`) để xem kết quả in ra.

| Lesson | Bài tập |
|---|---|
| 1 | `ch01` bài 6–7 (`==` vs `equals`, null-safe) · `ch06` bài 5 (`this`) |
| 2 | `ch02` bài 6–8 (`&&` vs `&`, `x++ + ++x`) |
| 3 | `ch03` bài 7–9 (break/continue, switch fall-through, guard clause) |
| 4 | `ch04` bài 7–9 (`split("\\s+")`, `String.format`, String bất biến) · `ch05` bài 6–7 (overloading) |
| 5 | `ch06` bài 5–6 (`this`, getter trả bản sao) |
| 6 | `ch07` bài 6 (Template Method) |
| 7 | `ch07` bài 7–8 (`instanceof`, `Boolean.TRUE.equals`) · `ch09` bài 7 (gom lỗi) |
| 8 | `ch08` bài 6–8 (`indexOf`, `LinkedHashMap`, map lồng) |
| 9 | `ch13` bài 7–8 (`LocalDate` bất biến) · `ch09` bài 5–6 (Error vs Exception, checked/unchecked) |
| 10 | `ch15` bài 7–8 (`-D`, `ThreadLocal`) + ghi chú Maven GAV ở cuối chương 15 |
