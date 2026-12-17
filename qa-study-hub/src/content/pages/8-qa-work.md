---
id: qa-work
group: foundation
title: QA trong dự án từ nhận yêu cầu đến báo lỗi
icon: pi pi-briefcase
summary: Thực hành trên một yêu cầu mua hàng. Dùng ví dụ này để kể lại cách bạn làm việc khi phỏng vấn.
---

## Từ yêu cầu đến test case {#qa-work-s1}

Khách đủ 18 tuổi được đặt hàng. Một lần bấm thanh toán chỉ được tạo một đơn. Trước khi kiểm thử, hỏi người phụ trách sản phẩm xem tuổi tính theo ngày sinh hay theo năm và xử lý thế nào nếu thiếu dữ liệu.

**Test case** là hướng dẫn để một người khác có thể kiểm tra lại cùng một việc.

| Phần | Ví dụ |
|---|---|
| Điều kiện ban đầu | Khách đã đăng nhập, trong giỏ có một sản phẩm còn hàng |
| Dữ liệu | Khách vừa tròn 18 tuổi hôm nay |
| Thao tác | Chọn thanh toán rồi bấm xác nhận một lần |
| Kỳ vọng | Một đơn được tạo, số tiền bị trừ đúng một lần |
| Kiểm chứng | So mã đơn trên giao diện với lịch sử đơn và giao dịch thử |

**Giá trị biên.** Nếu hệ thống nhận số tuổi nguyên, thử 17, 18, 19. Ba số này giúp phát hiện lỗi dùng `> 18` thay cho `>= 18`. Nếu dùng ngày sinh, thử thêm người ngày mai mới đủ tuổi. Đừng quên trường trống.

Với bản mới, chạy **smoke test** để biết các chức năng chính còn dùng được không. Sau khi sửa lỗi đơn trùng, **retest** bằng chính các bước từng gây lỗi. **Regression testing** kiểm tra xem sửa đổi có ảnh hưởng đến luồng mua hàng khác như thanh toán bằng ví hay hoàn tiền không.

Nên tự động hóa sớm các ca quan trọng có đầu vào ổn định, kết quả đo được và phải chạy nhiều lần. Thử khám phá thủ công các tình huống mới như đóng tab giữa lúc đang thanh toán.

## Jira và một báo cáo lỗi có thể làm lại {#qa-work-s2}

Jira theo dõi công việc của nhóm. Mỗi việc có một mã, người phụ trách và trạng thái. Một **bug** ghi lại điểm khác biệt giữa điều phải xảy ra và điều thực tế xảy ra.

**QA-42 · Bấm Xác nhận một lần tạo hai đơn hàng**

- Môi trường thử nghiệm, bản 1.8, Chrome, tài khoản khách hàng đủ tuổi.
- Cho một sản phẩm vào giỏ, mở thanh toán, bấm Xác nhận một lần. Mở lịch sử đơn hàng.
- Mong đợi một đơn. Thực tế có hai mã đơn cho cùng một giao dịch. Tái hiện được 2 trong 3 lần thử.
- Đính kèm video, thời điểm, mã truy vết đã loại dữ liệu nhạy cảm. Kiểm tra cả giao dịch trước khi kết luận khách bị trừ tiền hai lần.

Tìm lỗi tương tự trước khi tạo mới. Nếu đã có, bổ sung bằng chứng và liên kết tới lỗi gốc. Nếu dev chưa gặp lại, so phiên bản, quyền tài khoản, dữ liệu và tốc độ mạng rồi thử cùng nhau.

Ví dụ một **workflow** là Mới → Đang sửa → Chờ QA → Hoàn tất. Mỗi điểm là một trạng thái, mỗi mũi tên là một chuyển trạng thái được phép. Nếu vẫn lỗi, ghi bản đã thử và chuyển lại cho dev theo quy trình của nhóm.

**Severity** đo ảnh hưởng, ví dụ mất tiền. **Priority** cho biết cần xử lý sớm thế nào. Lỗi chữ trên trang quảng cáo có thể ít ảnh hưởng chức năng nhưng cần sửa ngay trước giờ ra mắt. Tên trường và quy trình có thể khác giữa các dự án. [Xem cách Jira tổ chức workflow](https://support.atlassian.com/jira-software-cloud/docs/workflows-and-statuses-for-boards-in-business-projects/).

## Agile và Scrum trong một Sprint {#qa-work-s3}

**Agile** đề cao phản hồi và điều chỉnh sớm. Ví dụ, nhóm đưa luồng mua hàng nhỏ cho khách thử trước để phát hiện họ cần xem tổng phí ở bước nào. **Scrum** là một khung làm việc giúp nhóm kiểm tra và điều chỉnh sản phẩm theo những khoảng thời gian cố định gọi là Sprint, tối đa một tháng.

Trong ví dụ này, Product Owner sắp xếp ưu tiên công việc để tối đa hóa giá trị. Developers tạo ra phần sản phẩm dùng được, bao gồm cả công việc kiểm thử. Scrum Master giúp nhóm áp dụng Scrum và cải thiện hiệu quả.

| Thời điểm | Việc QA có thể làm |
|---|---|
| Sprint Planning | Cùng nhóm đặt mục tiêu thanh toán an toàn, chọn việc và dự kiến cách kiểm thử |
| Trong Sprint | Làm rõ yêu cầu, chuẩn bị tài khoản, thử ngay khi có thay đổi |
| Daily Scrum | Cùng Developers xem tiến độ tới mục tiêu và điều chỉnh kế hoạch, ví dụ phối hợp cấp lại tài khoản hết hạn |
| Sprint Review | Xem kết quả với các bên liên quan và thảo luận thay đổi tiếp theo |
| Sprint Retrospective | Cải thiện cách làm việc, ví dụ tự tạo tài khoản thử trước mỗi lần chạy |

**Acceptance criteria** cho đơn hàng này có thể yêu cầu người đủ 18 tuổi mua được hàng. **Definition of Done** là chuẩn chất lượng chung cho phần sản phẩm tăng thêm, ví dụ mã đã được rà soát và các kiểm tra bắt buộc đều đạt. Chỉ đạt điều kiện về tuổi chưa đủ để tuyên bố hoàn tất.

Đọc thêm [Agile Manifesto](https://agilemanifesto.org/) và [Scrum Guide](https://scrumguides.org/scrum-guide.html).

## Tận dụng kinh nghiệm frontend {#qa-work-s4}

Khi bấm nút mà màn hình không đổi, lần theo luồng **thao tác → gửi yêu cầu → nhận phản hồi → hiển thị**.

1. Trong Elements, xem nút có bị vô hiệu hóa hoặc bị lớp khác che không. Trong Console, kiểm tra lỗi JavaScript.
2. Trong Network, nếu không có yêu cầu, kiểm tra validation và sự kiện click. Nếu có hai yêu cầu, ghi lại thời điểm và dữ liệu tương ứng.
3. Nếu API trả về một đơn nhưng giao diện hiện hai dòng, so trạng thái trong ứng dụng với dữ liệu API trước khi kết luận nguyên nhân.
4. Dùng phản hồi giả lập để thử giao diện khi máy chủ chậm hoặc báo lỗi. Kiểm tra tích hợp với dịch vụ thật trên môi trường thử để phát hiện khác biệt.

Khi phỏng vấn, thay ví dụ bằng trải nghiệm thật. Một câu trả lời ngắn có thể gồm vấn đề, việc bạn làm và điều bạn xác minh được. Nếu chưa rõ phạm vi, hỏi “Do you mean the UI or the API?” rồi mới trả lời.