---
group: m4
id: m4-tong-quan
title: M4 · Tổng quan API Testing và cần chuẩn bị gì
icon: pi pi-map
summary: M4 là gì, khác M3 chỗ nào, 5 bài học, công cụ cần có, sandbox thực hành, thể lệ thi, và tiến độ.
---

## M4 là gì? {#m4-tong-quan-s1}

M3 bạn điều khiển **trình duyệt** (bấm nút, gõ chữ). M4 **bỏ trình duyệt**, gửi thẳng yêu cầu tới **API** (cửa phía sau của ứng dụng) rồi kiểm tra kết quả. Nhanh hơn UI nhiều lần, ổn định hơn, và là kỹ năng nhà tuyển dụng hay hỏi.

```
UI test (M3):  bấm "Add pet" trên web   -> web gọi API -> kiểm tra chữ hiện ra
API test (M4): POST /pets {"name":"Nemo"} -> kiểm tra luôn: status 201, body có id
```

Một request gồm: **method** (GET/POST/PUT/PATCH/DELETE), **URL** (có path và query), **header** (Authorization, Content-Type), **body** (JSON). Response gồm: **status code**, header, body. Test API chủ yếu là assert 3 thứ này.

## 5 bài học {#m4-tong-quan-s2}

| Bài | Nội dung | Công cụ |
|---|---|---|
| L1 | HTTP, REST/SOAP/GraphQL, safe và idempotent, PUT vs PATCH, các mã 400/401/403/404/409/415/422 | cURL, DevTools |
| L2 | Đọc OpenAPI, Postman (biến, `pm.test`), Newman, thiết kế test case | Postman, cURL |
| L3 | **Playwright Java** `APIRequestContext` (nhánh chính), Jackson, `dispose()` | Playwright |
| L4 | **REST Assured** `given/when/then`, JSON Schema, chọn công cụ nào | REST Assured |
| L5 | Chuỗi POST, GET, PUT, DELETE, GET(404) có dọn dẹp, lớp `PetApiClient`, bảng test lỗi | Tất cả |

Mỗi bài: 3 Q&A, 3 Live Coding, 2 Checkpoint; thêm 6 Hands-On Lab. Làm hết 15 Q&A + 15 Live Coding thì mở bài thi M4 (15 câu, 45 phút, đạt 80%). Đậu thì mở M5.

## Cần chuẩn bị gì {#m4-tong-quan-s3}

| Thứ | Trạng thái | Việc cần làm |
|---|---|---|
| JDK 21, Maven | đã có | không |
| Playwright Java | đã có | không (L3 dùng sẵn) |
| **Jackson** (đọc JSON) | **đã thêm vào pom** | không, chỉ cần chạy lại Maven |
| **REST Assured** + json-schema-validator (L4) | **đã thêm vào pom** (5.5.7) | không, Maven đã tải sẵn |
| TestNG (Coach dùng ở L4, L5) | không thêm | local dùng JUnit; chỉ khác chút cú pháp (xem trang L5) |
| **Postman** (L2) | chưa thấy trên máy | cài Postman Desktop, hoặc làm L2 bằng cURL; Lab Postman cần Postman + Newman (`npm i -g newman`) |
| cURL | đã có | dùng được ngay |
| Sandbox API | chạy sẵn | xem bên dưới |

## Sandbox thực hành {#m4-tong-quan-s4}

- Base URL: `http://11.11.7.37:3000/api/sandbox/api-lab`
- Mọi request kèm header `X-Lab-Session: tvhhai` (dữ liệu riêng của bạn, nút "Reset My Sandbox Data" trên Coach để làm lại từ đầu).
- Lấy token: `POST /auth/token` với `learner / lab-password` (GET, POST, PUT, PATCH; **DELETE ra 403**) hoặc `admin / admin-password` (đủ quyền, gồm DELETE).
- Token có dạng `sandbox-learner-tvhhai`, gửi qua header `Authorization: Bearer <token>`.

```powershell
curl -i "http://11.11.7.37:3000/api/sandbox/api-lab/pets?status=available" -H "X-Lab-Session: tvhhai"
```

## Tiến độ {#m4-tong-quan-s5}

| Bài | Trạng thái |
|---|---|
| L1 | Q&A 3/3, Checkpoint 2/2; Code 3/3 (Coach đã Passed, có đáp án trên web) |
| L2 | Q&A 3/3, Checkpoint 2/2; Code 3/3 (Coach đã Passed) |
| L3 | Q&A 3/3, Checkpoint 2/2; Code 3/3 (Coach đạt 100%, file `Lesson3PlaywrightApi`) |
| L4 | Q&A 3/3, Checkpoint 2/2; Code 3/3 (Coach đạt 100%, có đáp án trên web) |
| L5 | Q&A 3/3, Checkpoint 2/2; Code 3/3 (Coach đạt 100%, có đáp án và bài luyện cú pháp có `main`) |

Đề thi tổng kết (11 câu đã gặp): xem trang **M4 · Đề thi tổng kết**.

Code khung ở `playwright-java-starter/src/test/java/qa/starter/coach/m4/lessonN/`, test mẫu ở `src/test/java/qa/starter/tests/coach/m4/lessonN/`.
