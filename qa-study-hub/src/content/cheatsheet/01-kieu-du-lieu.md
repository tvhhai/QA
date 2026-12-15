---
group: java
icon: pi-box
title: Kiểu dữ liệu & ép kiểu
---
| Kiểu | Ví dụ | Ghi chú |
|---|---|---|
| `int` | `42` | số nguyên 32 bit (~±2,1 tỉ) |
| `long` | `42L` | số nguyên 64 bit |
| `double` | `3.14` | số thực (mặc định) |
| `boolean` | `true` | chỉ true / false |
| `char` | `'A'` | 1 ký tự, nháy ĐƠN |
| `String` | `"Admin"` | chuỗi, nháy KÉP, là object |

```java
int a = 7, b = 2;
a / b;          // 3   (chia số nguyên)
a / (double) b; // 3.5
a % b;          // 1   (chia lấy dư)
(int) 3.9;      // 3   (cắt bỏ phần thập phân)
var list = new ArrayList<String>();   // var: tự suy ra kiểu (Java 10+)
final int MAX = 10;                   // không gán lại được
Integer.parseInt("12");  String.valueOf(12);  Double.parseDouble("1.5");
```

:::tip Mẹo
- Số có dấu chấm mặc định là `double`; muốn `float` phải ghi `3.14f`.
- Gặp số lớn (ID, timestamp mili giây) thì dùng `long`, nhớ hậu tố `L`.
:::

:::danger Dễ sai
- `7 / 2` ra `3`, không phải `3.5`: hai số nguyên chia nhau thì bỏ phần lẻ. Ép một vế sang `double` trước khi chia.
- `int` tràn số không báo lỗi: `Integer.MAX_VALUE + 1` thành số âm.
- `char` dùng nháy đơn `'A'`, `String` dùng nháy kép `"A"`; viết `'AB'` là lỗi biên dịch.
- `0.1 + 0.2 == 0.3` là `false`; tiền thì dùng `BigDecimal`.
:::
