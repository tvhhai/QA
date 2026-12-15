---
group: java
icon: pi-user
title: OOP: class, đóng gói, static
---
```java
public class Account {
    private double balance;                       // private + getter/setter = đóng gói
    private static int count;                     // static: thuộc về class, dùng chung
    public static final double RATE = 0.05;       // hằng số

    public Account(double balance) { this.balance = balance; count++; }   // constructor
    public double getBalance() { return balance; }
    public void deposit(double x) {
        if (x <= 0) throw new IllegalArgumentException("x phải > 0");
        this.balance += x;                        // this: object hiện tại
    }
    @Override public String toString() { return "Account[" + balance + "]"; }
}
Account a = new Account(100);     Account b = null;     // gọi method trên null -> NullPointerException
```

:::tip Mẹo
- Field để `private`, mở ra bằng getter/setter; kiểm tra dữ liệu trong setter hoặc constructor.
- Hằng số: `public static final`, tên viết HOA_GẠCH_DƯỚI.
:::

:::danger Dễ sai
- Tự viết constructor có tham số thì Java **không còn** constructor rỗng mặc định.
- Tham số trùng tên field mà quên `this.` → gán field cho chính nó, field vẫn rỗng.
- `static` field dùng chung cho mọi object: đếm số object thì đúng, lưu dữ liệu riêng thì sai.
- Gọi method trên biến chưa khởi tạo (`null`) → `NullPointerException`.
:::
