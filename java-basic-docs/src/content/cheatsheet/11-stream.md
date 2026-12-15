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
