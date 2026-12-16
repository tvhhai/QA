---
group: playwright
icon: pi-play
title: Lệnh chạy nhanh (Maven, Playwright)
---
Chạy trong thư mục `playwright-java-starter`. **Mặc định test chạy ẩn (headless): không mở cửa sổ trình duyệt.** Muốn thấy trình duyệt thì thêm `-Dheaded=true`.

| Muốn | Lệnh | Kết quả |
|---|---|---|
| Chạy **ẩn**, không mở trình duyệt (mặc định) | `mvn test -Dtest=Lesson3ProductTableTest` | chạy nhanh, chỉ thấy log trong terminal |
| Chạy và **xem trình duyệt** | `mvn test -Dtest=Lesson3ProductTableTest -Dheaded=true` | cửa sổ Chromium mở, chạy xong tự đóng |
| Chạy **một test** trong class | `mvn test -Dtest="Lesson3ProductTableTest#bai7_selectsEveryProductAbove10Dollars"` | chỉ chạy hàm đó (nhớ để trong ngoặc kép) |
| Chạy các test cùng tiền tố tên | `mvn test -Dtest="Lesson3ProductTableTest#bai7*"` | chạy mọi hàm tên bắt đầu bằng `bai7` |
| Chạy **tất cả** test | `mvn test` | chạy hết, lâu hơn |
| Xem `System.out.println` | chạy **không có** `-q` | dòng in nằm giữa `Running ...` và `Tests run: ...` |
| Chỉ in khi có lỗi | thêm `-q` | test qua thì im lặng, hết dòng in |
| Xem **từng bước** trên trình duyệt | `$env:PWDEBUG = "1"; mvn test -Dtest=TênClass` | mở Playwright Inspector, bấm Step từng dòng |
| Tắt chế độ từng bước | `Remove-Item Env:PWDEBUG` | các lần chạy sau không bị dừng |
| Chỉ **biên dịch**, không chạy | `mvn test-compile` | báo lỗi cú pháp, không mở trình duyệt |
| Đổi trang gốc (todo app) | `mvn test -DbaseUrl=https://...` | ghi đè `BASE_URL` của `BaseUiTest` |
| Kiểm tra JDK Maven đang dùng | `mvn -v` | dòng `Java version` phải là **21** |
| Nạp lại JDK 21 trong terminal cũ | `$env:JAVA_HOME = [Environment]::GetEnvironmentVariable('JAVA_HOME','User')` | hết lỗi `class file version 65.0` |

Cách ghép: lệnh nền là `mvn test -Dtest=...`; thêm `-Dheaded=true` để xem trình duyệt; bỏ `-q` để thấy log.

:::tip Mẹo
- Muốn xem trình duyệt mà test chạy quá nhanh chớp tắt: dùng `PWDEBUG=1` để dừng từng bước.
- Tên test dài thì gõ tiền tố rồi thêm `*` (ví dụ `bai7*`), khỏi phải gõ nguyên tên hàm.
- Dán code vào Coach thì **xóa** mọi `System.out.println` và comment.
:::

:::danger Dễ sai
- Thêm `-q` rồi hỏi "sao không thấy log": `-q` ẩn mọi thứ khi test qua, kể cả dòng `println`.
- `-Dtest=Class#method` không để trong ngoặc kép → PowerShell có thể cắt sai ở dấu `#` hay `*`.
- `PWDEBUG=1` quên tắt → mọi lần chạy sau đều mở Inspector và dừng chờ.
- Terminal mở từ trước khi đổi `JAVA_HOME` vẫn dùng JDK cũ: mở terminal mới hoặc chạy lệnh nạp lại ở trên.
- Không có `-Dheaded=true` mà thấy trình duyệt không hiện: đúng rồi, mặc định chạy ẩn.
:::
