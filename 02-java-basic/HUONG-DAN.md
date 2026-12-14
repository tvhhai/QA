# 02-java-basic – Bài tập Java basic (có test chấm tự động)

15 chương · 108 bài tập · 110 test JUnit (chương 12–15 dùng các tính năng Java 21; dự án yêu cầu JDK 25). Mỗi chương là một file Java **khung (stub)** có sẵn đề; bạn viết code cho tới khi test chuyển **xanh**.

Tài liệu đọc (lý thuyết, sơ đồ, gợi ý) nằm ở web `../java-basic-docs` (xem README ở đó).

Các bài ghi *"bổ sung từ Automation Coach M1"* là ví dụ lấy từ khóa Automation Coach (bẫy hay gặp: `==` vs `equals`, `&&` vs `&`, `x++ + ++x`, `LocalDate` bất biến, `ThreadLocal`...). Bản tóm tắt cả 10 lesson: [TOM-TAT-M1.md](TOM-TAT-M1.md) (cũng có trang "Tóm tắt Automation Coach M1" trên web tài liệu).

## Cách làm

1. Mở thư mục `02-java-basic` bằng IntelliJ / VS Code (cần **JDK 25** (khuyên dùng Eclipse Temurin, miễn phí cho doanh nghiệp) và Maven; kiểm tra bằng `java -version` và `mvn -v`).
2. Mở file chương, ví dụ `src/main/java/javabasic/ch01/Ch01CoBan.java`.
3. Thay các dòng `throw new UnsupportedOperationException("TODO ...")` bằng code thật.
4. Chạy test của riêng chương đó (PowerShell, đứng ở `02-java-basic`):

```powershell
mvn test -Dtest=Ch01CoBanTest
```

Chạy một bài: `mvn test -Dtest=Ch01CoBanTest#bai1_tinhTuoi`. Chạy tất cả: `mvn test`.

> Ban đầu **mọi test đều đỏ** — đó là bình thường (chưa có code). Đừng sửa file trong `src/test`.

## Cấu trúc

```
02-java-basic/
├─ pom.xml
├─ src/main/java/javabasic/chXX/   <- ĐỀ BÀI: bạn viết code ở đây
├─ src/test/java/javabasic/chXX/   <- test chấm bài (có sẵn, không sửa)
├─ dap-an/chXX/                    <- đáp án (tự thử trước khi xem!)
└─ tools/verify.sh                 <- kiểm tra bộ bài: stub đỏ, đáp án xanh
```

| Chương | Chủ đề | Class |
|---|---|---|
| 1 | Làm quen, kiểu dữ liệu, ép kiểu | `Ch01CoBan` |
| 2 | Toán tử, if/else, switch | `Ch02RenhNhanh` |
| 3 | Vòng lặp | `Ch03VongLap` |
| 4 | Mảng, String | `Ch04MangChuoi` |
| 5 | Method, overloading, đệ quy | `Ch05Method` |
| 6 | OOP cơ bản | `Ch06Oop` |
| 7 | Kế thừa, interface, đa hình | `Ch07DaHinh` |
| 8 | Collections | `Ch08Collections` |
| 9 | Exception | `Ch09Exception` |
| 10 | enum, record, lambda, Stream, Optional | `Ch10Modern` |
| 11 | Bài tổng hợp cơ bản: Test Case Manager | `Ch11QuanLyTestCase` |
| 12 | Generics, so sánh, class lồng nhau | `Ch12Generics` |
| 13 | Regex, text block, ngày giờ, BigDecimal | `Ch13XuLy` |
| 14 | File, JSON (Jackson), annotation | `Ch14FileJson` |
| 15 | Java 17→21: pattern, sealed, virtual thread | `Ch15Java21` |

## Kiểm tra đáp án

`bash tools/verify.sh` copy dự án ra thư mục tạm, chạy test với bản khung (phải đỏ) rồi phủ `dap-an/` lên (phải xanh 110/110). Không đụng vào bài làm của bạn.

## Lưu ý về JDK (Java 25)

- Dự án đặt `maven.compiler.release` = **25**; Maven dùng JDK ở biến `JAVA_HOME`. Nếu máy có nhiều JDK, trỏ `JAVA_HOME` và cấu hình IDE về JDK 25 trước khi chạy `mvn test`, nếu không sẽ báo lỗi `release version 25 not supported`.
- Chương 1–11 là cú pháp Java 17 trở xuống, chạy được trên 25. Chương 12–15 dùng thêm Jackson (đã khai báo trong `pom.xml`) và các tính năng Java 21.
- Xem trang "Java 17 vs 21" trên web tài liệu để biết khác biệt và rủi ro khi nâng.
