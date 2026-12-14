# 03-coach-m1 – Bài tập luyện từ Automation Coach, phần M1

10 lesson · 39 test JUnit. Mỗi lesson là một file Java **khung (stub)** có đề + comment hướng dẫn tiếng Việt; bạn viết code cho tới khi test **xanh**.
Các ví dụ lấy thẳng từ câu hỏi Q&A và bài Live Coding trên Coach (so sánh `"false / true"`, `env = env`, trace `0 1 3 Done:4`, `apac:standard`...).

Xem tóm tắt lý thuyết trong [TOM-TAT-M1.md](TOM-TAT-M1.md).

## Cách làm

Cần JDK 17 trở lên và Maven (`java -version`, `mvn -v`). Đứng ở thư mục `03-coach-m1`:

```powershell
mvn test -Dtest=L01KieuDuLieuTest
```

1. Mở `src/main/java/coachm1/l01/L01KieuDuLieu.java`, đọc comment từng bài.
2. Thay dòng `throw new UnsupportedOperationException("TODO Bai N")` bằng code thật.
3. Chạy test của lesson đó. Chạy một bài: `mvn test -Dtest=L01KieuDuLieuTest#bai2_isStatusActive`. Chạy tất cả: `mvn test`.

> Ban đầu hầu hết test **đỏ** – bình thường (chưa có code). Đừng sửa file trong `src/test`.
> Ngoại lệ: bài 1 của L05 cho sẵn `super(ownerName)` nên test đó xanh sẵn, phần còn lại bạn tự làm.

## Cấu trúc

```
03-coach-m1/
├─ pom.xml
├─ TOM-TAT-M1.md                   <- tóm tắt cả 10 lesson (đọc nhanh)
├─ src/main/java/coachm1/lNN/      <- ĐỀ BÀI: bạn viết code ở đây
├─ src/test/java/coachm1/lNN/      <- test chấm bài (có sẵn, không sửa)
└─ dap-an/lNN/                     <- đáp án (tự thử trước khi xem!)
```

| Lesson | Chủ đề | Class |
|---|---|---|
| 1 | Biến, kiểu, scope, so sánh String an toàn null | `L01KieuDuLieu` |
| 2 | Toán tử, short-circuit, ternary, static/final | `L02ToanTu` |
| 3 | Luồng điều khiển, break/continue, unreachable | `L03DieuKhienLuong` |
| 4 | Method, overloading, String | `L04MethodString` |
| 5 | OOP, constructor, đóng gói | `L05Oop` |
| 6 | Kế thừa, abstract, đa hình | `L06KeThua` |
| 7 | Kiểu Object, instanceof, gom lỗi | `L07KieuObject` |
| 8 | Collections, map lồng | `L08Collections` |
| 9 | Date-Time, checked/unchecked, Error vs Exception | `L09DateTimeException` |
| 10 | Maven GAV, `-D`, ThreadLocal | `L10MavenThreadLocal` |

## Kiểm tra đáp án

Copy `dap-an/*` đè lên `src/main/java/coachm1/` (làm trên bản sao thôi) rồi `mvn test` → phải xanh 39/39.
