# Code mẫu Coach M3 (Playwright Java 1.31.0)

Mỗi lesson một thư mục, mỗi file là các bài Live Coding đã qua trên Coach (có comment giải thích).
Tóm tắt kiến thức: trang web **M3 · Tổng quan** và các trang **M3 · L1, L2, L3**.

| Thư mục | Nội dung | File |
|---|---|---|
| `lesson1/` | Browser, điều hướng, nhập liệu | `Lesson1WarmUp`, `Lesson1BasicContactForm`, `Lesson1GuiChoices`, `Lesson1WikipediaSearch`, `Lesson1Checkpoint` |
| `lesson2/` | dropdown, hover, kéo thả, fillForm | `Lesson2CoreWidgets`, `Lesson2HoverAndColors`, `Lesson2ComboAndAnimals`, `Lesson2CopyAndCalendar`, `Lesson2FormFiller` |
| `lesson3/` | đọc giá trị và bảng | `Lesson3BookTable` (bài 1 đến 3), `Lesson3TaskTable` (bài 4 đến 6) |
| `lesson4/` | chờ + assert web-first (KHUNG, còn TODO) | `Lesson4Waits` |
| `lesson5/` | dialog, tab mới, upload, download (KHUNG, còn TODO) | `Lesson5Popups` |

Test tương ứng ở `src/test/java/qa/starter/tests/coach/m3/lessonN/` (`...Test` có assert, `...TryTest` chỉ in kết quả). File upload mẫu: `src/test/resources/files/`.
