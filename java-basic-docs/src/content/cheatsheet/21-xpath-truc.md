---
group: xpath
icon: pi-directions
title: XPath: các trục (axes)
---
Cú pháp `trục::thẻ[điều kiện]`. `/` chỉ là dấu ngăn bước, **hướng do trục quyết định**.

| Trục | Nghĩa | Hướng |
|---|---|---|
| `child::` (mặc định, `/`) | con trực tiếp | xuống 1 cấp |
| `descendant::` (`//`) | con cháu mọi cấp | xuống nhiều cấp |
| `parent::` (`..`) | cha trực tiếp | lên 1 cấp |
| `ancestor::` | tổ tiên (cha, ông, cụ) | lên nhiều cấp |
| `following-sibling::` | anh em đứng **sau**, cùng cha | ngang |
| `preceding-sibling::` | anh em đứng **trước**, cùng cha | ngang |
| `self::` (`.`) | chính nó; `.//*` = mọi con cháu bên trong nó | |

- Sau `trục::` chỉ viết tên thẻ (hoặc `*`) và `[điều kiện]`. Không viết `/[` hay `//[`.
- Trục đã trỏ đúng đích thì **dừng**, đừng thêm `//input`.
- `[...]` chỉ **lọc**, không đổi phần tử được chọn; bước cuối mới là kết quả.
- `//button[1]` là nút đầu của **mỗi cha**; `(//button)[1]` mới là nút đầu của cả trang.
