# Bài tập thực chiến: viết test case tự động cho testautomationpractice.blogspot.com

Mỗi bài là **một test case như ngoài dự án**: mã TC, mục tiêu, dữ liệu, các bước, kết quả mong đợi. **Không có code mẫu.** Bạn tự quyết locator, page object và test theo đúng cấu trúc đã có (xem `README.md`, mục "Cấu trúc dự án").

Các kết quả mong đợi bên dưới đều đã được đối chiếu với trang thật vào ngày 18/12/2026.

## Luật của dự án (giống framework công ty ở M5)

1. **Test không gọi Playwright, không chứa locator.** Test chỉ tạo page object, gọi thao tác nghiệp vụ rồi gọi `verify...`.
2. **Locator** đặt trong `locators/XxxLocators.java` dưới dạng hằng `String`. Locator có tham số thì dùng `%s`.
3. **Page object** đặt trong `pages/`, kế thừa `BasePage`, chỉ gọi `WebUI`. Tên hàm theo nghiệp vụ (`selectCountry`, `sumPriceOfAuthor`), hàm kiểm tra bắt đầu bằng `verify`.
4. **WebUI** còn thiếu hàm nào (dialog, tab mới, kéo thả, lấy thuộc tính...) thì **bạn tự thêm vào `WebUI`**, không gọi thẳng Playwright trong page.
5. **Không `Thread.sleep`.** Chờ bằng các hàm verify (web-first) hoặc `waitFor`.
6. **XPath**: neo theo chữ hoặc theo hàng (`//tr[td[normalize-space()='X']]`), không dùng chỉ số cứng như `//tr[3]` để chọn dòng dữ liệu.
7. Mỗi TC là một hàm `@Test` có `description` bắt đầu bằng mã TC, có `groups` (`smoke` hoặc `regression`) và nằm đúng thư mục `tests/smoke` hoặc `tests/regression`.
8. Xong mỗi TC: chạy riêng TC đó cho tới khi xanh, rồi chạy cả suite.

Thứ tự làm: Cấp 1, rồi Cấp 2, rồi Cấp 3. Mỗi cấp khó hơn cấp trước một chút.

---

## Cấp 1 · Thao tác cơ bản (smoke)

### TC01 · Mở trang chủ
- **Nhóm**: smoke. **Gợi ý file**: dùng lại `FormPage` hoặc tạo `HomePage`.
- **Bước**: mở trang chủ.
- **Mong đợi**:
  - Tiêu đề tab là `Automation Testing Practice`.
  - Tiêu đề lớn trên đầu trang hiển thị chữ `Automation Testing Practice`.

### TC02 · Điền đủ Data Entry Form
- **Nhóm**: smoke. **Mở rộng**: `FormLocators`, `FormPage`.
- **Dữ liệu**: Name `Tran Van Hai`, Email `hai.tran@example.com`, Phone `0901234567`, Address `123 Le Loi, District 1, HCM`, Gender `Female`, Days `Monday` và `Friday`.
- **Bước**: mở trang chủ, điền toàn bộ dữ liệu trên.
- **Mong đợi**:
  - Mỗi ô có đúng giá trị vừa nhập.
  - `Female` được chọn và `Male` không được chọn.
  - `Monday`, `Friday` được tick; `Sunday` không bị tick.

### TC03 · Chọn quốc gia
- **Nhóm**: smoke.
- **Bước**: chọn quốc gia `Japan` trong dropdown Country.
- **Mong đợi**:
  - Giá trị đang chọn là `japan`.
  - Dropdown có đúng **10** lựa chọn, đầu tiên là `United States`, cuối cùng là `India`.

### TC04 · Nút Start / Stop
- **Nhóm**: smoke. **Khối**: "Dynamic Button".
- **Bước**: bấm nút `START`, rồi bấm lại lần nữa.
- **Mong đợi**:
  - Sau lần bấm 1, nút đổi chữ thành `STOP`.
  - Sau lần bấm 2, nút đổi lại `START`.

---

## Cấp 2 · Đọc dữ liệu, dropdown, bảng (regression)

### TC05 · Nhập form bằng nhiều bộ dữ liệu (data-driven)
- **Nhóm**: regression.
- **Yêu cầu kỹ thuật**: dùng `@DataProvider` của TestNG đặt trong package `data`. Một hàm test chạy 3 lần.
- **Dữ liệu** (Name, Email, Gender):
  - `An Nguyen`, `an@example.com`, `Male`
  - `Binh Le`, `binh@example.com`, `Female`
  - `Chi Pham`, `chi@example.com`, `Female`
- **Mong đợi**: với mỗi bộ, Name và Email đúng giá trị đã nhập, đúng giới tính được chọn. Báo cáo hiện 3 lần chạy riêng biệt.

### TC06 · Danh sách Animals đã sắp xếp
- **Nhóm**: regression.
- **Bước**: đọc toàn bộ chữ hiển thị của các lựa chọn trong dropdown Sorted List (Animals).
- **Mong đợi**:
  - Có 10 con vật, từ `Cat` tới `Zebra`.
  - Danh sách đọc được **bằng chính nó sau khi sắp xếp A đến Z** (tự sắp xếp trong Java rồi so sánh).

### TC07 · Phát hiện lựa chọn trùng trong Colors (test tìm bug)
- **Nhóm**: regression.
- **Bước**: đọc chữ của các lựa chọn trong dropdown Colors.
- **Mong đợi theo yêu cầu**: không có màu nào bị lặp.
- **Thực tế trang**: có 7 lựa chọn, trong đó `Red` và `Green` xuất hiện 2 lần, nên **test phải FAIL**. Thông báo lỗi phải ghi rõ các màu bị trùng (ví dụ `Duplicated colors: [Red, Green]`).
- Ghi chú: đây là kiểu test đúng mà vẫn đỏ vì sản phẩm có bug. Sau khi xem nó fail đúng lý do, đánh dấu `@Test(enabled = false)` kèm chú thích mã bug giả định, để suite còn xanh.

### TC08 · BookTable: tổng tiền theo tác giả
- **Nhóm**: regression. **Gợi ý**: `BookTableLocators`, `BookTablePage`.
- **Mong đợi**:
  - Bảng có **6** dòng dữ liệu (không tính tiêu đề) và **4** cột: `BookName`, `Author`, `Subject`, `Price`.
  - Tổng giá sách của `Mukesh` = **3500**; của `Amit` = **1300**.
  - Sách đắt nhất là `Master In Selenium` (3000).
- Yêu cầu: hàm tính tổng nhận tên tác giả làm tham số, dùng **một** XPath có `%s`.

### TC09 · BookTable: lọc theo môn học
- **Nhóm**: regression.
- **Mong đợi**:
  - Môn `Selenium` có 2 cuốn: `Learn Selenium`, `Master In Selenium` (đúng thứ tự trên bảng).
  - Môn `Javascript` có 2 cuốn: `Learn JS`, `Master In JS`.
- Yêu cầu: một hàm `booksOfSubject(subject)` trả về `List<String>`.

### TC10 · Bảng động: giá trị trong bảng khớp ô tóm tắt
- **Nhóm**: regression. **Khối**: "Dynamic Web Table".
- **Đặc điểm**: số liệu **đổi sau mỗi lần tải trang**, nên không được ghi cứng giá trị. Cũng không ghi cứng số thứ tự cột: cột phải được tìm theo chữ tiêu đề, để test vẫn đúng nếu sau này cột đổi chỗ.
- **Bước**: tìm vị trí cột theo **chữ tiêu đề** (ví dụ `CPU (%)`), đọc ô ở dòng `Chrome` thuộc cột đó.
- **Mong đợi**:
  - CPU của Chrome trong bảng **bằng** giá trị trong ô tóm tắt "CPU load of Chrome process".
  - Memory của Firefox trong bảng **bằng** giá trị trong ô "Memory Size of Firefox process".

### TC11 · Bảng phân trang: gom toàn bộ sản phẩm
- **Nhóm**: regression. **Khối**: "Pagination Web Table".
- **Bước**: bấm lần lượt từng trang, đọc tên sản phẩm của mỗi trang.
- **Mong đợi**:
  - Có **4** trang và tổng cộng **20** sản phẩm.
  - Sản phẩm đầu tiên là `Smartphone`.
  - Không có tên sản phẩm nào bị lặp.

### TC12 · Bảng phân trang: chọn sản phẩm theo giá
- **Nhóm**: regression.
- **Bước**: trên cả 4 trang, tick ô Select của mọi sản phẩm có giá **lớn hơn $15** (giá dạng `$10.99`, bỏ dấu `$` rồi đổi sang số).
- **Mong đợi**:
  - Có đúng **10** sản phẩm được tick, giá của tất cả đều lớn hơn 15.
  - Ô Select của chúng đang được tick.
  - Hàm trả về danh sách tên các sản phẩm đã tick.

---

## Cấp 3 · Dialog, tab mới, chuột, upload, ngày (regression)

### TC13 · Hộp thoại Confirm: bấm Cancel và OK
- **Nhóm**: regression. **Gợi ý**: thêm vào `WebUI` hàm xử lý dialog (đăng ký **trước** khi click).
- **Mong đợi**:
  - Bấm `Confirmation Alert` rồi chọn Cancel: dòng kết quả hiện `You pressed Cancel!`.
  - Làm lại và chọn OK: dòng kết quả hiện `You pressed OK!`.

### TC14 · Hộp thoại Prompt
- **Nhóm**: regression.
- **Dữ liệu**: tên `Hai Tran`.
- **Bước**: bấm `Prompt Alert`, nhập tên rồi OK.
- **Mong đợi**: dòng kết quả **chứa** `Hai Tran`.

### TC15 · Tab mới
- **Nhóm**: regression.
- **Bước**: bấm `New Tab`, bắt tab mới mở ra, chờ tải xong, đọc URL rồi đóng tab đó.
- **Mong đợi**:
  - URL tab mới bắt đầu bằng `http` và khác URL trang chủ.
  - Sau khi đóng, chỉ còn 1 tab và trang gốc vẫn dùng tiếp được (tiêu đề vẫn đúng).

### TC16 · Hover, double click, kéo thả
- **Nhóm**: regression.
- **Mong đợi**:
  - Rê chuột vào `Point Me`: hiện 2 mục `Mobiles` và `Laptops`.
  - Double click `Copy Text`: ô Field2 có đúng chữ của Field1 (`Hello World!`).
  - Kéo hộp "Drag me to my target" thả vào ô đích: ô đích hiện `Dropped!`.

### TC17 · Chọn khoảng ngày
- **Nhóm**: regression. **Khối**: ô Start Date / End Date có nút Submit.
- **Dữ liệu và mong đợi**:
  - `2026-12-01` đến `2026-12-18`: kết quả `You selected a range of 17 days.`
  - `2026-12-18` đến `2026-12-01` (ngược): kết quả `End date must be after start date.`
- Yêu cầu: viết thành **một** test dùng `@DataProvider` 2 dòng (ngày bắt đầu, ngày kết thúc, câu mong đợi).

### TC18 · Upload file
- **Nhóm**: regression. File mẫu: `src/test/resources/files/file-one.txt` và `file-two.txt`.
- **Mong đợi**:
  - Upload 1 file `file-one.txt` rồi bấm `Upload Single File`: vùng trạng thái bên dưới hiển thị tên file.
  - Upload cả 2 file rồi bấm `Upload Multiple Files`: vùng trạng thái hiển thị cả `file-one.txt` và `file-two.txt`.
- Yêu cầu: đường dẫn file là đường dẫn **tương đối** tính từ thư mục dự án, không ghi `C:\...`.

### TC19 · Ô tìm kiếm Wikipedia
- **Nhóm**: regression.
- **Bước**: gõ `Playwright` vào ô tìm kiếm Wikipedia, bấm tìm.
- **Mong đợi**: có ít nhất 1 link kết quả và link đầu tiên chứa chữ `Playwright` (không phân biệt hoa thường).

---

## Bài tập framework (làm sau khi xong Cấp 2)

- **F1 · Chạy song song an toàn**: chạy `mvn test -Dsuite=regression` (3 luồng). Nếu có test fail chỉ khi chạy song song, tìm nguyên nhân (thường là page object hoặc biến `static` dùng chung) và sửa.
- **F2 · Test fail phải có bằng chứng**: cố ý sửa một mong đợi cho sai, chạy, mở ảnh trong `target/screenshots` và trace trong `target/traces`. Ghi lại trace cho biết bước nào lỗi. Xong thì sửa lại.
- **F3 · Cấu hình theo môi trường**: thêm khoá `env` vào `config.properties`, in ra trong log ở đầu mỗi test, và đổi được bằng `-Denv=staging`.
- **F4 · Retry test chập chờn**: thêm một `IRetryAnalyzer` cho chạy lại tối đa 1 lần với test fail, chỉ áp dụng cho nhóm `regression`. Viết 2 dòng giải thích vì sao **không** nên dùng retry để che bug thật.
- **F5 · Trang tải file** (trang con `/p/download-files_25.html`): nhập chữ vào ô text, bấm tạo file TXT, tải xuống. Mong đợi tên file gợi ý là `info.txt`, file lưu vào `target/downloads` và có nội dung đúng chữ đã nhập.

## Tự chấm khi xong

- `mvn test` xanh toàn bộ (TC07 để `enabled = false`).
- Không file test nào có chữ `page.locator`, `Thread.sleep`, hay chuỗi XPath.
- Không page nào gọi thẳng `DriverManager.page()`: chỉ đi qua `WebUI`.
- Log mỗi test đọc lên được như các bước test case thủ công.
