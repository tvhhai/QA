## java-division | Java | Kết quả của (double) (7 / 2) là gì? Đổi chỗ ép kiểu để lấy 3.5 như thế nào?

**3.0**. Java thực hiện phép chia nguyên trước rồi mới đổi kiểu. Dùng `(double) 7 / 2` hoặc `7 / 2.0`.

## java-string | Java | Vì sao so sánh text trên UI bằng == có thể khiến test sai?

Với String, `==` kiểm tra có phải cùng đối tượng hay không. Khi cần so nội dung và cho phép null, dùng `Objects.equals(expected, actual)`. Với JUnit dùng `assertEquals(expected, actual)` để nhận thông báo lỗi rõ hơn.

## java-null | Java | Viết điều kiện nhận “ Active ”, “active” và trả false nếu text là null.

`text != null && "Active".equalsIgnoreCase(text.trim())`

Nếu vế trái sai, Java bỏ qua vế phải nên không gọi trim trên null.

## java-set | Java | Cần loại ID trùng và giữ thứ tự xuất hiện đầu tiên. Chọn collection nào?

Dùng **LinkedHashSet**. Với đầu vào A, C, A, B, kết quả duyệt là A, C, B. HashSet không cam kết thứ tự. TreeSet sắp lại theo thứ tự so sánh.

## java-exception | Java | Một test bắt Exception rồi chỉ ghi log. Báo cáo có thể sai thế nào?

Nếu ngoại lệ bị bỏ qua và không còn assertion nào thất bại, test có thể **pass giả**. Để lỗi truyền lên hoặc ném lại kèm nguyên nhân. Nếu lỗi là kết quả mong đợi, dùng `assertThrows` và kiểm tra chi tiết phù hợp.

## qa-boundary | Thiết kế test | Tuổi hợp lệ từ 18 đến 60, tính cả hai đầu. Chọn sáu giá trị biên và kết quả mong đợi.

**17, 18, 19** và **59, 60, 61**. Từ chối 17 và 61, chấp nhận bốn giá trị còn lại. Đây là kiểm tra sát hai biên trên miền số nguyên.

## qa-partition | Thiết kế test | Mã PIN phải có đúng 4 chữ số ASCII. Các lớp dữ liệu nào đáng kiểm tra?

Thử hợp lệ `0123`, thiếu `123`, thừa `12345`, sai loại ký tự `12a4`, rỗng và trường bị bỏ qua. Giữ PIN dưới dạng chuỗi để phát hiện lỗi mất số 0 đầu.

## qa-state | Thiết kế test | Tài khoản khóa sau ba lần sai liên tiếp. Chuỗi nào kiểm tra bộ đếm có được đặt lại?

Sai, sai, đúng, đăng xuất, sai. Lần cuối chưa được khóa vì đã có lần thành công xen giữa. Kiểm tra thêm ba lần sai liên tiếp trên tài khoản sạch và thử mật khẩu đúng khi đang bị khóa.

## qa-api | Thiết kế test | API tạo đơn trả 201. Cần kiểm tra thêm gì trước khi cho test pass?

Kiểm tra dữ liệu trả về theo hợp đồng, mã đơn và giá trị nghiệp vụ. Đọc lại đơn bằng ID để xác nhận đã lưu đúng mặt hàng, số lượng và tổng tiền. Dọn dữ liệu sau test.

## qa-flaky | Thiết kế test | Test pass khi chạy riêng nhưng fail khi chạy cả bộ. Bạn điều tra gì trước?

Giữ lại trace của lần fail, so thứ tự chạy và dữ liệu dùng chung. Thử chạy sau test đứng trước nó, rồi với tài khoản và browser context riêng. Nếu chỉ lỗi khi chạy song song, kiểm tra xung đột dữ liệu.

## web-xpath | XPath và Playwright | Đã định vị một hàng. Viết XPath lấy nút bên trong hàng đó và giải thích dấu chấm.

Dùng `.//button`. Dấu chấm lấy nút hiện tại làm ngữ cảnh. Trong XPath chuẩn, `//button` ở đầu biểu thức tìm từ gốc tài liệu.

## web-locator | XPath và Playwright | Có hai nút Lưu, một trong hộp thoại và một trên trang. Chọn nút nào để test không phụ thuộc thứ tự?

Định vị hộp thoại theo role và tên trước. Từ hộp thoại đó, tìm nút theo role button và tên Lưu. Tránh chọn bằng vị trí khi thứ tự có thể thay đổi.

## web-wait | XPath và Playwright | Sau khi lưu, thông báo xuất hiện trễ. Thay sleep bằng gì trong Playwright Java?

Dùng `assertThat(message).isVisible()` với locator của thông báo. Assertion thử lại đến khi đúng hoặc hết thời gian chờ. Nếu cần xác nhận nội dung, kiểm tra cả văn bản mong đợi.

## web-value | XPath và Playwright | Ô input hiển thị Lan nhưng innerText trả chuỗi rỗng. Đọc giá trị bằng gì?

Dùng `inputValue()` để đọc giá trị hiện tại. Nếu mục tiêu là kiểm tra dữ liệu sẽ được điền sau khi tải, dùng `assertThat(field).hasValue("Lan")` để chờ đúng giá trị.

## web-context | XPath và Playwright | Hai test dùng chung browser. Làm thế nào để test thứ hai không kế thừa phiên đăng nhập?

Tạo **BrowserContext riêng cho từng test**, tạo page trong context đó rồi đóng context khi xong. Mở tab khác trong cùng context vẫn chia sẻ cookie. Dữ liệu phía máy chủ cần được cô lập riêng.
