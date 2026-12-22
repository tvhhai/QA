# qa-study-hub

## Rule UI bắt buộc: nội dung chính luôn full width

- Mọi trang trong vùng main content (`.app-main`) phải dùng hết chiều ngang còn lại sau sidebar (và mục lục nếu có).
- KHÔNG đặt `max-width` để bó hẹp trang, khung đọc, đoạn văn, tiêu đề hay thẻ. Không dùng `ch` cho `max-width`, không căn giữa cả trang bằng `max-width` + `margin: auto`.
- Được phép: `max-width: 100%`, điều kiện trong `@media` / `@container`, và phần tử nhỏ (tối đa 400px) như nhãn, ô nhỏ, hình minh họa. Popup dùng `width: min(...)`.
- Kiểm tra: `npm run test` (`tests/unit/full-width.test.ts`) phải qua.
