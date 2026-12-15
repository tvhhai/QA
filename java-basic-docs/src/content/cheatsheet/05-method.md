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
