---
group: m3
id: m3-tong-quan
title: M3 · Tổng quan Playwright Java
icon: pi pi-compass
summary: Bản đồ 5 lesson M3, tiến độ đã làm, mẹo làm bài trên Coach. Đọc trang này trước, rồi vào từng lesson.
---

Module **M3 Playwright Java 1.31.0** của Automation Coach: 5 lesson, tổng 15 Q&A, 25 Live Coding, 10 lab. Mỗi lesson có một trang riêng bên dưới, cùng một khuôn: **Q&A, Live Coding, Checkpoint**.

## Bản đồ 5 lesson

| Lesson | Chủ đề | Hàm chính | Trang | Tiến độ |
|---|---|---|---|---|
| 1 | Browser, điều hướng, nhập liệu | `newContext`, `navigate`, `fill`, `check`, `clear`, `press`, `inputValue` | M3 · L1 | xong (Q&A 3/3, Code 4/4, Checkpoint 2/2) |
| 2 | Dropdown, hover, kéo thả, `fillForm` | `selectOption`, `hover`, `dblclick`, `dragTo` | M3 · L2 | xong (Q&A 3/3, Code 5/5, Checkpoint 2/2) |
| 3 | Đọc giá trị và bảng web | `innerText`, `allInnerTexts`, `count`, `nth` | M3 · L3 | Q&A 3/3, Code 7/8 (bài 7 xong, còn bài 8 bảng phân trang) |
| 4 | Chờ tự động, assertion | `waitFor`, `assertThat(locator)` | chưa làm | |
| 5 | Dialog, popup, upload, download | `onceDialog`, `waitForPopup`, `setInputFiles`, `waitForDownload` | chưa làm | |

## Năm ý quan trọng nhất đã học

1. **Mỗi test một `BrowserContext`**: nhẹ, cách ly cookie và session.
2. **Đừng đọc rồi so ngay**: dùng `assertThat(...)` hoặc `waitFor()` để tự chờ, không dùng `Thread.sleep`.
3. **Hành động tự chờ, đọc thì không**: `click()`, `fill()` chờ phần tử sẵn sàng; `count()`, `allInnerTexts()` đọc ngay lúc đó.
4. **`check()` thay `click()`** cho checkbox và radio: gọi lại không bị bỏ chọn.
5. **Bảng xáo cột**: lấy chỉ số cột từ tiêu đề (`count(preceding-sibling::th) + 1`), không gõ cứng `td[3]`.

## Mẹo làm bài trên Coach

- Ô Q&A chấm bằng AI theo rubric, nên viết **tiếng Anh, nói đơn giản**, đủ ý: **cái gì, vì sao, hệ quả**. Viết tiếng Việt thì không qua.
- Trang M3 hay tự nhảy về câu Q1 sau vài giây; kiểm tra tiêu đề câu hỏi trước khi bấm **Check Answer**, kẻo chấm nhầm câu.
- Điểm tốt nhất (Best Score) được giữ, nộp lại không làm mất điểm đã qua.
- Code Live Coding nộp **không comment**; bộ test của Coach kiểm tra bằng cách đọc code (ví dụ có `.fill(` và `.check(`), không chạy trình duyệt thật.

## Code đã lưu

Thư mục `playwright-java-starter/src/test/java/qa/starter/coach/m3/`, chia theo lesson (`lesson1`, `lesson2`, `lesson3`), có comment giải thích. Xem `README.md` trong thư mục đó.
