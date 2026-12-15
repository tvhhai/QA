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
