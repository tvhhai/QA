---
group: java
icon: pi-exclamation-triangle
title: Exception thường gặp
---
| Exception | Khi nào |
|---|---|
| `NullPointerException` | gọi method trên `null` |
| `ArrayIndexOutOfBoundsException` | truy cập `a[i]` ngoài phạm vi |
| `NumberFormatException` | `Integer.parseInt("abc")` |
| `ArithmeticException` | chia số nguyên cho 0 |
| `IllegalArgumentException` | tham số sai (do bạn ném) |
| `ClassCastException` | ép kiểu object sai |

```java
try { ... } catch (NumberFormatException e) { ... } finally { ... }
throw new IllegalArgumentException("Thông báo");
try (BufferedReader r = Files.newBufferedReader(p)) { ... }   // tự đóng tài nguyên
```
