## fde | Học FDE song song

**Forward Deployed Engineer (FDE)** làm việc trực tiếp với người dùng để tìm đúng vấn đề, dựng bản thử, tích hợp hệ thống và theo dõi kết quả sau triển khai. Kinh nghiệm làm giao diện và đọc hành vi người dùng giúp bạn bắt đầu từ một luồng cụ thể.

### Dự án gợi ý cho khóa học

Xây một trợ lý tra cứu quy trình QA cho nhóm dự án. Bắt đầu với một bộ tài liệu mẫu được phép sử dụng. Chọn một việc người dùng thường làm, chẳng hạn tìm đúng bước tái hiện một lỗi cũ.

| Mốc | Việc cần làm | Bằng chứng |
|---|---|---|
| Trước khóa | Ghi lại cách người dùng tra cứu và bao lâu thì có câu trả lời | Một luồng hiện tại và tiêu chí nghiệm thu |
| Có API | Nối giao diện với backend, SQL và nguồn tài liệu | Một yêu cầu chạy từ đầu đến cuối, có xử lý dữ liệu trống |
| Có bản thử | Thêm truy xuất tài liệu, trích nguồn và trường hợp không đủ thông tin | Tập câu hỏi kèm đáp án kỳ vọng |
| Triển khai | Chạy kiểm thử hồi quy trong CI và theo dõi lỗi | Demo, độ chính xác, chi phí và thời gian phản hồi |
| Sau demo | Quan sát người dùng thật, sửa một điểm gây vướng | So sánh thời gian tra cứu trước và sau |

Đối chiếu từng bài của khóa FDE với danh sách bên dưới khi nhận được đề cương. Tận dụng lại phần API, CI/CD, Docker, debug và đánh giá AI từ QA. Dành thời gian riêng cho backend, dữ liệu, cloud, xác định phạm vi và giao tiếp với khách hàng.

## directions | Hướng phát triển

Sau 12 tháng, chọn hướng dựa trên sản phẩm đã làm, phản hồi nhận được và loại công việc bạn muốn tiếp tục. Xem lại lựa chọn mỗi 6 tháng.

### AI và Robotics

Mục tiêu dài hạn trong lộ trình gốc. Bắt đầu bằng kiểm thử một hệ thống AI hoặc hành vi robot mô phỏng. Học Python, đánh giá LLM/RAG, toán và ML nền tảng, ROS 2. Chọn một bài toán đo được để tránh học dàn trải.

### FDE

Theo song song từ đầu. Đưa một ứng dụng qua các bước tìm hiểu người dùng, tích hợp, triển khai và cải tiến. Đánh giá bằng kết quả sử dụng thực tế. Giới hạn phạm vi để có bản chạy được sớm.

### SDET và Test Architect

Học thiết kế framework, contract test, hiệu năng và observability. Thử xây một bộ kiểm thử hai nhóm có thể dùng chung. Giữ liên hệ với mục tiêu AI bằng một bộ eval chạy trong CI.

### Phân tích nghiệp vụ

Luyện user story, SQL, sơ đồ quy trình và trình bày. Viết tiêu chí nghiệm thu cho ba tính năng thật. Chọn các kỹ năng hỗ trợ FDE nếu bạn vẫn ưu tiên công việc lập trình.

### QA Lead và Test Manager

Thử hướng dẫn một hoặc hai thành viên và lập chiến lược test cho một bản phát hành. Cân nhắc mức độ bạn muốn dành thời gian cho điều phối, đánh giá rủi ro và báo cáo so với viết code.

## testing | Thiết kế test

Dùng **SFDIPOT** của James Bach để rà một tính năng. Ví dụ dưới đây dùng màn hình gửi yêu cầu cho trợ lý tra cứu.

| Góc nhìn | Câu hỏi nên thử |
|---|---|
| S · Structure | Thiếu cấu hình hoặc một dịch vụ phụ thuộc thì sao? |
| F · Function | Câu trả lời có đúng nguồn và đúng phạm vi yêu cầu? |
| D · Data | Dữ liệu rỗng, trùng, quá dài hoặc sai định dạng được xử lý thế nào? |
| I · Interfaces | API chậm, trả lỗi hoặc đổi cấu trúc phản hồi thì UI hiển thị gì? |
| P · Platform | Mạng yếu, màn hình nhỏ hoặc trình duyệt khác có thay đổi hành vi? |
| O · Operations | Người dùng mới có biết cách sửa một yêu cầu nhập sai? |
| T · Time | Bấm gửi hai lần, hai yêu cầu về ngược thứ tự hoặc phiên hết hạn thì sao? |

Mở `playwright-java-starter/test-checklist.md` khi test một tính năng. Sau mỗi lỗi lọt qua bản phát hành, bổ sung tình huống có thể phát hiện lỗi đó.

## setup | Java và Playwright

### Chuẩn bị môi trường

Cả `02-java-basic` và `playwright-java-starter` trong workspace này dùng **JDK 21**. Đặt Project SDK và Maven runner cùng phiên bản. Có thể dùng Eclipse Temurin. Kiểm tra chính sách và điều khoản của bản JDK được chọn trước khi triển khai.

```powershell
java -version
mvn -version
```

Dùng IntelliJ IDEA hoặc VS Code để debug, Git để quản lý thay đổi, Maven để chạy JUnit và Playwright. Postman giúp thử API, DBeaver giúp đối chiếu dữ liệu. Thêm Allure nếu dự án cần báo cáo.

### Chạy bộ test mẫu

Từ thư mục gốc QA, vào dự án mẫu rồi chọn một lệnh chạy test. Lần đầu cần mạng để tải thư viện và trình duyệt.

```powershell
cd playwright-java-starter
mvn test
mvn test -Dheaded=true
mvn test -Dtest=TodoMvcTest
mvn test -Dgroups=smoke
```

### Đọc lỗi bằng trace

Ảnh và trace nằm trong `target/playwright/`. Thay `ten-test-trace.zip` bằng tên file của lần chạy lỗi.

```powershell
mvn exec:java -e "-Dexec.classpathScope=test" "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=show-trace target/playwright/ten-test-trace.zip"
```

Để ghi lại thao tác mẫu bằng codegen, chạy lệnh sau.

```powershell
mvn exec:java -e "-Dexec.classpathScope=test" "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=codegen https://demo.playwright.dev/todomvc"
```

So sánh DOM, locator và thời điểm phản hồi. Dùng assertion chờ theo điều kiện thay cho `Thread.sleep`.

## faq | Hỏi đáp QA

### Có thể dùng AI để viết toàn bộ automation không?

AI có thể viết bản nháp. Người làm QA vẫn cần chọn rủi ro cần kiểm tra, xác định kết quả đúng và kiểm chứng rằng test thất bại khi sản phẩm sai. Tách dữ liệu, fixture và Page Object để bộ test dễ bảo trì.

### Kinh nghiệm frontend giúp gì?

Dùng hiểu biết về DOM, render lại và bất đồng bộ để điều tra lỗi timing. Tổ chức component object theo các cụm giao diện có thể tái sử dụng. Kiểm tra cả trạng thái chờ, rỗng và lỗi.

### Làm thế nào để đủ độ bao phủ?

Ưu tiên hậu quả và xác suất. Dùng phân vùng tương đương, giá trị biên, bảng quyết định và chuyển trạng thái. Kiểm tra logic ở tầng unit, tích hợp ở API và giữ E2E cho luồng quan trọng.

### Dự án quá rộng thì bắt đầu ở đâu?

Chọn một luồng chính, liệt kê dữ liệu đọc và ghi, dịch vụ phụ thuộc và tính năng dùng chung dữ liệu. Dùng bản đồ này để chọn phạm vi hồi quy sau mỗi thay đổi.

### Đánh giá hiệu quả bằng số bug có đủ không?

Theo dõi mức nghiêm trọng của lỗi lọt ra ngoài, rủi ro đã bao phủ, thời gian phát hiện lỗi, tỷ lệ flaky và thời gian chạy suite. Ghi nhận cả lỗi phát hiện khi xem xét yêu cầu.

### Làm gì khi lọt lỗi nghiêm trọng?

Ghi lại phạm vi kiểm tra, tác động, nguyên nhân và điểm quy trình đã bỏ sót. Cùng nhóm bổ sung test hồi quy, cập nhật checklist và báo rõ rủi ro còn lại trước bản phát hành tiếp theo.

### QA tham gia kiểm thử bảo mật ở mức nào?

Thống nhất phạm vi với nhóm chuyên trách. QA có thể kiểm tra quyền truy cập theo yêu cầu và phối hợp xử lý cảnh báo dependency trong CI. Các đánh giá chuyên sâu cần phạm vi được ủy quyền riêng.

### Làm sao để test chạy nhanh mà vẫn chính xác?

Tạo dữ liệu bằng API, dùng context độc lập, chờ theo điều kiện và chọn locator ổn định. Chạy song song khi dữ liệu đã tách biệt. Chỉ trừu tượng hóa các thao tác lặp lại có ý nghĩa rõ ràng.
