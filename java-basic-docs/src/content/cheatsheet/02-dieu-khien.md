---
group: java
icon: pi-sitemap
title: Rẽ nhánh & vòng lặp
---
```java
if (x > 0 && y > 0) { ... } else if (x == 0 || y == 0) { ... } else { ... }
String r = x > 0 ? "dương" : "không dương";          // ternary
// && và || ngắt sớm: vế trái đã đủ kết luận thì vế phải KHÔNG chạy

switch (day) { case 1: ... break; default: ... }       // kiểu cũ, nhớ break
String t = switch (n) { case 1, 2 -> "thấp"; case 3 -> "vừa"; default -> "cao"; };  // Java 14+

for (int i = 0; i < n; i++) { ... }
for (String s : list) { ... }                          // for-each
while (cond) { ... }          do { ... } while (cond);  // do-while chạy ít nhất 1 lần
break;     // thoát vòng lặp          continue;  // sang lượt kế
```

:::tip Mẹo
- Điều kiện có thể `null` thì đặt kiểm tra `null` ở **vế trái** của `&&`: `s != null && s.isEmpty()`.
- Switch kiểu mũi tên `->` không cần `break` và trả được giá trị.
:::

:::danger Dễ sai
- Quên `break` trong switch kiểu cũ thì chạy tràn sang `case` dưới.
- `if (x = 5)` là gán, không phải so sánh (Java báo lỗi với `int`, nhưng với `boolean` thì vẫn chạy).
- Vòng `for (int i = 0; i <= n; i++)` chạy `n + 1` lần; duyệt mảng phải `i < a.length`.
- Sửa list trong khi `for-each` trên chính nó → `ConcurrentModificationException`.
:::
