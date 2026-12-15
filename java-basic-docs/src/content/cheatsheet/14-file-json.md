---
group: java
icon: pi-file
title: File và JSON (Jackson)
---
```java
Path p = Path.of("data", "a.txt");
String t = Files.readString(p);      List<String> lines = Files.readAllLines(p);
Files.writeString(p, "nội dung");    Files.exists(p);     Files.createDirectories(p.getParent());

ObjectMapper om = new ObjectMapper();
String json = om.writeValueAsString(obj);                       // object -> JSON
Person x = om.readValue(json, Person.class);                    // JSON -> object
List<Person> l = om.readValue(json, new TypeReference<List<Person>>() {});
```

:::tip Mẹo
- Đường dẫn dùng `Path.of(...)` thay vì nối chuỗi `"a\\b"` để chạy được cả Windows và Linux.
- File test data để trong `src/test/resources`, đọc theo đường dẫn tương đối.
:::

:::danger Dễ sai
- Jackson cần constructor rỗng (hoặc `record`) và getter/setter, nếu không `readValue` lỗi.
- Đọc `List<T>` phải dùng `TypeReference`; truyền `List.class` thì ra list `LinkedHashMap`.
- JSON có field lạ mà class không có → lỗi; bật `FAIL_ON_UNKNOWN_PROPERTIES = false` hoặc `@JsonIgnoreProperties(ignoreUnknown = true)`.
- `Files.readString` lỗi `NoSuchFileException` khi chạy ở thư mục khác: kiểm tra thư mục làm việc.
:::
