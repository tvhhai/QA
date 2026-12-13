# Bộ test chung (Common Test Checklist)

Cách dùng: với mỗi tính năng, duyệt từng nhóm, đánh dấu mục áp dụng, bỏ mục không liên quan. Sau mỗi bug mới, thêm một dòng vào nhóm phù hợp.

Gợi ý khung duyệt nhanh: SFDIPOT = Structure, Function, Data, Interfaces, Platform, Operations, Time.

---

## 1. Ô nhập văn bản (text input)
- [ ] Để trống
- [ ] Chỉ có khoảng trắng
- [ ] Khoảng trắng đầu/cuối (có bị trim không)
- [ ] 1 ký tự
- [ ] Đúng giới hạn tối đa, vượt 1 ký tự
- [ ] Rất dài (10.000+ ký tự)
- [ ] Tiếng Việt có dấu (á, ệ, ữ), dấu tổ hợp và dấu dựng sẵn
- [ ] Emoji, ký tự Unicode đặc biệt, chữ Ả Rập/Trung (RTL, 2 byte)
- [ ] Ký tự đặc biệt: `' " < > & % \ / ; --`
- [ ] Chuỗi giống mã: `<script>alert(1)</script>`, `' OR 1=1 --`
- [ ] Xuống dòng, tab trong ô một dòng
- [ ] Dán (paste) nội dung có định dạng
- [ ] Phân biệt hoa/thường khi so sánh (email, username)
- [ ] Giá trị mặc định/placeholder có bị gửi đi như dữ liệu không

## 2. Số và tiền
- [ ] 0, âm, số lẻ, số rất lớn
- [ ] Biên: min, min-1, max, max+1
- [ ] Số thập phân: dấu chấm và dấu phẩy
- [ ] Làm tròn, độ chính xác (0.1 + 0.2)
- [ ] Nhập chữ vào ô số, nhập `e`, `+`, `-`
- [ ] Số 0 đứng đầu (007)
- [ ] Định dạng hiển thị (phân cách hàng nghìn) và định dạng lưu trữ
- [ ] Đơn vị tiền tệ, nhiều tiền tệ

## 3. Ngày giờ
- [ ] Ngày hợp lệ biên: 29/02 năm nhuận và không nhuận, 31 tháng 4
- [ ] Ngày trong quá khứ/tương lai khi không cho phép
- [ ] Múi giờ khác nhau, chuyển giờ (DST)
- [ ] 00:00, 23:59, giao thừa
- [ ] Định dạng dd/mm/yyyy và mm/dd/yyyy
- [ ] Khoảng ngày: bắt đầu > kết thúc, bằng nhau
- [ ] Thời gian hết hạn (token, phiên, mã OTP, khuyến mãi)

## 4. Form và xác thực dữ liệu (validation)
- [ ] Bỏ trống mọi trường bắt buộc
- [ ] Thông báo lỗi rõ, đúng trường, đúng ngôn ngữ
- [ ] Validation phía client có bị bỏ qua khi gọi API trực tiếp không (kiểm tra phía server)
- [ ] Gửi form 2 lần liên tiếp (double submit)
- [ ] Nhấn Enter khi đang nhập, nhấn Back sau khi gửi
- [ ] Refresh sau khi gửi (có gửi lại không)
- [ ] Mất dữ liệu đã nhập khi lỗi?
- [ ] Trường phụ thuộc nhau (chọn A thì B bắt buộc)
- [ ] Thứ tự tab, focus, autofill của trình duyệt

## 5. Xác thực và phân quyền
- [ ] Sai mật khẩu, tài khoản không tồn tại (thông báo không lộ thông tin)
- [ ] Khóa tài khoản sau nhiều lần sai, có thông báo
- [ ] Hết phiên khi đang thao tác
- [ ] Đăng xuất rồi bấm Back
- [ ] Mở 2 tab/2 thiết bị cùng tài khoản
- [ ] Đổi mật khẩu: phiên cũ còn hiệu lực không
- [ ] Truy cập trực tiếp URL của trang cần đăng nhập
- [ ] Người dùng A truy cập dữ liệu của B bằng cách đổi ID trên URL/API (IDOR)
- [ ] Từng vai trò (admin, user, khách) xem/sửa/xóa được gì
- [ ] Token hết hạn/sai/thiếu
- [ ] Đăng nhập qua bên thứ ba: từ chối cấp quyền, hủy giữa chừng

## 6. Danh sách, tìm kiếm, lọc, sắp xếp, phân trang
- [ ] Danh sách rỗng (có trạng thái "không có dữ liệu")
- [ ] 1 phần tử, đúng 1 trang, trang cuối chưa đầy
- [ ] Rất nhiều phần tử (hiệu năng)
- [ ] Trang không tồn tại (page=0, page=-1, page=quá lớn)
- [ ] Tìm kiếm: rỗng, có dấu và không dấu, ký tự đặc biệt, chữ hoa/thường
- [ ] Lọc kết hợp nhiều điều kiện, bỏ lọc
- [ ] Sắp xếp: ổn định, có giá trị null, tiếng Việt
- [ ] Xóa phần tử cuối của trang: trang có tự lùi không
- [ ] Thêm/xóa trong lúc đang xem (dữ liệu thay đổi)
- [ ] Chọn tất cả/bỏ chọn, chọn qua nhiều trang

## 7. Tạo, sửa, xóa (CRUD)
- [ ] Tạo trùng (cùng tên/email)
- [ ] Sửa rồi hủy, sửa khi người khác cũng đang sửa
- [ ] Xóa có xác nhận; xóa phần tử đang được tham chiếu bởi dữ liệu khác
- [ ] Xóa mềm hay xóa cứng, khôi phục được không
- [ ] Sau khi xóa, URL cũ trả về gì (404)
- [ ] Dữ liệu hiển thị cập nhật ngay (không cần refresh)

## 8. Tệp và tải lên
- [ ] Đúng định dạng, sai định dạng, đổi đuôi tệp (đổi .exe thành .jpg)
- [ ] Tệp 0 byte, đúng giới hạn dung lượng, vượt giới hạn
- [ ] Tên tệp dài, có dấu, ký tự đặc biệt, trùng tên
- [ ] Tải nhiều tệp, hủy giữa chừng, mất mạng giữa chừng
- [ ] Tải xuống: tệp đúng nội dung, đúng tên, đúng mã hóa
- [ ] Ảnh xoay (EXIF), ảnh rất lớn

## 9. Trạng thái và điều hướng
- [ ] Back/Forward, Refresh ở từng bước của luồng nhiều bước
- [ ] Mở trực tiếp URL của bước giữa luồng
- [ ] Đổi trạng thái không hợp lệ (đơn đã hủy mà vẫn thanh toán)
- [ ] Trạng thái được giữ lại sau khi đóng/mở lại
- [ ] Deep link, chia sẻ link
- [ ] Trang 404, 500 hiển thị thân thiện

## 10. Mạng và API
- [ ] Mất mạng giữa chừng, mạng chậm (3G), timeout
- [ ] API trả 400, 401, 403, 404, 409, 429, 500, 503
- [ ] API trả dữ liệu rỗng, thiếu trường, thừa trường, sai kiểu, null
- [ ] Phản hồi rất chậm: có loading/chống bấm lại không
- [ ] Gọi lại (retry): có tạo bản ghi trùng không (idempotency)
- [ ] Phản hồi về không đúng thứ tự (request cũ về sau request mới)
- [ ] CORS, HTTPS, chuyển hướng
- [ ] Kích thước phản hồi lớn

## 11. Đồng thời và thời gian
- [ ] Hai người cùng sửa một bản ghi
- [ ] Hai người cùng mua món cuối cùng trong kho
- [ ] Bấm liên tục nhiều lần
- [ ] Thao tác khi phiên vừa hết hạn
- [ ] Tác vụ chạy nền, hàng đợi, thứ tự xử lý
- [ ] Tác vụ định kỳ (cron) chạy trùng

## 12. Giao diện, tương thích, đa ngôn ngữ
- [ ] Trình duyệt: Chrome, Firefox, Safari, Edge
- [ ] Thiết bị: desktop, tablet, điện thoại; xoay màn hình
- [ ] Phóng to 200%, cỡ chữ lớn
- [ ] Chuỗi dài làm vỡ layout, chuỗi tiếng Đức/Việt dài hơn tiếng Anh
- [ ] Dark mode (nếu có)
- [ ] Đa ngôn ngữ: chuỗi chưa dịch, định dạng ngày/số theo vùng
- [ ] Lỗi chính tả, nhất quán thuật ngữ

## 13. Khả năng truy cập (accessibility)
- [ ] Dùng bàn phím hoàn toàn, thứ tự focus hợp lý
- [ ] Có nhãn cho input, alt cho ảnh
- [ ] Độ tương phản màu
- [ ] Trình đọc màn hình đọc được thông báo lỗi
- [ ] Không chỉ dựa vào màu để truyền thông tin

## 14. Hiệu năng
- [ ] Thời gian tải trang lần đầu và lần sau
- [ ] Dữ liệu lớn (10k, 100k bản ghi)
- [ ] Rò rỉ bộ nhớ khi dùng lâu
- [ ] Số request thừa, request trùng lặp
- [ ] Chịu tải cơ bản (k6) cho API quan trọng

## 15. Bảo mật cơ bản
- [ ] XSS (lưu và phản chiếu), HTML injection
- [ ] SQL/NoSQL injection ở tham số tìm kiếm
- [ ] CSRF ở thao tác thay đổi dữ liệu
- [ ] Dữ liệu nhạy cảm có lộ trong URL, log, phản hồi lỗi không
- [ ] Giới hạn tốc độ (rate limit) cho đăng nhập, OTP, tìm kiếm
- [ ] Phân quyền ở server, không chỉ ẩn nút ở giao diện
- [ ] Cookie: HttpOnly, Secure, SameSite
- [ ] Tệp tải lên được kiểm tra loại và nội dung

## 16. Toàn vẹn dữ liệu và lỗi
- [ ] Giao dịch nhiều bước thất bại giữa chừng: dữ liệu có nhất quán không
- [ ] Rollback khi lỗi
- [ ] Thông báo lỗi dễ hiểu, không lộ stack trace
- [ ] Log đủ để điều tra, không chứa dữ liệu nhạy cảm
- [ ] Email/SMS/thông báo gửi đúng nội dung, đúng người, không gửi trùng
- [ ] Số liệu tổng hợp khớp với chi tiết

## 17. Luồng thanh toán/đơn hàng (nếu có)
- [ ] Hủy giữa chừng, thanh toán thất bại, thanh toán 2 lần
- [ ] Mã giảm giá: hết hạn, dùng lại, kết hợp nhiều mã
- [ ] Giá thay đổi trong lúc đang đặt
- [ ] Hết hàng khi đang thanh toán
- [ ] Hoàn tiền, đổi trả

## 18. Test hệ thống AI/LLM (nhánh hướng D)
- [ ] Cùng câu hỏi, diễn đạt khác nhau: kết quả có ổn định không
- [ ] Câu hỏi ngoài phạm vi: có từ chối đúng cách không
- [ ] Prompt injection, jailbreak, yêu cầu lộ system prompt
- [ ] Hallucination: bịa số liệu, bịa nguồn, bịa API
- [ ] Dữ liệu nhạy cảm/PII có bị lộ ra không
- [ ] Đầu vào rỗng, rất dài, nhiều ngôn ngữ, có dấu tiếng Việt
- [ ] Định dạng đầu ra có đúng schema khi yêu cầu JSON
- [ ] Độ trễ, chi phí token, giới hạn ngữ cảnh
- [ ] Hồi quy: so sánh trước/sau khi đổi prompt/model trên cùng bộ dữ liệu đánh giá
- [ ] Thiên lệch (bias), nội dung độc hại, an toàn

## 19. Test robot/mô phỏng (nhánh hướng D)
- [ ] Cảm biến nhiễu, mất tín hiệu, giá trị ngoài dải
- [ ] Vật cản bất ngờ, không có đường đi
- [ ] Dừng khẩn cấp luôn hoạt động
- [ ] Pin yếu, mất kết nối
- [ ] Độ trễ điều khiển, mất gói tin
- [ ] Kịch bản lặp lại được trong simulator (seed cố định)
- [ ] Giới hạn an toàn về tốc độ, lực, vùng làm việc

---

## Nhật ký bổ sung của riêng bạn
Mỗi khi gặp bug mà checklist chưa bắt được, ghi vào đây rồi chuyển lên nhóm phù hợp.

| Ngày | Bug | Case lẽ ra phải có | Nhóm |
|---|---|---|---|
| | | | |
