---
group: java
icon: pi-star
title: Java hiện đại (enum, record, sealed)
---
```java
enum Level { LOW, HIGH }       Level.valueOf("LOW");   Level.values();
record Point(int x, int y) {}  new Point(1, 2).x();    // tự có constructor, getter x(), equals, toString

sealed interface Shape permits Circle, Square {}       // danh sách con đóng kín
record Circle(double r) implements Shape {}
record Square(double a) implements Shape {}
String d = switch (shape) {                            // Java 21: switch theo kiểu, không cần default nếu đủ con
    case Circle c -> "tròn " + c.r();
    case Square q -> "vuông " + q.a();
};
if (o instanceof Point(int x, int y)) { ... }          // record pattern (Java 21)
```

:::tip Mẹo
- `record` hợp cho dữ liệu test (DTO, test data): tự có `equals`, `hashCode`, `toString`.
- `switch` trên `sealed` không cần `default`: thêm lớp con mới thì trình biên dịch nhắc chỗ chưa xử lý.
:::

:::danger Dễ sai
- Field của `record` là `final`, không có setter; "sửa" là tạo record mới.
- Getter của record là `x()`, không phải `getX()`.
- `Level.valueOf("low")` lỗi vì phân biệt hoa thường → `IllegalArgumentException`.
:::
