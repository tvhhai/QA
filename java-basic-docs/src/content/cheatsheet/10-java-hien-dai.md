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
