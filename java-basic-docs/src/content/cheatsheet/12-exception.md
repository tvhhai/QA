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

:::tip Mẹo
- Bắt exception **cụ thể** trước, chung (`Exception`) sau.
- Trong test, kiểm tra lỗi bằng `assertThrows`, không tự `try/catch` rồi `fail()`.
:::

:::danger Dễ sai
- `catch (Exception e) {}` rỗng nuốt mất lỗi, test "xanh" giả.
- Checked exception (`IOException`) phải `catch` hoặc khai báo `throws`; unchecked (`RuntimeException`) thì không bắt buộc.
- `finally` vẫn chạy cả khi có `return` trong `try`.
- `return` trong `finally` làm mất exception đang ném.
:::
