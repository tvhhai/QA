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
