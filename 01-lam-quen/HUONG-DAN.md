# Hướng dẫn làm quen Java + Playwright (dành cho người lần đầu viết Java)

Project này **cố ý viết đơn giản, hơi lặp code**. Mỗi bài tự đứng một mình để bạn đọc từ trên xuống dưới mà không phải nhảy qua nhiều file. Việc "tối ưu, tổ chức lại code" (Page Object, base class, báo cáo...) để **sau khi bạn quen** — xem mục cuối.

Bài 1–6 đã chạy thử: **79 test, đều đạt** (Bài 7 thêm 5 test cố ý yếu, xem bên dưới) (Java 17, Playwright 1.65.2, JUnit 6.1.3).

---

## 0. Chuẩn bị (làm một lần)

Mở PowerShell, kiểm tra:

```powershell
java -version
```

```powershell
mvn -v
```

Cần thấy Java 17 trở lên và Maven. Nếu `mvn` báo không tìm thấy, chạy từ `WorkSpace\apache-maven-3.8.4\bin\mvn`.

Vào thư mục project (mọi lệnh bên dưới đều chạy ở đây):

```powershell
cd C:\Users\Admin\Desktop\WorkSpace\QA\01-lam-quen
```

**Lần chạy đầu tiên** Maven tải thư viện và Playwright tải trình duyệt nên sẽ chậm (vài phút) và cần Internet. Các lần sau nhanh.

### Cấu trúc thư mục

```
01-lam-quen/
├─ pom.xml                         <- khai báo: dùng Java mấy, thư viện nào (Maven đọc file này)
├─ src/main/java/lamquen/
│   ├─ PasswordValidator.java       <- "code ứng dụng" để tập test (Bài 1)
│   └─ TinhTienDonHang.java        <- code ứng dụng cho Bài 7
└─ src/test/java/lamquen/          <- TOÀN BỘ code test của bạn
    ├─ PasswordValidatorTest.java
    ├─ Bai2MoTrangWebTest.java
    ├─ Bai3ThemViecTest.java
    ├─ Bai4CacCaseBaoQuatTest.java
    ├─ Bai5ApiTest.java
    ├─ Bai6LocatorTest.java        <- 10 cách tìm phần tử (chỗ khó nhất của Playwright)
    └─ Bai7AiSinhRaTest.java       <- test "do AI sinh ra": xanh nhưng yếu (bài tập)
(dap-an/ chứa đáp án Bài 7, chỉ mở sau khi tự làm)
```

Quy ước của Maven: code ứng dụng ở `src/main`, code test ở `src/test`. Tên class test phải kết thúc bằng `Test` thì `mvn test` mới tự tìm thấy.

### Từ vựng Java tối thiểu (đọc lướt, gặp lại ở từng bài)

| Từ | Nghĩa dễ hiểu |
|---|---|
| `class` | Một "hộp" chứa các hàm. Mỗi file `.java` có một class cùng tên file. |
| `void tenHam() { ... }` | Hàm không trả về giá trị. Giống `function` trong JS. |
| `String`, `boolean`, `int` | Kiểu dữ liệu: chuỗi, đúng/sai, số nguyên. **Java bắt buộc khai báo kiểu**, TS thì không bắt buộc. |
| `import ...;` | Giống `import` trong JS: nạp class từ thư viện khác. |
| `@Test`, `@BeforeEach` | **Annotation**: nhãn dán lên hàm để JUnit biết hàm đó làm gì. |
| `new Xxx()` | Tạo một đối tượng mới. |
| `static` | Gọi thẳng qua tên class, không cần `new`. |
| `null` | "Không có gì". Gọi hàm trên `null` gây lỗi `NullPointerException`. |
| `;` | Cuối mỗi câu lệnh **bắt buộc** có dấu chấm phẩy. |

Điểm khác với FE: Java **kiểm tra kiểu khi biên dịch**; sai chính tả hay sai kiểu thì không chạy được ngay, lỗi hiện luôn ở dòng đó.

---

## Cách đọc kết quả test

Chạy xong Maven in ra:

```
Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

- **Failures**: test chạy được nhưng kết quả kiểm tra sai (phát hiện bug, hoặc test viết sai).
- **Errors**: test bị lỗi giữa chừng (không tìm thấy phần tử, hết thời gian chờ...).
- Báo cáo chi tiết từng class nằm ở `target/surefire-reports/`.

Để chạy **một bài**:

```powershell
mvn test -Dtest=PasswordValidatorTest
```

Để chạy **đúng một test** trong bài:

```powershell
mvn test -Dtest=PasswordValidatorTest#length7_isRejected
```

Để **thấy trình duyệt chạy** (cho các bài có web, rất nên làm khi mới học):

```powershell
mvn test -Dtest=Bai3ThemViecTest -Dheaded=true
```

---

## Bài 1 - Test một hàm Java thuần (chưa cần trình duyệt)

**File:** `src/main/java/lamquen/PasswordValidator.java`, `PasswordError.java` (các quy tắc, mỗi quy tắc một regex), `ValidationResult.java` (kết quả dạng `sealed` + `record`) là code cần test, và `src/test/java/lamquen/PasswordValidatorTest.java` (code test).

**Chạy:**

```powershell
mvn test -Dtest=PasswordValidatorTest
```

**Học được gì:**

1. Một test gồm 3 bước **Chuẩn bị -> Thực hiện -> Kiểm tra** (xem test đầu tiên, có đánh số 1-2-3).
2. `assertTrue(x)` nghĩa là "x phải đúng", `assertFalse(x)` là "x phải sai". Sai thì test đỏ.
3. Tên test mô tả được kết quả mong đợi: `length7_isRejected`. Đọc tên là biết test kiểm tra gì.

**Đây là chỗ để học TƯ DUY QA.** Quy tắc chỉ có 4 dòng nhưng có 10 test, chia nhóm:

| Nhóm | Ví dụ trong bài | Câu hỏi QA tự hỏi |
|---|---|---|
| Luồng đúng | `Abcdef12` | Dữ liệu chuẩn thì chạy đúng không? |
| Phá từng quy tắc | thiếu hoa / thiếu số / có khoảng trắng | Từng quy tắc có thật sự được kiểm tra? **Mỗi test chỉ phá một quy tắc** để biết chính xác quy tắc nào hỏng. |
| Giá trị biên | 7/8 ký tự (tối thiểu) và 32/33 ký tự (tối đa) | Ngay sát ranh giới thì sao? Lỗi "lệch một" (`<` thay vì `<=`) hay nằm ở đây. |
| Dữ liệu bẩn | `null`, chuỗi rỗng, chuỗi 1000 ký tự | Người dùng nhập bậy thì app có sập không? |
| Mọi loại khoảng trắng | tab, xuống dòng | Yêu cầu nói "khoảng trắng", có phải chỉ là dấu cách? Chỗ mơ hồ này nên hỏi lại người viết yêu cầu. |
| **Vị trí** ký tự | chữ hoa chỉ ở cuối, chữ số chỉ ở đầu | Có lỗi nào kiểu "chỉ kiểm tra ký tự đầu/cuối" mà các test trên bỏ sót? (Có: đã kiểm chứng bằng cách làm hỏng code.) |
| Ký tự đặc biệt | thiếu, ở đầu, ở cuối | Quy tắc mới: phải có ít nhất một ký tự đặc biệt. |
| **Tiếng Việt và Unicode** | `Mật#Khẩu9!` dạng gộp và dạng tách, khoảng trắng không ngắt dòng, chữ `Ａ` toàn chiều rộng, emoji | Mật khẩu chỉ được dùng ASCII. Hai chuỗi nhìn giống hệt nhau vẫn có thể khác nhau về mặt lưu trữ (gộp/tách dấu): cả hai phải bị từ chối như nhau. |
| **Phòng thủ / tấn công** | `' OR 1=1 --`, `<script>`, `${jndi:...}`, byte null, chuỗi 10 triệu ký tự | Hàm kiểm tra không được văng lỗi hay chạy chậm với dữ liệu do kẻ tấn công tạo. Lưu ý: "hợp lệ về dạng" không có nghĩa "an toàn"; phòng thủ thật nằm ở truy vấn có tham số, băm mật khẩu, không ghi log. |
| Kiểu kết quả `record`/`sealed`, `Optional` | `check(...)` ra `Valid` hoặc `Invalid`, `firstError(...)` | Xem chú thích trong `ValidationResult.java` và `PasswordValidator.java`. |
| Báo lỗi đúng và đủ | `validate("abc")` ra 4 mã lỗi đúng thứ tự | Không chỉ "đúng/sai" mà còn phải nói đúng LÝ DO sai. Test so sánh **mã lỗi** (`TOO_SHORT`...) chứ không so câu chữ, nên sửa câu hiển thị không làm test đỏ giả. |

**Thử ngay:** mở `PasswordError.java`, đổi `MIN_LENGTH = 8` thành `7`, chạy lại. Test `length7_isRejected` sẽ đỏ. Đây chính là cách test "bắt bug". Nhớ sửa lại sau khi thử.

**Bài tập:** viết thêm một test: mật khẩu `"ABCDEFG1!"` (toàn chữ hoa + 1 số + 1 ký tự đặc biệt) phải hợp lệ.

---

## Bài 2 - Test web đầu tiên: mở trang, kiểm tra tiêu đề

**File:** `Bai2MoTrangWebTest.java`

**Chạy** (thêm `-Dheaded=true` để xem trình duyệt hiện lên):

```powershell
mvn test -Dtest=Bai2MoTrangWebTest -Dheaded=true
```

**Học được gì:**

1. Ba đối tượng của Playwright: `Playwright` (bộ máy) -> `Browser` (cửa sổ trình duyệt) -> `Page` (một tab). Bạn thao tác trên `Page`.
2. **Vòng đời test:**
   - `@BeforeEach` chạy **trước mỗi test**: mở trình duyệt, tạo tab mới.
   - `@Test`: nội dung test.
   - `@AfterEach` chạy **sau mỗi test**, kể cả khi test lỗi: đóng trình duyệt. Nhờ vậy test không ảnh hưởng nhau và máy không bị treo hàng chục Chrome.
3. `assertThat(page).hasTitle(...)` của Playwright **tự chờ tới 5 giây** cho tới khi đúng. Đừng tự chèn `Thread.sleep(...)`: đó là nguồn gốc số một của test chập chờn (flaky).

**Bài tập:** đổi tiêu đề mong đợi thành một chuỗi sai, chạy xem thông báo lỗi nói gì (Playwright in rõ "expected" và "received"). Học đọc lỗi là kỹ năng chính.

---

## Bài 3 - Thao tác trên trang: luồng chính (happy path)

**File:** `Bai3ThemViecTest.java`

**Chạy:**

```powershell
mvn test -Dtest=Bai3ThemViecTest -Dheaded=true
```

**Học được gì:**

1. **Locator = "địa chỉ" của phần tử.** Ưu tiên tìm theo cách người dùng nhìn thấy:
   - `getByPlaceholder("...")`: theo chữ mờ trong ô nhập.
   - `getByRole(AriaRole.BUTTON, ...setName("Delete"))`: theo vai trò (nút, liên kết, ô tick...) và tên.
   - `getByTestId("todo-item")`: theo thuộc tính `data-testid` mà dev đặt sẵn cho test (**bền nhất**; nếu dự án thật chưa có, nhờ dev thêm).
   - Tránh selector CSS dài như `div > ul > li:nth-child(3) > span`: giao diện đổi nhẹ là hỏng.
2. Ba "động từ" chính: `fill("...")` gõ chữ, `press("Enter")` nhấn phím, `check()` tick ô.
3. Mỗi test kiểm tra **nhiều mặt của cùng một kết quả**: số lượng, nội dung, bộ đếm.

**Nhận ra mô hình quen thuộc:** đây giống hệt việc bạn test thủ công một form, chỉ là viết bằng code.

**Bài tập:** viết test "thêm 3 việc rồi tick cả 3, bộ đếm phải hiện 0 items left" (gợi ý: lặp `check()` ba lần hoặc dùng nút "Mark all as complete").

---

## Bài 4 - Các case test bao quát (bài quan trọng nhất)

**File:** `Bai4CacCaseBaoQuatTest.java` (16 test)

**Chạy:**

```powershell
mvn test -Dtest=Bai4CacCaseBaoQuatTest -Dheaded=true
```

Mỗi mục trong file là một **nhóm câu hỏi** bạn sẽ dùng cho mọi tính năng, ở dự án nào cũng vậy:

| Mục | Câu hỏi tự hỏi | Ví dụ trong bài |
|---|---|---|
| 1. Rỗng / khoảng trắng | Không nhập gì thì sao? Chỉ nhập dấu cách thì sao? | `nhapRong_khongThemViec` |
| 2. Độ dài | Ngắn nhất, dài nhất? | `motKyTu`, `chuoiRatDai` (500 ký tự) |
| 3. Ký tự đặc biệt | Tiếng Việt, emoji, `& < > " '`? | `tiengVietCoDau`, `emoji` |
| 4. Bảo mật (XSS) | Nhập mã HTML/JS thì app có chạy nó không? | `maHtmlTrongInput_khongDuocThucThi` |
| 5. Trùng lặp, thứ tự | Thêm hai lần giống nhau? Thứ tự hiển thị? | `viecMoiNamCuoiDanhSach` |
| 6. Sửa / xóa | Sửa thành rỗng thì sao? Xóa xong số đếm có cập nhật? | `suaThanhRong_viecBiXoa` |
| 7. Bộ lọc | Mỗi bộ lọc hiện đúng tập con? | `boLoc_ActiveVaCompleted...` |
| 8. Lưu dữ liệu | Tải lại trang còn dữ liệu không? | `taiLaiTrang_duLieuVanCon` |

**Hai chỗ đáng đọc kỹ:**

- **Hàm tiện ích `them(...)`:** gom 2 dòng "gõ rồi Enter" vào một hàm để 16 test gọi lại. Đây là cách giảm lặp đầu tiên, dạng đơn giản nhất.
- **Test XSS:** dùng `page.onDialog(...)` để "bắt" hộp thoại alert. Nếu alert xuất hiện, tức mã độc đã chạy, test đỏ. Đây là cách một QA kiểm tra bảo mật mức cơ bản.

Bảng đầy đủ hơn (19 nhóm) nằm ở file `test-checklist.md` cùng thư mục. Mỗi lần được giao một tính năng, **lướt qua checklist đó, tick nhóm nào áp dụng**: đó là cách trả lời câu hỏi "làm sao biết mình đã test đủ".

**Bài tập:** chọn 3 nhóm trong checklist chưa có ở đây (ví dụ: nhấn Enter hai lần liên tiếp rất nhanh; "Clear completed"; nhấn phím Escape khi đang sửa) và tự viết test.

---

## Bài 5 - Test API (không cần trình duyệt)

**File:** `Bai5ApiTest.java`

**Chạy:**

```powershell
mvn test -Dtest=Bai5ApiTest
```

**Học được gì:**

1. Với mỗi API kiểm tra tối thiểu ba thứ: **status code** (200, 201, 404...), **nội dung trả về**, **trường hợp lỗi** (id không tồn tại phải ra 404, không phải 200 hay 500).
2. `api.get(...)` / `api.post(...)` gửi request; `res.status()` và `res.text()` đọc kết quả.
3. Test API **nhanh và ổn định hơn nhiều** so với test giao diện: 3 test mất ~2 giây, so với 16 test UI mất ~17 giây. Ở dự án thật: kiểm tra logic bằng API, chỉ dùng UI cho các luồng chính.

Lưu ý: `jsonplaceholder.typicode.com` là dịch vụ công khai của bên thứ ba, đôi khi chậm hoặc từ chối kết nối. Nếu test API lỗi mạng, chạy lại sau.

---

## Bài 6 - Locator cho người mới (chỗ khó nhất của Playwright)

**File:** `Bai6LocatorTest.java` (10 test, mỗi test là một ví dụ)

**Chạy:**

```powershell
mvn test -Dtest=Bai6LocatorTest -Dheaded=true
```

**Locator là gì?** Là "địa chỉ" để Playwright tìm một phần tử trên trang. Tạo locator **chưa làm gì cả**. Chỉ khi bạn gọi `click()`, `fill()` hay `assertThat(...)`, Playwright mới đi tìm và tự chờ phần tử xuất hiện.

**Thứ tự ưu tiên khi chọn cách tìm** (từ tốt nhất đến kém nhất): `getByRole` > `getByLabel` / `getByPlaceholder` / `getByText` > `getByTestId` > CSS. Lý do: càng gần cách **người dùng nhìn thấy** thì càng ít hỏng khi giao diện thay đổi.

| # | Test | Cách tìm | Một dòng giải thích |
|---|---|---|---|
| 1 | `v01_theoPlaceholder` | `getByPlaceholder("...")` | Tìm ô nhập theo chữ gợi ý mờ bên trong ô. |
| 2 | `v02_theoVaiTro_checkbox` | `getByRole(AriaRole.CHECKBOX)` | Tìm theo **vai trò** (nút, ô tick, liên kết...). Cách tốt nhất, ưu tiên số 1. |
| 3 | `v03_theoVaiTroVaTen_lienKet` | `getByRole(LINK, ...setName("Active"))` | Thêm tên để chọn đúng một phần tử trong nhiều phần tử cùng vai trò. |
| 4 | `v04_theoText` | `getByText("Hoc Java")` | Tìm theo chữ hiển thị. Hợp với thông báo, tiêu đề. |
| 5 | `v05_theoTestId` | `getByTestId("todo-item")` | Tìm theo `data-testid` do dev đặt cho test. Bền nhất; thiếu thì nhờ dev thêm. |
| 6 | `v06_nhieuPhanTu_first_last_nth` | `.first()`, `.last()`, `.nth(1)` | Một locator có thể ứng với nhiều phần tử; chọn một cái (`nth` đếm từ 0). |
| 7 | `v07_loc_filter` | `.filter(...setHasText("Java"))` | Thu hẹp danh sách: "trong các việc, lấy cái có chữ Java". |
| 8 | `v08_timTrongMotPhanTuCha` | `dong.getByRole(CHECKBOX)` | Nối locator: tìm ô tick **chỉ trong dòng đó**, không nhầm sang dòng khác. |
| 9 | `v09_theoCss_chiKhiBiDi` | `page.locator(".new-todo")` | CSS là cách **cuối cùng**; giữ ngắn, có ý nghĩa, tránh chuỗi dài. |
| 10 | `v10_kiemTraKhongTonTai_vaDemSoLuong` | `hasCount(0)`, `.count()` | Kiểm tra "không có" bằng `hasCount(0)`. `count()` trả về số ngay, **không tự chờ**. |

**Ba lỗi hay gặp với locator:**

1. **Locator trùng nhiều phần tử** rồi gọi `click()`: Playwright báo lỗi "strict mode violation" (tìm thấy nhiều hơn một). Cách sửa: thu hẹp bằng `setName`, `filter`, hoặc `first()`.
2. **Dùng `count()` ngay sau khi bấm** rồi so sánh: `count()` không chờ nên có thể đọc sớm. Dùng `assertThat(...).hasCount(n)` thì có chờ.
3. **Chép nguyên selector CSS dài từ DevTools** (như `#root > div > section > ul > li:nth-child(3)`): chạy được hôm nay, hỏng khi giao diện đổi. Hãy dùng Codegen để xem Playwright chọn locator nào, rồi chọn cách ở mức cao nhất trong bảng.

**Cách tập (khoảng 30 phút):**

1. Chạy Bài 6 với `-Dheaded=true` và xem từng test.
2. Mở Codegen (xem mục "Công cụ trực quan" bên dưới), bấm vào 5 phần tử khác nhau và xem Playwright đề xuất locator nào. Nhận ra cái nào là `getByRole`, cái nào là `getByText`.
3. Tự thêm test thứ 11: tìm nút "Clear completed" bằng `getByRole(BUTTON, ...setName("Clear completed"))`. Nút này chỉ hiện sau khi bạn tick ít nhất một việc, nên hãy tick trước.

---

## Bài 7 - Dùng AI sinh test, rồi tự kiểm tra "test xanh nhưng sai"

**File:** `src/main/java/lamquen/TinhTienDonHang.java` (code + yêu cầu nghiệp vụ R1–R4 ở đầu file), `src/test/java/lamquen/Bai7AiSinhRaTest.java` (bộ test "do AI sinh ra"), `dap-an/` (đáp án, **đừng mở trước**).

**Lưu ý trung thực:** 5 test này do tôi viết theo kiểu AI hay viết (đơn tròn số, kiểm tra khoảng rộng, bỏ qua biên) để làm bài tập, không phải kết quả của một lần chạy AI nào khác. Ở bài tập thêm cuối bài bạn sẽ thử với AI thật.

**Tình huống:** bạn đưa yêu cầu R1–R4 cho AI và bảo "viết test". AI trả về 5 test. Chạy lên **tất cả xanh**:

```powershell
mvn test -Dtest=Bai7AiSinhRaTest
```

Câu hỏi của QA không phải "có xanh không" mà là: **nếu code sai, bộ test này có đỏ không?** Bạn trả lời bằng cách *cố tình làm hỏng code* (kiểm thử đột biến, mutation testing).

### Bước 1 - Tự đọc và đoán (10 phút, chưa chạy gì)

Đọc yêu cầu R1–R4, rồi đọc 5 test. Tự trả lời bằng giấy hoặc ghi chú:
- Test nào kiểm tra **số cụ thể**, test nào chỉ kiểm tra **khoảng** (như `< 300_000`)? Loại nào yếu hơn, vì sao?
- Yêu cầu nào **chưa có test nào** đụng tới? (gợi ý: đọc lại R2 và R3 từng chữ)
- Giá trị **biên** nào chưa được thử? (đã học ở Bài 1: sát ranh giới 199.999 / 200.000, 499.999 / 500.000)

### Bước 2 - Làm hỏng code, xem test có kêu không

Mở `TinhTienDonHang.java`. Mỗi lần **chỉ sửa một chỗ**, chạy lại Bài 7, ghi lại đỏ hay xanh, rồi **trả code về như cũ** (dùng Ctrl+Z; project này chưa dùng git). Mỗi dòng sửa đã có nhãn trong file:

| # | Sửa như thế nào | Vi phạm yêu cầu nào |
|---|---|---|
| M1 | `(sauGiam >= 500_000)` đổi thành `(sauGiam > 500_000)` | R3: đúng 500.000 phải miễn phí |
| M2 | `Math.min(tongTien / 10, 100_000)` đổi thành `tongTien / 10` | R2: bỏ trần giảm 100.000 |
| M3 | `tongTien >= 200_000` đổi thành `tongTien > 200_000` | R2: đúng 200.000 phải được giảm |
| M4 | `(sauGiam >= 500_000)` đổi thành `(tongTien >= 500_000)` | R3: phí tính trên số tiền SAU giảm |
| M5 | `equalsIgnoreCase` đổi thành `equals` | R2: không phân biệt hoa thường |
| M6 | `tongTien <= 0` đổi thành `false` | R1: tổng tiền phải > 0 |

**Mỗi đột biến mà test vẫn xanh nghĩa là "test bỏ sót một bug có thật".**

### Bước 3 - Tự viết thêm test để bắt cả 6

Với mỗi đột biến bị sót, viết một test sao cho nó đỏ khi có đột biến và xanh khi code đúng. Gợi ý cách nghĩ: **giá trị biên** (Bài 1), **mỗi test chỉ phá một quy tắc**, và **kiểm tra số chính xác thay vì khoảng**.

### Kết quả tôi đã chạy để kiểm chứng

Tôi áp dụng đúng 6 đột biến trên, chạy bộ test của AI và bộ đáp án:

| Đột biến | Bộ test AI sinh (5 test) | Bộ đáp án (11 test) |
|---|---|---|
| M1 biên miễn phí giao hàng | **xanh (sót bug)** | đỏ |
| M2 bỏ trần giảm | **xanh (sót bug)** | đỏ |
| M3 ngưỡng áp dụng mã | **xanh (sót bug)** | đỏ |
| M4 tính phí trên tiền trước giảm | **xanh (sót bug)** | đỏ |
| M5 phân biệt hoa thường | **xanh (sót bug)** | đỏ |
| M6 bỏ kiểm tra tổng tiền | đỏ | đỏ |

Bộ test của AI **chỉ bắt được 1 trong 6 lỗi**, dù nhìn qua rất đầy đủ. Mỗi chỗ yếu có lý do cụ thể:

- `coMaGiam_giamDuoc10PhanTram` dùng đơn 1.000.000: 10% đúng bằng 100.000, **trùng với mức trần** nên không phân biệt được "có trần" và "không có trần" (M2).
- `coMaGiam_ketQuaNhoHonTongTienCongPhi` chỉ kiểm tra `< 300_000`, một khoảng rộng: sai số 25.000 cũng qua (M3).
- Không test nào thử **đúng ranh giới** 200.000 hay 500.000 (M1, M3).
- Không test nào dùng mã viết thường, hoặc đơn mà **trước giảm ≥ 500.000 nhưng sau giảm < 500.000** (M5, M4).

### Bài học rút ra

1. **Xanh không có nghĩa là tốt.** Test tốt là test **đỏ khi code sai**.
2. AI viết nhanh và đúng cú pháp, nhưng thường chọn dữ liệu "đẹp, tròn số" nên hay **trùng hợp ngẫu nhiên** với đáp án sai (như đơn 1.000.000 ở trên).
3. Việc của QA khi dùng AI: **đọc yêu cầu, lập danh sách case (biên, đặc biệt, bất thường), đối chiếu với test AI viết, rồi bổ sung chỗ thiếu.** Đó là phần giá trị nhất, AI không tự làm hộ.
4. Cách kiểm tra nhanh ở dự án thật: sửa thử code theo cách "dev có thể lỡ tay" (đổi `>=` thành `>`, bỏ một điều kiện, đổi một hằng số). Nếu không test nào đỏ, test chưa đủ. Có công cụ làm tự động việc này (ví dụ PIT cho Java), tìm hiểu ở bước improvement.

**Bài tập thêm:** đưa yêu cầu R1–R4 cho một AI bất kỳ, bảo nó viết test. So sánh với 5 test ở đây: nó có bắt được M1–M6 không? Tự chạy đột biến để biết, đừng chỉ tin lời nó.

---

## Công cụ trực quan (xem test chạy, ghi lại thao tác)

Playwright cho Java **không có "UI mode"** như bản Node.js. Thay vào đó có ba công cụ sau. Chạy lệnh trong thư mục `01-lam-quen`. Lần đầu Maven tải thêm plugin `exec` nên hơi lâu. Lệnh đặt trong dấu ngoặc kép để PowerShell không tách sai.

### 1. Chạy có cửa sổ trình duyệt

```powershell
mvn test -Dtest=Bai3ThemViecTest -Dheaded=true
```

Trình duyệt hiện lên và chạy chậm 0,5 giây mỗi bước. Dùng khi mới học để thấy test làm gì.

### 2. Codegen: bạn thao tác tay, nó sinh code Java

```powershell
mvn exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.classpathScope=test" "-Dexec.args=codegen --target java https://demo.playwright.dev/todomvc"
```

Hiện một trình duyệt và một cửa sổ **Inspector**. Bạn gõ, bấm trên trang, Inspector sinh code Java tương ứng (có cả locator). Cách học selector nhanh nhất. Code sinh ra chỉ là bản nháp: hãy đọc hiểu và sửa lại cho gọn, đừng dán nguyên.

### 3. Trace Viewer: xem lại một test đã chạy

Bài 3 và Bài 4 đã bật ghi trace. Sau mỗi lần chạy, mỗi test có một file `target/traces/<tên test>.zip`. Mở một file:

```powershell
mvn exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.classpathScope=test" "-Dexec.args=show-trace target/traces/danhDauHoanThanh_viecDuocGachVaBoDemGiam.zip"
```

Trace Viewer cho bạn thấy danh sách từng bước, **ảnh chụp trang tại từng bước**, request mạng và console. Khi test lỗi, đây là công cụ chính để tìm hiểu "vì sao test đỏ", nhất là khi test chạy trên máy khác hoặc trên CI và bạn chỉ nhận được file zip.

Cách bật nằm ở `@BeforeEach` (`context.tracing().start(...)`) và `@AfterEach` (`context.tracing().stop(...)`) của Bài 3 và Bài 4. Hiện trace được ghi cho mọi test, kể cả test đạt. Ở bước improvement ta sẽ đổi thành chỉ giữ khi test lỗi.

Muốn **dừng giữa chừng để xem**: đặt `page.pause();` vào dòng muốn dừng rồi chạy với `-Dheaded=true`. Cửa sổ Inspector hiện ra để bạn chạy từng bước. Nhớ xóa dòng đó trước khi lưu code chính thức.

---

## Chạy toàn bộ và mở bằng IntelliJ

Chạy tất cả 5 bài:

```powershell
mvn test
```

Mở bằng IntelliJ: **File -> Open** -> chọn thư mục `01-lam-quen` (chọn file `pom.xml` khi được hỏi) -> chờ IDE tải thư viện -> bấm mũi tên xanh cạnh `@Test` để chạy từng test. Nếu IntelliJ bản cũ không nhận diện JUnit 6, hãy chạy bằng `mvn test` ở terminal (cách này luôn dùng được).

---

## Lộ trình học đề xuất

| Tuần | Làm gì |
|---|---|
| 1 | Bài 1 và 2. Đọc từng dòng, làm bài tập, cố tình sửa cho test đỏ rồi sửa lại. |
| 2 | Bài 3 và 4. Tự viết thêm 5 test từ checklist. |
| 3 | Bài 5, rồi thử viết test cho **một trang của dự án công ty** (xin phép sếp trước, dùng môi trường test). |

## Bước "improvement" (chỉ làm sau khi đã quen các bài trên)

Bạn sẽ thấy các bài đang lặp đoạn mở/đóng trình duyệt và selector. Thư mục `playwright-java-starter` (cùng nằm trong `QA`) là phiên bản **đã tối ưu** của đúng các ý tưởng này:

- **Base class** gom phần mở/đóng trình duyệt dùng chung.
- **Page Object** gom selector vào một chỗ, test chỉ còn đọc như văn xuôi.
- Tự lưu **trace và ảnh chụp màn hình khi test lỗi**.
- Truyền tham số (`@ParameterizedTest`), gắn thẻ (`@Tag`) để chạy theo nhóm.
- Sau đó: chạy song song, CI (GitHub Actions), báo cáo (Allure), quản lý dữ liệu test.

Khi bạn nói đã quen, ta sẽ đi qua từng bước trên, mỗi bước kèm giải thích như ở đây.
