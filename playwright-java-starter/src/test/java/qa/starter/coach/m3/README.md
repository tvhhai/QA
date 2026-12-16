# Code mẫu Coach M3 (Playwright Java 1.31.0)

Mỗi lesson một thư mục, mỗi lesson **một class** gom mọi bài Live Coding đã qua trên Coach (có comment giải thích).
Tóm tắt kiến thức: trang web **M3 · Tổng quan** và các trang **M3 · L1, L2, L3**.

| Thư mục | Nội dung | File |
|---|---|---|
| `lesson1/` | Browser, điều hướng, nhập liệu | `Lesson1Basics` (bài 1 đến 4 và Checkpoint) |
| `lesson2/` | dropdown, hover, kéo thả, fillForm | `Lesson2Widgets` (bài 1 đến 5) |
| `lesson3/` | đọc giá trị và bảng | `Lesson3Tables` (bài 1 đến 8) |
| `lesson4/` | chờ + assert web-first | `Lesson4Waits` |
| `lesson5/` | dialog, tab mới, upload, download | `Lesson5Popups` |

Test tương ứng ở `src/test/java/qa/starter/tests/coach/m3/lessonN/` (`...Test` có assert, `...TryTest` chỉ in kết quả). File upload mẫu: `src/test/resources/files/`.
