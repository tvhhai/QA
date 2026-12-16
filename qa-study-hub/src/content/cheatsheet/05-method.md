---
group: java
icon: pi-code
title: Method
---
```java
static int cong(int a, int b) { return a + b; }
static double cong(double a, double b) { return a + b; }     // overloading: cùng tên, khác tham số
static int tong(int... so) { int s = 0; for (int x : so) s += x; return s; }   // varargs
tong(1, 2, 3);
// Java truyền THAM TRỊ: đổi biến int trong method không đổi biến bên ngoài;
// với object/mảng thì truyền bản sao của THAM CHIẾU, sửa nội dung bên trong thì bên ngoài thấy.
static int giaiThua(int n) { return n <= 1 ? 1 : n * giaiThua(n - 1); }   // đệ quy cần điều kiện dừng
```

:::tip Mẹo
- Method nên làm **một việc** và đặt tên bằng động từ: `calculateTotal`, `isValid`.
- `static` method gọi qua tên class, không cần tạo object: `MathUtil.cong(1, 2)`.
:::

:::danger Dễ sai
- Overloading chỉ khác **kiểu trả về** thì không hợp lệ; phải khác danh sách tham số.
- Gán lại tham số object (`p = new P()`) trong method không đổi biến bên ngoài; chỉ sửa **nội dung** (`p.setName(...)`) mới thấy.
- Đệ quy thiếu điều kiện dừng → `StackOverflowError`.
- Method không `void` mà có nhánh không `return` → lỗi biên dịch.
:::
