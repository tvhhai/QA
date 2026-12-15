---
group: xpath
icon: pi-shield
title: XPath: luật Coach và lỗi hay gặp
---
| Mã | Nghĩa ngắn | Cách tránh |
|---|---|---|
| XP002 | số thứ tự trần `[N]` | dùng thuộc tính, vai trò, hoặc chỉ số tính ra bằng `count()` |
| XP004 | id động (`oxd-input-695`) | bỏ id động, chọn `name`, `role`, class chức năng |
| XP007 | thiếu `normalize-space` khi so chữ | `normalize-space() = "..."` |
| XP008 | khóa vào thẻ trình bày (`span`, `div`, `p`) | dùng `*` khi đã có neo; giữ tên thẻ cho `button`, `a`, `input`, `table`, `header`... |
| XP009 | `//` toàn trang khi đề nói "trong khung" | khoanh khung trước (`table`, `form`, `@role`, `#id`) |
| XP010 | thiếu trục khi đề yêu cầu trục | neo chữ rồi đi bằng `ancestor::`, `following-sibling::`... |
| XP011 | thừa bước | chọn thẳng đích, đừng `parent::*` rồi lại đi xuống |
| XP012 | thiếu khoảng trắng quanh `=` và sau `,` | `@role = 'option'`, `contains(a, b)` |
| XP015 | không khớp đúng số phần tử đề muốn | kiểm tra bước cuối có phải phần tử đích không |

Lỗi cú pháp hay gặp: `/[`, `//[` (thiếu thẻ), `parrent..`, `axis::*//input` khi trục đã trỏ đúng đích, `| [..]` (vế `|` phải đầy đủ), `td[3]` gõ cứng.
Chi tiết: trang **M2 · Lỗi hay gặp và bài dài**.

:::tip Mẹo
- Trước khi nộp: Check ra đúng số phần tử, **Exact target match**, không còn cảnh báo `XPnnn`.
- Bấm **New Variant** để thử XPath trên giao diện đã đổi.
:::

:::danger Dễ sai
- Thấy 1/1 là nộp ngay: nhiều bài khớp 1 nhưng **sai node** (lấy khung thay vì phần tử đích).
- Dùng `span` làm neo bị XP008; đã có neo chữ thì dùng `*`.
- Đề nói "trong khung" mà viết `//` toàn trang → XP009.
:::
