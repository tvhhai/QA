---
group: ref
id: java-stream
title: Stream API: toàn bộ cú pháp cần nhớ
icon: pi pi-filter
summary: Cách đọc một chuỗi stream, bảng hàm theo nhóm, Collectors (groupingBy, toMap, joining...), stream trên String và int[], bài Bai1Java viết bằng vòng lặp và bằng stream, lỗi hay gặp.
---

Trang này là bản đầy đủ của thẻ "Stream, lambda, Optional" trong Cheat sheet. Mọi đoạn code dưới đây đã được chạy thử bằng JDK 21, kết quả ghi sau dấu `//` là kết quả thật.

Dữ liệu dùng chung cho các ví dụ:
```java
List<Integer> codes = List.of(200, 201, 404, 500, 404);   // status code của 5 request
```

## Một chuỗi stream gồm 3 phần {#javastream-s1}

```java
codes.stream()                    // 1. NGUỒN: lấy dữ liệu ra
     .filter(c -> c >= 400)       // 2. BƯỚC TRUNG GIAN: lọc, đổi, sắp xếp (có thể nhiều bước)
     .toList();                   // 3. BƯỚC KẾT THÚC: lấy kết quả ra
// [404, 500, 404]
```

Cách đọc từng bước với dữ liệu `[200, 201, 404, 500, 404]`:

| Bước | Code | Dữ liệu sau bước này |
|---|---|---|
| Nguồn | `codes.stream()` | 200, 201, 404, 500, 404 |
| Trung gian | `filter(c -> c >= 400)` | 404, 500, 404 (200 và 201 bị loại) |
| Kết thúc | `toList()` | gói thành `List` `[404, 500, 404]` |

:::tip 3 quy tắc để không rối
- Stream **không sửa** list gốc. `codes` vẫn là 5 phần tử sau khi chạy.
- Bước trung gian chỉ **ghi lại việc cần làm**. Phải có bước kết thúc thì mới chạy thật.
- Bước kết thúc quyết định kiểu trả về: `List`, `Map`, số, `boolean`, `Optional`...
:::

## Bảng hàm theo nhóm {#javastream-s2}

### Tạo stream (nguồn)
| Từ | Cách viết | Kiểu stream |
|---|---|---|
| `List` / `Set` | `list.stream()` | `Stream<T>` |
| Mảng đối tượng | `Arrays.stream(arr)` hoặc `Stream.of(a, b, c)` | `Stream<T>` |
| Mảng `int[]` | `Arrays.stream(nums)` | `IntStream` |
| Chuỗi `String` | `s.chars()` | `IntStream` (mỗi phần tử là mã ký tự) |
| Dãy số | `IntStream.range(0, 3)` (0,1,2) / `rangeClosed(1, 5)` (1..5) | `IntStream` |
| `Map` | `map.entrySet().stream()` | `Stream<Map.Entry<K,V>>` |
| Vô hạn | `Stream.iterate(1, x -> x * 2).limit(5)` | `[1, 2, 4, 8, 16]` |

### Bước trung gian (trả về stream, nối tiếp được)
| Hàm | Việc làm | Ví dụ trên `codes` | Kết quả |
|---|---|---|---|
| `filter(điều kiện)` | giữ phần tử thoả | `filter(c -> c >= 400)` | `[404, 500, 404]` |
| `map(hàm)` | đổi từng phần tử | `map(c -> c / 100 + "xx")` | `[2xx, 2xx, 4xx, 5xx, 4xx]` |
| `distinct()` | bỏ trùng, giữ thứ tự | `distinct()` | `[200, 201, 404, 500]` |
| `sorted()` | sắp tăng dần | `sorted()` | `[200, 201, 404, 404, 500]` |
| `sorted(Comparator)` | sắp theo luật | `sorted(Comparator.reverseOrder()).limit(2)` | `[500, 404]` |
| `limit(n)` | lấy n phần tử đầu | `limit(2)` | `[200, 201]` |
| `skip(n)` | bỏ n phần tử đầu | `skip(3)` | `[500, 404]` |
| `flatMap(hàm)` | trải nhiều list thành một | `Stream.of(List.of(1, 2), List.of(3)).flatMap(List::stream)` | `[1, 2, 3]` |
| `mapToInt(hàm)` | đổi sang `IntStream` | `mapToInt(Integer::intValue)` | để dùng `sum/max/average` |
| `mapToObj(hàm)` | `IntStream` sang `Stream<T>` | `IntStream.range(0, 3).mapToObj(i -> "x" + i)` | `[x0, x1, x2]` |
| `boxed()` | `IntStream` sang `Stream<Integer>` | `Arrays.stream(nums).boxed()` | để dùng `toList()` |

### Bước kết thúc (kéo stream chạy)
| Hàm | Trả về | Ví dụ trên `codes` | Kết quả |
|---|---|---|---|
| `toList()` | `List` bất biến (Java 16+) | `filter(...).toList()` | một `List` |
| `collect(Collectors...)` | tuỳ collector | xem phần Collectors | |
| `count()` | `long` | `filter(c -> c == 404).count()` | `2` |
| `anyMatch(đk)` | `boolean`, có ít nhất 1 thoả | `anyMatch(c -> c >= 500)` | `true` |
| `allMatch(đk)` | `boolean`, tất cả thoả | `allMatch(c -> c >= 200)` | `true` |
| `noneMatch(đk)` | `boolean`, không cái nào thoả | `noneMatch(c -> c < 0)` | `true` |
| `findFirst()` | `Optional` phần tử đầu | `findFirst().get()` | `200` |
| `max(Comparator)` / `min(...)` | `Optional` | `max(Integer::compare).get()` | `500` |
| `reduce(đầu, gộp)` | một giá trị | `reduce(0, Integer::sum)` | `1709` |
| `forEach(hàm)` | không trả gì | `forEach(System.out::println)` | in từng dòng |

### Riêng cho `IntStream` (sau `mapToInt` hoặc `Arrays.stream(int[])`)
| Hàm | Trả về | Ví dụ | Kết quả |
|---|---|---|---|
| `sum()` | `int` | `codes.stream().mapToInt(Integer::intValue).sum()` | `1709` |
| `max()` / `min()` | `OptionalInt` | `....max().getAsInt()` | `500` |
| `average()` | `OptionalDouble` | `....average().orElse(0)` | `341.8` |
| `toArray()` | `int[]` | `codes.stream().mapToInt(i -> i).toArray()` | mảng `int[]` |

:::note Vì sao có `mapToInt` mà không dùng thẳng `map`?
`Stream<Integer>` không có `sum()`. Phải đổi sang `IntStream` bằng `mapToInt(Integer::intValue)` (hoặc `mapToInt(i -> i)`) mới có `sum`, `max`, `average`.
:::

## Collectors: gom kết quả {#javastream-s3}

Dùng với `collect(...)`. Cần `import java.util.stream.Collectors;`.

| Cần gì | Cách viết | Kết quả trên `codes` |
|---|---|---|
| `Set` bỏ trùng | `collect(Collectors.toSet())` | `[404, 500, 200, 201]` (thứ tự không đảm bảo) |
| Nối chuỗi | `map(String::valueOf).collect(Collectors.joining(", ", "[", "]"))` | `"[200, 201, 404, 500, 404]"` |
| Đếm theo nhóm | `groupingBy(c -> c / 100 + "xx", Collectors.counting())` | `{2xx=2, 4xx=2, 5xx=1}` kiểu `Long` |
| Chia hai nhóm | `partitioningBy(c -> c < 400)` | `{false=[404, 500, 404], true=[200, 201]}` |
| Gom theo khoá | `groupingBy(c -> c / 100 + "xx")` | `{2xx=[200, 201], 4xx=[404, 404], 5xx=[500]}` |
| Đổi thành `Map` | `toMap(Test::ten, Test::ms)` | `{search=300, login=120, cart=80}` |

:::warn `HashMap` không đảm bảo thứ tự
`groupingBy` và `toMap` mặc định trả `HashMap`, nên thứ tự các khoá có thể khác mong đợi. Cần giữ thứ tự gặp đầu tiên thì dùng `groupingBy` bản 3 tham số bên dưới.
:::

### `groupingBy` có 3 dạng
```java
// Dạng 1: gom phần tử vào List. {2xx=[200, 201], 4xx=[404, 404], 5xx=[500]}
Collectors.groupingBy(c -> c / 100 + "xx")

// Dạng 2: có collector đếm/cộng cho từng nhóm. {2xx=2, 4xx=2, 5xx=1}
Collectors.groupingBy(c -> c / 100 + "xx", Collectors.counting())

// Dạng 3: tự chọn loại Map. LinkedHashMap giữ thứ tự gặp đầu tiên
Collectors.groupingBy(c -> c / 100 + "xx", LinkedHashMap::new, Collectors.summingInt(c -> 1))
```

Dạng 3 chạy từng bước với `[200, 201, 404, 500, 404]`:

| Phần tử | Khoá `c / 100 + "xx"` | `LinkedHashMap` sau bước này |
|---|---|---|
| 200 | `2xx` | `{2xx=1}` |
| 201 | `2xx` | `{2xx=2}` |
| 404 | `4xx` | `{2xx=2, 4xx=1}` |
| 500 | `5xx` | `{2xx=2, 4xx=1, 5xx=1}` |
| 404 | `4xx` | `{2xx=2, 4xx=2, 5xx=1}` |

### `counting()` hay `summingInt(c -> 1)`?
- `counting()` trả `Long`. Hàm của bạn khai báo `Map<String, Integer>` thì **không gán được**.
- `summingInt(c -> 1)` trả `Integer`. Dùng cái này khi đề yêu cầu `Map<..., Integer>`.

### Gom theo nhóm rồi lấy một phần của phần tử
```java
// ds: login=PASS (120ms), search=FAIL (300ms), cart=FAIL (80ms)
ds.stream().collect(Collectors.groupingBy(Test::kq, Collectors.mapping(Test::ten, Collectors.toList())));
// {PASS=[login], FAIL=[search, cart]}
```

## Stream trên String, int[], Map {#javastream-s4}

### String: dùng `chars()`
```java
"banana".chars()                         // IntStream: 98, 97, 110, 97, 110, 97 (mã ký tự)
        .mapToObj(c -> (char) c)         // Stream<Character>: b, a, n, a, n, a
        .toList();                       // [b, a, n, a, n, a]
```
`chars()` trả `IntStream`, không phải `Stream<Character>`. Phải có `mapToObj(c -> (char) c)` để ép về ký tự.

### `int[]`: dùng `Arrays.stream`
```java
int[] nums = {1, 2, 3, 4, 3};
Arrays.stream(nums).sum();                          // 13
Arrays.stream(nums).max().getAsInt();               // 4
Arrays.stream(nums).boxed().toList();               // [1, 2, 3, 4, 3]
Arrays.stream(nums).distinct().count() < nums.length;   // true (còn 4 giá trị khác nhau, mảng có 5)
```
`List.of(nums)` với `int[]` **không** ra `List<Integer>`. Phải đi qua `Arrays.stream(nums).boxed().toList()`.

### Map: dùng `entrySet().stream()`
```java
// results: login=PASS, search=FAIL, cart=FAIL, logout=null
results.entrySet().stream()
       .filter(e -> "FAIL".equals(e.getValue()))   // giữ search, cart (logout null bị loại, không lỗi)
       .map(Map.Entry::getKey)                     // search, cart
       .sorted()                                   // cart, search
       .toList();                                  // [cart, search]
```

### Nhiều tiêu chí sắp xếp
```java
// ds: login=PASS 120ms, search=FAIL 300ms, cart=FAIL 80ms
ds.stream()
  .sorted(Comparator.comparing(Test::kq).thenComparing(Test::ms, Comparator.reverseOrder()))
  .map(Test::ten).toList();
// [search, cart, login]: FAIL trước PASS, trong FAIL thì ms lớn trước
```

## Bài Bai1Java: vòng lặp so với stream {#javastream-s5}

### Bài 1: đếm ký tự, giữ thứ tự
```java
// Vòng lặp. merge(c, 1, Integer::sum): chưa có thì đặt 1, có rồi thì cộng thêm 1
Map<Character, Integer> map = new LinkedHashMap<>();
for (char c : input.toCharArray()) map.merge(c, 1, Integer::sum);

// Stream
input.chars().mapToObj(c -> (char) c)
     .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.summingInt(c -> 1)));
// "banana" -> {b=1, a=3, n=2}
```
Nếu bỏ `LinkedHashMap::new` thì kết quả là `{a=3, b=1, n=2}`: đúng số đếm nhưng **sai thứ tự**, test sẽ ✗.

### Bài 2: gom nhóm status code
```java
// Vòng lặp
for (Integer code : codes) map.merge((code / 100) + "xx", 1, Integer::sum);

// Stream
codes.stream()
     .collect(Collectors.groupingBy(c -> c / 100 + "xx", LinkedHashMap::new, Collectors.summingInt(c -> 1)));
// [200, 201, 404, 500, 404] -> {2xx=2, 4xx=2, 5xx=1}
```

### Bài 3: có phần tử trùng không
```java
// Vòng lặp (dừng ngay khi gặp trùng)
Set<Integer> seen = new HashSet<>();
for (int n : nums) if (!seen.add(n)) return true;
return false;

// Stream (đi hết mảng)
return nums != null && Arrays.stream(nums).distinct().count() < nums.length;
// [1, 2, 3, 4, 3] -> true     [1, 2, 3] -> false
```

### Các bài khác trong bộ, viết bằng stream
```java
// 4. uniqueInOrder: bỏ id trùng, giữ thứ tự        ["A","C","A","B","C"] -> [A, C, B]
ids.stream().distinct().toList();

// 6. secondLargest: số lớn thứ hai khác nhau        [4,1,7,3,7,5] -> 5
nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

// 7. parseValidIntegers (bản stream chỉ nhận số nguyên đúng dạng)   [" 42 ","abc",null,"-7"] -> [42, -7]
raw.stream().filter(Objects::nonNull).map(String::trim)
   .filter(s -> s.matches("-?\\d+")).map(Integer::parseInt).toList();

// 8. normalizeName                                   " jOHN smith " -> "John Smith"
Arrays.stream(raw.trim().split("\\s+"))
      .map(w -> w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase())
      .collect(Collectors.joining(" "));

// 9. failedTests                                     {login=PASS, search=FAIL, cart=FAIL} -> [cart, search]
results.entrySet().stream().filter(e -> "FAIL".equals(e.getValue()))
       .map(Map.Entry::getKey).sorted().toList();
```
Các đoạn này chưa xử lý trường hợp `null` hoặc rỗng. Đề thi yêu cầu thì thêm `if` kiểm tra ở đầu hàm như bản vòng lặp.

## Lỗi hay gặp {#javastream-s6}

:::danger Dễ sai
- **Dùng lại stream**: `Stream<Integer> s = codes.stream(); s.count(); s.count();` lần hai ném `IllegalStateException: stream has already been operated upon or closed`. Muốn xử lý lại thì gọi `codes.stream()` mới.
- **Quên bước kết thúc**: `codes.stream().filter(...)` đứng một mình không làm gì cả, kể cả lệnh `System.out.println` bên trong `filter` cũng không chạy.
- **`toList()` trả list bất biến**: gọi `.add(...)` ném `UnsupportedOperationException`. Cần sửa tiếp thì dùng `new ArrayList<>(stream.toList())` hoặc `collect(Collectors.toList())`.
- **`counting()` ra `Long`**, không gán được vào `Map<..., Integer>`. Dùng `summingInt(c -> 1)`.
- **Mất thứ tự** khi không truyền `LinkedHashMap::new` vào `groupingBy`.
- **`max` / `min` / `findFirst` trả `Optional`**: `.get()` trên list rỗng ném `NoSuchElementException`. Dùng `orElse(...)` hoặc `orElseThrow()`.
- **`Arrays.stream(int[])` ra `IntStream`**: không có `toList()`, phải `boxed()` trước.
- **Lambda không đổi được biến cục bộ bên ngoài**: `int dem = 0; list.forEach(x -> dem++);` không biên dịch. Dùng `count()` hoặc `reduce`.
:::

:::tip Khi nào dùng vòng lặp, khi nào dùng stream?
- **Stream hợp** với việc lọc, đổi, gom nhóm, đếm: mô tả "lấy gì" ngắn hơn vòng lặp.
- **Vòng lặp hợp** khi cần dừng sớm, nhiều biến trạng thái, ném lỗi giữa chừng, hoặc logic dài hơn 3 bước. Bài 3 là ví dụ: `HashSet` dừng ngay khi gặp trùng, còn `distinct()` luôn đi hết mảng.
- Đề thi kiểm tra Map/Set/String thì vòng lặp dễ giải thích từng dòng hơn. Biết cả hai thì chọn cách bạn giải thích được.
:::

:::qa
Trong code test, stream hay dùng để kiểm tra bảng trên UI: `rows.stream().map(Row::getName).toList()` lấy cột tên, `assertTrue(prices.stream().allMatch(p -> p > 0))` kiểm tra mọi dòng có giá dương, và `ds.stream().filter(...).count()` đếm số case FAIL để so với số báo cáo.
:::
