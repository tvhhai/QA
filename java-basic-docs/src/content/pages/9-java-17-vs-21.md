---
group: ref
id: ver21
title: Java 17 vs 21 (và 8 / 11 / 25)
icon: pi pi-history
summary: Java 21 có ổn định không, đáng nâng lên không, cú pháp mới tiện ở đâu, và những điểm khác nhau cần note khi nâng từ 17.
---

## Java 21 đã ổn định chưa? Có nên học 21?

**Có.** Java 21 (phát hành 9/2023) là bản **LTS** (hỗ trợ dài hạn, thường được bảo trì nhiều năm bởi các nhà phân phối như Temurin, Oracle, Microsoft, Amazon). Mọi tính năng trong chương 15 đều đã là **chính thức**, các thư viện/IDE/Maven/JUnit/Playwright Java đều hỗ trợ.

::diagram release-timeline | Các bản LTS: doanh nghiệp thường đứng ở 8 / 11 / 17 / 21; 25 là LTS mới hơn

| Bản | LTS? | Đáng nhớ nhất |
|---|---|---|
| **8** (2014) | ✅ | lambda, Stream, `Optional`, `java.time` — vẫn còn trong nhiều hệ thống cũ |
| **11** (2018) | ✅ | `var` (từ 10), `HttpClient`, `String.isBlank/strip/lines/repeat`, chạy `java File.java` |
| **17** (2021) | ✅ | `record`, `sealed`, text block, `instanceof` pattern, switch expression, `Stream.toList()` |
| **21** (2023) | ✅ | **pattern matching cho switch, record pattern, virtual threads, sequenced collections** |
| **25** (2025) | ✅ | LTS mới hơn (chốt thêm: scoped values, flexible constructor bodies, viết chương trình nhỏ không cần khai báo class…) |

:::tip Nên chọn gì để học?
**Học trên Java 21.** Nó gói gọn mọi thứ hiện đại đang được dùng, và là nền chung hợp lý nhất hiện nay. Code Java 21 **chạy được nguyên trên 25** nên không phải học lại. Còn công ty dùng 8/11/17 thì phần lớn kiến thức vẫn dùng được — chỉ cần biết tính năng nào "từ bản nào mới có" (bảng bên dưới).
:::

:::note Nên cài bản JDK nào (bản quyền)?
Dùng **Eclipse Temurin** (OpenJDK) — miễn phí, không giới hạn thương mại, giấy phép GPLv2 + Classpath Exception. Tránh "Oracle JDK" cho doanh nghiệp trừ khi đã xem kỹ điều khoản (Oracle đổi điều khoản nhiều lần; một số bản yêu cầu trả phí cho dùng thương mại).
:::

## Cú pháp mới, tiện hơn ra sao?

### 1. instanceof pattern (16)
```java
// 17 vẫn viết được cả hai; trước 16 chỉ có kiểu cũ
if (o instanceof String) { String s = (String) o; use(s); }   // cũ
if (o instanceof String s) { use(s); }                        // mới
```

### 2. Pattern matching cho switch (21) – thay chuỗi if/else instanceof
```java
// Java 17
String mota;
if (h instanceof Tron) { Tron t = (Tron) h; mota = "tron " + t.banKinh(); }
else if (h instanceof ChuNhat) { ChuNhat c = (ChuNhat) h; mota = "cn " + c.dai(); }
else { throw new IllegalStateException(); }

// Java 21
String mota = switch (h) {
    case Tron t -> "tron " + t.banKinh();
    case ChuNhat c -> "cn " + c.dai();
};                                   // sealed → đủ nhánh, không cần default
```

### 3. Record pattern (21)
```java
// Java 17: lấy từng thành phần thủ công
if (o instanceof Diem) { Diem d = (Diem) o; int x = d.x(), y = d.y(); ... }
// Java 21: "mổ" luôn
if (o instanceof Diem(int x, int y)) { ... }
```

### 4. Sequenced Collections (21)
```java
list.get(list.size() - 1);     // 17
list.getLast();                // 21
new ArrayList<>(list); Collections.reverse(copy);   // 17: đảo ngược
list.reversed();               // 21 (view)
```

### 5. Virtual threads (21)
```java
// 17: pool cố định, bị giới hạn số luồng hệ điều hành
var pool = Executors.newFixedThreadPool(200);
// 21: mỗi tác vụ một luồng ảo, hàng trăm nghìn cũng được
try (var pool = Executors.newVirtualThreadPerTaskExecutor()) { ... }
```

### 6. Vài method nhỏ nhưng hay dùng
| Bản | Có gì |
|---|---|
| 17 | `Stream.toList()`, `RandomGenerator`, `HexFormat` |
| 19 | `HashMap.newHashMap(n)` |
| 21 | `Math.clamp(v, min, max)`, `StringBuilder.repeat(...)`, `String.indexOf(ch, from, to)`, `String.splitWithDelimiters`, `Character.isEmoji` |

## Khác biệt giữa 17 và 21 cần note lại

| Chủ đề | Java 17 | Java 21 | Lưu ý |
|---|---|---|---|
| Pattern matching `switch` | ❌ (preview) | ✅ chính thức | cần **JDK 21**; xếp case cụ thể trước case chung |
| Record pattern | ❌ | ✅ | chỉ dùng trong `instanceof`/`switch` |
| Virtual threads | ❌ | ✅ | tốt cho tác vụ chờ I/O (HTTP, DB), **không** giúp việc tính toán nặng CPU |
| Sequenced Collections | ❌ | ✅ | thêm method `getFirst/getLast/reversed` vào `List`, `Deque`, `LinkedHashSet`… |
| **Charset mặc định** | UTF-8 (từ 18) | UTF-8 | khác Java 8–17? từ **18** UTF-8 là mặc định trên mọi hệ điều hành (trước đó Windows dùng cp1252) — đọc file không chỉ charset sẽ cho kết quả khác Java 11/17 cũ |
| `SecurityManager` | deprecated | tắt hẳn mặc định, sẽ gỡ | thư viện cũ dựa vào nó có thể lỗi |
| Cảnh báo "dynamic agent loading" | không | **có cảnh báo** khi thư viện nạp agent lúc chạy (Mockito, ByteBuddy…) | chỉ là cảnh báo; thêm `-XX:+EnableDynamicAgentLoading` hoặc nâng thư viện |
| `finalize()` | deprecated | deprecated for removal | dùng `try-with-resources`/`Cleaner` |
| GC mặc định | G1 | G1 (thêm **Generational ZGC**) | chỉ bật khi cần độ trễ cực thấp |
| String Templates / `_` ẩn danh | – | **preview** | cần `--enable-preview`; **không** dùng trong code thật |

### Rủi ro khi nâng từ 17 lên 21
:::warn Kiểm tra trước khi nâng
- **Công cụ build/thư viện** phải đủ mới: `maven-compiler-plugin` ≥ 3.11, Lombok, Mockito, ByteBuddy, Spring… nên dùng bản **hỗ trợ 21** (thường chỉ cần cập nhật phiên bản phụ).
- **Biên dịch lại**: chương trình biên dịch bằng 21 **không chạy** được trên JVM 17 (`UnsupportedClassVersionError`). Nâng cả máy dev, CI lẫn máy chạy thật.
- **Class tự cài đặt `List`**: nếu bạn có class `implements List` với method tên `getFirst/getLast/reversed` kiểu trả về khác, có thể **không biên dịch được** do trùng method mới của Java 21 (hiếm gặp).
- Bật cờ cảnh báo để thấy sớm: `-Xlint:all`.
:::

## Kiểm tra & đổi bản JDK

```powershell
java -version        # phiên bản JVM đang chạy
mvn -v               # xem Maven đang dùng JDK nào (dòng "Java version")
echo $env:JAVA_HOME  # thư mục JDK mà Maven/IDE sẽ dùng
```

- Trong `pom.xml`: `<maven.compiler.release>21</maven.compiler.release>` quyết định bản **ngôn ngữ** biên dịch.
- Máy có nhiều JDK (8/17/21): đổi bằng biến `JAVA_HOME` (hoặc công cụ như `scoop reset temurin21-jdk`), và chọn JDK trong IDE (IntelliJ: *Project Structure → SDK*).
- Chạy thử một file không cần Maven (từ Java 11): `java Hello.java`.

:::qa
Đối với dự án test automation: nâng JDK ít rủi ro hơn nâng ứng dụng thật, vì test thường chỉ dùng JUnit + Playwright + vài thư viện. Nhưng hãy chắc **CI dùng cùng bản JDK** với máy bạn, nếu không sẽ gặp kiểu "chạy được trên máy tôi" (lỗi `UnsupportedClassVersionError`, hay khác charset khi đọc file).
:::
