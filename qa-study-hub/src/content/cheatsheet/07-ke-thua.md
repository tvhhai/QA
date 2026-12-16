---
group: java
icon: pi-share-alt
title: Kế thừa, interface, đa hình
---
```java
abstract class Shape { abstract double area(); }
class Circle extends Shape {
    private final double r;
    Circle(double r) { super(); this.r = r; }
    @Override double area() { return Math.PI * r * r; }
}
interface Printable { void print(); default void hello() { System.out.println("hi"); } } // hi khi gọi hello()
class Doc implements Printable { public void print() { ... } }

Shape s = new Circle(2);                      // đa hình: biến kiểu cha, object kiểu con
if (s instanceof Circle c) { c.area(); }      // pattern matching, hết ép kiểu thủ công

// equals và hashCode phải đi cùng nhau
@Override public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof P p)) return false;
    return id == p.id && Objects.equals(name, p.name);
}
@Override public int hashCode() { return Objects.hash(id, name); }
```

:::tip Mẹo
- Luôn ghi `@Override`: viết sai tên hoặc tham số thì trình biên dịch báo ngay.
- Dùng interface khi chỉ cần "biết làm gì"; dùng abstract class khi cần chia sẻ code chung.
:::

:::danger Dễ sai
- Java chỉ `extends` **một** class, nhưng `implements` nhiều interface.
- `super(...)` phải là **dòng đầu tiên** của constructor lớp con.
- Biến kiểu cha chỉ gọi được method khai báo ở cha, dù object thật là lớp con.
- Override `equals` mà quên `hashCode` → `HashSet`/`HashMap` hoạt động sai.
:::
