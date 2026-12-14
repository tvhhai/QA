# Java Basic cho QA – web tài liệu

Web học Java (JDK 25; chương nâng cao giới thiệu tính năng Java 21): 15 chương, 2 trang tham khảo (Java ↔ JS/TS, Java 17 vs 21), mỗi chương chia section, có sơ đồ **AntV G6**, bài tập + gợi ý, đánh dấu / ghi chú / tiến độ (lưu trong trình duyệt), tìm kiếm, cheatsheet, dark mode.
Bài tập thật nằm ở `../02-java-basic` — web đọc trực tiếp các file `.java` ở đó (đề, file chạy thử, đáp án) và có sẵn output thật của từng ví dụ (chạy `02-java-basic/tools/lay-output.ps1` để cập nhật).

## Chạy

```powershell
cd java-basic-docs
npm install
npm run dev
```

Mở http://localhost:5173. Build tĩnh: `npm run build` rồi `npm run preview` (mở trực tiếp `dist/index.html` bằng file:// sẽ không chạy vì trình duyệt chặn ES module).

## Công nghệ & lý do chọn

| Việc | Thư viện | Vì sao |
|---|---|---|
| Framework | **Vue 3** + Vite, Vue Router, Pinia, VueUse | theo yêu cầu; Pinia + `useStorage` lưu tiến độ vào localStorage |
| UI | **PrimeVue 4.5.5** (+ `@primeuix/themes` Aura, PrimeIcons) | 90+ component (Tabs, Drawer, AutoComplete, ProgressBar…), theme bằng *design token* (`src/theme.js` đổi cả bảng màu chỉ vài dòng), dark mode có sẵn, a11y tốt |
| Biểu đồ | **AntV G6 v5** | theo yêu cầu; sơ đồ khai báo bằng dữ liệu ở `src/lib/diagrams.js` |
| Markdown | markdown-it + Shiki | chương viết bằng `.md`, code tô màu light/dark |

> **Lưu ý PrimeVue:** `primevue@5` / `@primeuix/themes@3` / `primeicons@8` yêu cầu **PrimeUI license key** (hiện toast "Invalid PrimeUI License"). Dự án ghim bản MIT: `primevue@4.5.5`, `@primeuix/themes@2.0.3`, `primeicons@7.0.0` — đừng nâng lên nếu chưa có key.

## Thêm / sửa nội dung

- Mỗi chương là `src/content/chapters/chNN.md`. Cú pháp mở rộng:
  - `## Tiêu đề` → một section
  - `:::tip|note|warn|danger|qa Tiêu đề` … `:::` → hộp lưu ý
  - `::diagram <key> | chú thích` → biểu đồ G6 (`<key>` khai báo trong `src/lib/diagrams.js`)
  - `:::exercise chNN-baiX | Tên | easy|medium|hard` … `---hint---` … `- gợi ý` … `:::` → bài tập
- Thêm chương mới: thêm file `.md` (front matter `id, order, title, icon, summary, time, cls`) + file Java tương ứng trong `02-java-basic` (nếu cần, thêm vị trí vào `POS` ở `src/views/HomeView.vue` cho lộ trình).
