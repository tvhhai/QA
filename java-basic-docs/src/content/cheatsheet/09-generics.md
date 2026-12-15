---
group: java
icon: pi-sort-alt
title: Generics, Comparable, Comparator
---
```java
class Box<T> { private T v; Box(T v) { this.v = v; } T get() { return v; } }
static <T extends Comparable<T>> T max(T a, T b) { return a.compareTo(b) >= 0 ? a : b; }
List<? extends Number> docThoi;        // wildcard: chỉ đọc

class P implements Comparable<P> {     // thứ tự tự nhiên
    public int compareTo(P o) { return Integer.compare(age, o.age); }
}
list.sort(Comparator.comparing(P::name).thenComparingInt(P::age).reversed());   // thứ tự tùy chọn
```
