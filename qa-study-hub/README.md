# QA Study Hub – web tài liệu

Web học Java (JDK 21; chương nâng cao giới thiệu tính năng Java 21): 15 chương, đối chiếu JS/TS trong từng phần, trang tham khảo Java 17 vs 21, mỗi chương chia section, có sơ đồ **AntV G6**, bài tập + gợi ý, đánh dấu / ghi chú / tiến độ (lưu trong trình duyệt), tìm kiếm, cheatsheet, dark mode.
Bài tập thật nằm ở `../02-java-basic` — web đọc trực tiếp các file `.java` ở đó (đề, file chạy thử, đáp án). Kết quả nằm ngay sau lệnh in. Với ví dụ chưa ghi đủ kết quả tại chỗ, chạy `02-java-basic/tools/lay-output.ps1` để cập nhật khối kết quả riêng.

## Ôn phỏng vấn trên điện thoại

[Tải PDF Anh–Việt gồm 179 câu và 64 ví dụ](output/pdf/QA-Interview-Mobile.pdf). Trên GitHub, chọn **Download raw file** và lưu vào điện thoại trước khi đi. Mở tệp bằng trình đọc PDF có hỗ trợ liên kết nội bộ.

Trang đầu có 20 câu ôn trong 30 phút. Bắt đầu bằng giới thiệu bản thân, sau đó chọn câu hỏi tiếp theo dựa trên ý vừa nói. Khi chạy `pnpm dev`, mở [Ôn 30 phút](http://localhost:5173/#/phong-van?round=start) và bật **Tự nói** để ẩn đáp án, chỉ giữ câu hỏi và ba từ khóa. Mục lục gồm Bản thân, Test Skills, Jira & Agile, Playwright, Java, Framework và API & SQL. Trên web, mục Life Cycle và Luyện nói dùng chung đánh dấu và lịch ôn với Tra nhanh. Chạm **Câu tiếp** để luyện lần lượt, **Xem ví dụ** để xem code hoặc mẫu ticket và **Khi bí** để xem cách xin nhắc lại câu hỏi. PDF là bản tĩnh, không đồng bộ tiến độ.

## Chạy

Dùng Node.js 24 và pnpm 11.11.0. Nếu lệnh pnpm bị lỗi đường dẫn và máy có Corepack, dùng `corepack pnpm i` và `corepack pnpm dev`. File `pnpm-workspace.yaml` giữ dự án độc lập khi thư mục cha cũng là workspace.

```powershell
cd qa-study-hub
pnpm install
pnpm dev
```

Mở http://localhost:5173. Kiểm tra kiểu: `pnpm typecheck`. Build tĩnh: `pnpm build` (chạy `vue-tsc` trước) rồi `pnpm preview` (mở trực tiếp `dist/index.html` bằng file:// sẽ không chạy vì trình duyệt chặn ES module).

## Công nghệ & lý do chọn

| Việc | Thư viện | Vì sao |
|---|---|---|
| Framework | **Vue 3 + TypeScript** + Vite, Vue Router, Pinia, VueUse, quản lý gói bằng **pnpm** | theo yêu cầu; Pinia + `useStorage` lưu tiến độ vào localStorage |
| UI | **PrimeVue 4.5.5** (+ `@primeuix/themes` Aura, PrimeIcons) | 90+ component (Tabs, Drawer, AutoComplete, ProgressBar…), theme bằng *design token* (`src/theme/colors.css` đổi cả bảng màu chỉ vài dòng), dark mode có sẵn, a11y tốt |
| Biểu đồ | **AntV G6 v5** | theo yêu cầu; sơ đồ khai báo bằng dữ liệu ở `src/lib/diagrams.ts` |
| Markdown | markdown-it + Shiki | chương viết bằng `.md`, code tô màu light/dark |

> **Lưu ý PrimeVue:** `primevue@5` / `@primeuix/themes@3` / `primeicons@8` yêu cầu **PrimeUI license key** (hiện toast "Invalid PrimeUI License"). Dự án ghim bản MIT: `primevue@4.5.5`, `@primeuix/themes@2.0.3`, `primeicons@7.0.0` — đừng nâng lên nếu chưa có key.

## Thêm / sửa nội dung

- Mỗi chương là `src/content/chapters/chNN.md`. Cú pháp mở rộng:
  - `## Tiêu đề {#id-co-dinh}` → một section
  - `:::tip|note|warn|danger|qa Tiêu đề` … `:::` → hộp lưu ý
  - `::diagram <key> | chú thích` → biểu đồ G6 (`<key>` khai báo trong `src/lib/diagrams.ts`)
  - `:::exercise chNN-baiX | Tên | easy|medium|hard` … `---hint---` … `- gợi ý` … `:::` → bài tập
- Thêm chương mới: thêm file `.md` (front matter `id, order, title, icon, summary, time, cls`) + file Java tương ứng trong `02-java-basic`.

## Cấu trúc

```
src/
  types.ts                 kiểu dữ liệu chung (Section, Block, DocPage, CheatItem…)
  theme/                   bảng màu, chế độ sáng/tối, preset PrimeVue và màu sơ đồ
  content/
    review.md              câu ôn nhanh theo chủ đề, mỗi câu có ID ổn định để lưu lịch ôn
    chapters/chNN.md       15 chương Java
    pages/*.md             trang tài liệu (front matter: group = m1 | m2 | m3 | m4 | foundation | ref), thứ tự = tên file
    cheatsheet/*.md        mục cheatsheet (front matter: group = java | xpath | playwright, icon, title)
    nav.ts                 nhóm của sidebar
    index.ts               metadata tạo khi build bởi catalog.ts
    reader.ts              nạp chương hoặc trang theo URL
    search.ts              chỉ mục tìm kiếm khi mở hộp tìm kiếm
    interview.json         câu phỏng vấn song ngữ và link bài học
  features/                dashboard, reader, review, interview, xpath
  lib/markdown.ts          markdown → khối (html, hộp lưu ý, biểu đồ, bài tập)
  layout/                  khung trang, sidebar và drawer trên điện thoại
  views/                   các trang theo route, CSS riêng đặt trong từng view
  components/
    navigation/          chứa HeaderBrand, HeaderSearch, HeaderActions và NavList
      NavList.vue            sidebar: giữ nhóm đang đọc và cho xem trước một nhóm khác, lọc menu, thanh icon khi thu nhỏ
    DocShell.vue           khung đọc: thanh công cụ, mục lục 2 cấp, thanh tiến độ đọc, phím tắt
    SectionBlock.vue       một section: thu gọn, đánh dấu, đã đọc, ghi chú
    BlockList.vue          vẽ danh sách khối (dùng chung chương, trang, cheatsheet)
  stores/progress.ts       tiến độ, đánh dấu, ghi chú
  stores/prefs.ts          tùy chọn đọc: cỡ chữ, bề ngang, mục lục, section thu gọn
```

Nội dung viết bằng markdown (dễ sửa, dễ so sánh khi commit); phần hiển thị và tương tác do component Vue đảm nhận. Cần khối giao diện mới thì thêm một cú pháp `:::ten` trong `lib/markdown.ts` và một nhánh trong `BlockList.vue`.

### Phím tắt

| Phím | Việc |
|---|---|
| `/` hoặc `Ctrl+K` | tìm kiếm |
| `\` | thu nhỏ / mở sidebar |
| `[` `]` | section trước / sau |
| `f` | thu gọn / mở tất cả section |
| `t` | bật / tắt mục lục |

### Hoạt động tương tác trong Markdown

Đặt các khối sau trong một phần có tiêu đề cấp hai. Ví dụ đầy đủ nằm ở `src/content/chapters/ch01.md`.

```md
:::quiz Kiểu nào giữ nguyên mã 00125?
- [ ] `int` | Số nguyên không giữ các số 0 ở đầu khi in theo cách thông thường.
- [x] `String` | Chuỗi giữ nguyên năm ký tự.
:::

::division Ép kiểu trước và sau phép chia khác nhau thế nào?

::duration Từ tổng số giây đến chuỗi hh:mm:ss
```

Mỗi câu hỏi cần ít nhất hai lựa chọn và đúng một dòng có dấu `[x]`. Dùng ` | ` để ngăn cách lựa chọn với lời giải thích. Hai khối thực hành mô phỏng phép tính trong trình duyệt. Thay đổi trong các khối này chỉ tồn tại khi đang xem bài và không cộng vào tiến độ bài tập Java.

## Tự động đồng bộ qua GitHub

Dành cho một người dùng nhiều máy. Khi chạy **pnpm dev**, web tự gộp tiến độ với nhánh **study-progress** của **tvhhai/QA** qua Git trên máy. Hai máy có thể bật vào các thời điểm khác nhau. Không cần tạo .env.local hay chạy dịch vụ SQLite. Bản cập nhật mã nguồn vẫn cần git pull.

Từ thư mục gốc repo, dùng Node.js 24, pnpm 11 và Git có sẵn quyền đọc và ghi qua origin. Web dùng cùng SSH hoặc HTTPS như Git trên máy, kể cả địa chỉ push riêng.

```powershell
git switch master
git pull --ff-only origin master
cd qa-study-hub
pnpm install --frozen-lockfile
pnpm dev
```

- Mở http://localhost:5173 trên đúng hồ sơ trình duyệt đã học. Nếu trước đây dùng http://127.0.0.1:5173 hãy tiếp tục dùng địa chỉ đó. Mở **Đánh dấu và ghi chú → Sao lưu và đồng bộ** để kiểm tra. Tải bản JSON trước khi chuyển máy nếu muốn có thêm một bản độc lập.
- Dữ liệu nằm trong [progress.json](https://github.com/tvhhai/QA/blob/study-progress/progress.json) trên nhánh riêng study-progress. Không checkout hoặc merge nhánh này vào master. Người có quyền đọc repo xem được cả ghi chú và các phiên bản cũ. Không lưu mật khẩu, token hoặc dữ liệu công ty vào ghi chú.
- Khi mở web, chuyển tab, có mạng trở lại hoặc sau 5 giây ngừng sửa, web gộp bản đã lưu với tiến độ hiện tại. Khi tab hiển thị, web kiểm tra lại sau mỗi 60 giây. Chỉ tạo commit khi thay đổi. Di chuột lên đám mây để xem trạng thái và lần thành công gần nhất. Bấm vào đó để mở bảng đồng bộ. Trước khi tắt máy hãy đợi thông báo **Đã đồng bộ GitHub** hoặc bấm **Đồng bộ GitHub**. Đóng trình duyệt quá sớm sẽ giữ thay đổi tại máy đến lần mở sau.
- Mất mạng hoặc lỗi Git sẽ tự thử lại sau một phút. Khi push lỗi, tiến độ mới vẫn ở trình duyệt. Giữ nguyên dữ liệu trình duyệt, tải bản sao JSON và kiểm tra theo hướng dẫn bên dưới. Giới hạn mỗi bản JSON là 2 MB.
- Bản đầu gộp dữ liệu trên hai máy. Lần sau đối chiếu với bản chung gần nhất, hỗ trợ bỏ đánh dấu, giữ hai bản ghi chú khi xung đột, ưu tiên lịch ôn sớm hơn và mức kỹ năng cao hơn. Có cả vị trí đọc gần nhất. Tùy chọn giao diện lưu riêng từng máy.
- Tạm dừng trong ứng dụng hoặc đặt QA_GIT_SYNC=0 rồi khởi động lại pnpm dev. Chức năng này chỉ chạy ở dev server cục bộ cổng 5173. Bản build tĩnh và preview vẫn dùng được JSON. Đặt lại dữ liệu trên máy sẽ tạm dừng đồng bộ, bản GitHub vẫn còn. Tiếp tục đồng bộ để lấy lại.
- Khôi phục phiên bản cũ bằng cách tải progress.json trong lịch sử nhánh rồi dùng **Nhập bản sao** để gộp. Không chạy song song SQLite và GitHub nếu chỉ cần một nguồn lưu.

### Khi Git báo lỗi

Chạy trong terminal dùng để mở pnpm dev. Các lệnh dưới đây không thay đổi dữ liệu trên GitHub.

```powershell
git remote get-url origin
git remote get-url --push origin
git ls-remote origin refs/heads/study-progress
git config user.name
git config user.email
```

Cả hai địa chỉ phải trỏ đến tvhhai/QA. Với SSH, kiểm tra khóa đã nạp bằng ssh-add -l và tài khoản GitHub bằng ssh -T git@github.com (thay github.com bằng bí danh Host nếu có). Khởi động lại pnpm dev từ terminal đã có quyền dùng khóa. Với HTTPS, kiểm tra tài khoản trong Git Credential Manager. Đọc thành công vẫn có thể thiếu quyền ghi nhánh study-progress. Khi đã xử lý lỗi, bấm **Đồng bộ GitHub** và đợi dấu kiểm. Không gửi token, khóa riêng hoặc URL chứa mật khẩu khi chia sẻ log.

## Sao lưu JSON và SQLite tùy chọn

Bản web dùng được khi không chạy dịch vụ đồng bộ. Dữ liệu cũ nằm trong trình duyệt, theo đúng địa chỉ, cổng và hồ sơ đã học. Mở Đánh dấu và ghi chú, tải JSON trước khi đổi máy, địa chỉ hay trình duyệt. Tệp chứa ghi chú cá nhân, giữ riêng. Có thể nhập tệp ở máy mới để gộp. Bản trước lần gộp gần nhất ở localStorage với khóa qa-before-merge.

Đồng bộ thủ công cho một người trên hai máy cần Node 24 và kết nối SSH đã thiết lập.

1. Trên máy A chạy `pnpm sync:serve` trong qa-study-hub. SQLite lưu lịch sử ở ~/.qa-study-hub/progress.sqlite ngoài thư mục web. Giữ terminal mở. Mỗi lần khởi động có khóa mới, hoặc đặt QA_SYNC_TOKEN riêng dài ít nhất 24 ký tự. Không đưa khóa vào Git.
2. Trên máy B chạy `ssh -N -L 8787:127.0.0.1:8787 user@may-A` với tài khoản và địa chỉ của A. Chỉ mở dịch vụ ở loopback. Không đặt file SQLite đang chạy vào thư mục đồng bộ đám mây.
3. Mỗi máy chạy web qua localhost hoặc 127.0.0.1 cổng 5173 hoặc 4173. Vào Đánh dấu và ghi chú, nhập khóa, bấm Đồng bộ ngay trên A rồi B. Để nhận dữ liệu B về A, bấm lại trên A. Đồng bộ trước và sau khi học. Chưa có SSH thì dùng JSON.
4. Lần đầu sẽ gộp hai bản. Các lần sau, thay đổi một phía kể cả bỏ đánh dấu được áp dụng sang phía kia. Khi cả hai cùng sửa, giữ cả hai đoạn ghi chú khác nhau, ưu tiên lịch ôn sớm hơn và mức kỹ năng cao hơn. Thao tác đặt lại chỉ xóa trạng thái học hiện tại trên máy này. Lịch sử SQLite, tệp tải xuống và bản sao trước gộp vẫn còn. Thiết lập giao diện là riêng từng máy.

## Thêm mục mới

Trong chapters và pages, dùng tiêu đề dạng `## Tiêu đề {#id-co-dinh}`. Giữ nguyên ID khi di chuyển hoặc đổi tên mục. Không tái sử dụng ID cũ.

## Kiểm tra trước khi push

Chạy pnpm lint, pnpm test, pnpm build rồi pnpm e2e. E2E dùng bản dist, mở preview ở cổng 4173. Cài trình duyệt bằng pnpm exec playwright install chromium hoặc đặt QA_BROWSER_CHANNEL=chrome nếu đã có Chrome. Test SQLite dùng thư mục tạm và cổng riêng. Không chạy trên hồ sơ học thật.
