---
group: java
icon: pi-font
title: String hay dùng
---
```java
s.length();              s.charAt(0);
s.substring(1, 4);       s.indexOf("ab");
s.toLowerCase();         s.trim();
s.contains("x");         s.replace("a", "b");
s.split(",");            String.join("-", list);
s.equals(t);             s.equalsIgnoreCase(t);   // KHÔNG dùng == để so sánh nội dung
s.isEmpty();             s.isBlank();             s.startsWith("a");
String.format("%02d:%.1f %s", 5, 2.55, "ok");
new StringBuilder().append(1).append("a").reverse().toString();   // nối nhiều lần thì dùng StringBuilder
String t = """
    nhiều dòng
    """;                                           // text block (Java 15+)
```

:::tip Mẹo
- String **bất biến**: `s.trim()` trả về chuỗi mới, phải gán lại `s = s.trim()`.
- So chuỗi với hằng: viết `"Admin".equals(s)` để không lỗi khi `s` là `null`.
:::

:::danger Dễ sai
- `==` so địa chỉ, có lúc đúng có lúc sai (string pool). Luôn dùng `equals`.
- `substring(1, 4)` lấy ký tự 1, 2, 3 (không gồm 4).
- `split(".")` không tách theo dấu chấm vì `.` là regex; viết `split("\\.")`.
- Nối chuỗi trong vòng lặp bằng `+` chậm; dùng `StringBuilder`.
:::
