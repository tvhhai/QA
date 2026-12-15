---
group: xpath
icon: pi-calculator
title: XPath: hàm và toán tử
---
| Nhóm | Dùng |
|---|---|
| Logic | `and`, `or`, `not(...)` |
| So sánh | `=`, `!=`, `<`, `<=`, `>`, `>=` |
| Số học | `+`, `-` (cần khoảng trắng hai bên), `*`, `div`, `mod` |
| Gộp tập | `\|` |
| Chuỗi | `normalize-space()`, `contains(a, b)`, `starts-with(a, b)`, `concat(a, b)`, `substring-before/after`, `translate`, `string-length` |
| Số, vị trí | `count(tập)`, `position()`, `last()` |
| Tên thẻ | `name()`, `local-name()` (cho SVG có namespace) |
| Nút | `text()`, `node()` |

Ưu tiên từ cao xuống: `* div mod`, `+ -`, `< <= > >=`, `= !=`, `and`, `or` (nên đặt ngoặc khi trộn `and` với `or`).
**Không có trong XPath 1.0:** `==`, `&&`, `||`, `!`, `%`, nối chuỗi bằng `+`, `ends-with`, `lower-case`, `matches`.
`!=` với tập phần tử nghĩa là "có ít nhất một khác"; muốn "không có cái nào bằng" dùng `not(@a = "x")`.
