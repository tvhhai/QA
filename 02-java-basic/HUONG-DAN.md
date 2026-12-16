# 02-java-basic – Bài tập Java basic (chạy code, in kết quả ra màn hình)

15 chương · 108 bài tập (chương 12–15 dùng các tính năng Java 21; dự án yêu cầu JDK 21). Mỗi chương là một file Java **khung (stub)** có sẵn đề; bạn viết code rồi **chạy chương trình để xem kết quả in ra** — không dùng test/JUnit.

Tài liệu đọc (lý thuyết, sơ đồ, gợi ý, và kết quả ngay sau lệnh in hoặc trong khối **Kết quả**) nằm ở web `../qa-study-hub` (xem README ở đó).

Các bài ghi *"bổ sung từ Automation Coach M1"* là ví dụ lấy từ khóa Automation Coach (bẫy hay gặp: `==` vs `equals`, `&&` vs `&`, `x++ + ++x`, `LocalDate` bất biến, `ThreadLocal`...). Bản tóm tắt cả 10 lesson: [TOM-TAT-M1.md](TOM-TAT-M1.md).

## Cách làm bài tập

1. Mở thư mục `02-java-basic` bằng IntelliJ / VS Code (cần **JDK 21** (khuyên dùng Eclipse Temurin, miễn phí cho doanh nghiệp) và Maven; kiểm tra bằng `java -version` và `mvn -v`).
2. Mở file chương, ví dụ `src/main/java/javabasic/ch01/Ch01CoBan.java`.
3. Thay các dòng `throw new UnsupportedOperationException("TODO ...")` bằng code thật.
4. Chạy thử chương đó — bấm **Run** ở hàm `main` của `Ch01CoBanChay.java` trong IDE, hoặc dùng PowerShell (đứng ở `02-java-basic`):

```powershell
.\tools\chay.ps1 ch01
```

Kết quả in ra từng dòng, ví dụ:

```
▶ Bai 1: tinhTuoi
  ✓ Ch01CoBan.tinhTuoi(2000, 2024)  ->  24        (đúng)
  ✗ Ch01CoBan.tinhTuoi(1990, 2024)  ->  0   (mong đợi: 34)   (chưa đúng, sửa lại)
  … chưa làm: TODO Bai 2                            (bài còn để nguyên throw)
=== Tổng kết: 10 đúng, 1 chưa đúng, 3 bài chưa làm ===
```

Mục tiêu: hết dòng `✗` và `… chưa làm`. Đừng sửa file `*Chay.java` (nó chỉ gọi code của bạn với dữ liệu mẫu và in kết quả).

## Chạy ví dụ trong tài liệu

Mỗi ví dụ trên web đều có file Java chạy được ở `src/main/java/javabasic/vidu/ViDuNN.java` (NN = số chương). Chạy:

```powershell
.\tools\chay.ps1 vidu05
```

Output in ra chính là phần "Kết quả khi chạy" dưới mỗi ví dụ trên web. Sửa ví dụ rồi chạy lại để tự thử nghiệm.

## Cấu trúc

```
02-java-basic/
├─ pom.xml
├─ src/main/java/javabasic/
│  ├─ chXX/        <- ĐỀ BÀI (ChXXTen.java: bạn viết code) + ChXXTenChay.java (chạy thử, in ✓/✗)
│  ├─ vidu/        <- ViDuNN.java: ví dụ của từng chương, chạy là thấy output
│  └─ chay/        <- Chay.java: hàm in kết quả dùng chung (không cần đọc)
├─ dap-an/chXX/    <- đáp án (tự thử trước khi xem!)
└─ tools/
   ├─ chay.ps1        <- chạy 1 chương (ch05) hoặc 1 ví dụ (vidu05)
   ├─ verify.ps1      <- kiểm tra bộ bài: phủ đáp án lên rồi chạy hết, phải 0 chưa đúng
   ├─ lay-output.ps1  <- chạy mọi ViDuNN rồi cập nhật khối "Kết quả" trên web tài liệu
   └─ chen-output.py  <- (lay-output.ps1 gọi) chèn output vào qa-study-hub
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

`.\tools\verify.ps1` copy dự án ra thư mục tạm, phủ `dap-an/` lên rồi chạy mọi `*Chay` — tất cả phải báo `0 chưa đúng, 0 bài chưa làm`. Không đụng vào bài làm của bạn.

## Lưu ý về JDK (Java 21)

- Dự án đặt `maven.compiler.release` = **21**; Maven dùng JDK ở biến `JAVA_HOME`. Nếu máy có nhiều JDK, trỏ `JAVA_HOME` và cấu hình IDE về JDK 21 trước khi chạy, nếu không sẽ báo lỗi `release version 21 not supported`.
- Chương 1–11 là cú pháp Java 17 trở xuống, chạy được trên 21. Chương 12–15 dùng thêm Jackson (đã khai báo trong `pom.xml`) và các tính năng Java 21.
- Xem trang "Java 17 vs 21" trên web tài liệu để biết khác biệt và rủi ro khi nâng.
