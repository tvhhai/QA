---
group: java
icon: pi-verified
title: JUnit 5, Maven, đa luồng
---
```java
@Test void tenTest() { ... }
@BeforeEach void setUp() { ... }
assertEquals(expected, actual);          // thứ tự: (mong đợi, thực tế)
assertEquals(2.5, actual, 0.0001);       // số thực: thêm sai số
assertTrue(cond);   assertFalse(cond);   assertNull(x);
assertThrows(IllegalArgumentException.class, () -> f(-1));
assertAll(() -> ..., () -> ...);         // chạy hết, báo tất cả lỗi

ThreadLocal<Page> PAGE = new ThreadLocal<>();   PAGE.set(p);  PAGE.get();  PAGE.remove();   // mỗi luồng một bản riêng
ExecutorService ex = Executors.newFixedThreadPool(4);   Future<Integer> f = ex.submit(() -> 1);   ex.shutdown();
CompletableFuture.supplyAsync(() -> 1).thenApply(x -> x + 1).join();
Thread.ofVirtual().start(() -> { ... });        // virtual thread (Java 21)
```
> Chạy: `mvn test` · một class: `mvn test -Dtest=TenLopTest` · chỉ biên dịch: `mvn -q test-compile`
