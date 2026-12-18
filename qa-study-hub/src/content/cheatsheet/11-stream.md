---
group: java
icon: pi-filter
title: Stream, lambda, Optional
---
```java
list.stream().filter(x -> x > 0).map(x -> x * 2).toList();
list.stream().mapToInt(Integer::intValue).sum();
list.stream().anyMatch(x -> x > 5);
list.stream().collect(Collectors.groupingBy(String::length));
list.stream().max(Comparator.comparingInt(String::length)); // Optional
opt.orElse("mặc định");   opt.isPresent();   opt.orElseThrow();
list.forEach(System.out::println);
```

:::tip Mẹo
- Cần đầy đủ hàm, Collectors, `groupingBy` giữ thứ tự, stream trên `String`/`int[]`: xem trang **Stream API: toàn bộ cú pháp cần nhớ** (nhóm Tham khảo).
- Stream không sửa list gốc; kết quả nằm ở giá trị trả về.
- `toList()` (Java 16+) trả list bất biến; cần sửa tiếp thì dùng `collect(Collectors.toList())`.
:::

:::danger Dễ sai
- Stream chỉ dùng **một lần**; dùng lại → `IllegalStateException`.
- Không có thao tác cuối (`toList`, `count`, `forEach`...) thì stream **không chạy**.
- `Optional.get()` khi rỗng → `NoSuchElementException`; dùng `orElse` hoặc `orElseThrow`.
- `max`/`min`/`findFirst` trả `Optional`, không trả thẳng giá trị.
:::
