---
group: review
id: on-tap-lo-trinh
title: Ôn tập · Học tiếp M5 hay ôn lại? Cần nắm gì?
icon: pi pi-compass
summary: Kết luận về M5, phần phải nắm và phần biết thêm của M1 đến M4 (dựa trên nhãn P0 và điểm thi trên Coach), và lịch ôn mỗi ngày.
---

## Kết luận nhanh {#on-tap-lo-trinh-s1}

**Nên học tiếp M5, không cần quay lại học M1 từ đầu.** Song song, mỗi ngày luyện 30 đến 45 phút bộ bài tập có `main` (trang **Ôn tập · Bộ bài tập chạy bằng main**).

Lý do:

- **M5 chính là framework của công ty**: `java-testng-playwright-q3-2026` gồm Java 21, Playwright 1.31.0, TestNG 7.8.0 và Allure. Việc "QA auto, Java, Playwright" sếp giao sẽ làm trong đúng framework này. M5 không phải phần học thêm.
- M5 có 6 bài (18 Q&A, 6 Live Coding, 6 Lab) và **bài thi cổng 15 câu trong 30 phút, cần từ 80%**. Qua cổng mới mở **M5 FW Practice** (review Merge Request thật).
- M5 đang khoá. Muốn mở phải **thi xong M4** (5/5 bài M4 đã Passed).
- Điểm thi M1 đến M3 đều đạt, chỉ có vài chủ đề yếu. Ôn đúng chỗ yếu nhanh hơn học lại cả module.

| Module | Điểm thi | Chủ đề yếu nhất (đều là P0) |
|---|---|---|
| M1 Java | 84% | **Collections Map Comparators 30%, Coach ghi "Reteach"** (bài đếm ký tự "banana") |
| M2 XPath | 86% | Relational Axes & Row Anchoring 67% |
| M3 Playwright | 89% | Extracting State, Tables, Dropdowns, Uploads 80%; Multi-Tab, Downloads, Tracing 83% |
| M4 API | chưa thi | 5/5 bài đã Passed. L3 (Playwright API) là hướng chính, L4 (REST Assured) Coach ghi là *Secondary Track* |

:::tip Thứ tự đề xuất
1. Thi M4 để mở M5.
2. Học M5 bài 1 đến 6, mỗi ngày 1 bài, rồi thi cổng.
3. Mỗi sáng làm lại **Bộ 1 (Java)** cho tới khi được 35/35 trong 25 phút mà không nhìn đáp án. Sau đó chuyển sang Bộ 2, 3, 4.
:::

## Coach đánh dấu "quan trọng" thế nào? {#on-tap-lo-trinh-s2}

Coach không gắn nhãn "quan trọng / nên biết" cho từng bài học. Có 3 tín hiệu dùng được:

- **P0 trong báo cáo thi** (Critical). Mỗi chủ đề phải đạt từ 60%, riêng P0 phải từ 70%. M1, M3 và 3/4 chủ đề M2 đều là P0.
- **Bắt buộc so với tuỳ chọn**:
  - M3 ghi rõ cả 15 Q&A và 25 Live Coding là bắt buộc.
  - Trong XPath Lab, nút "Optional extra exercises" ghi là *không tính vào cổng thi*.
  - M4 L4 (REST Assured) là *Secondary Track*.
- **M5 dùng tới cái gì**. Ví dụ ThreadLocal (M1 L10) nghe như nâng cao, nhưng M5 dùng `ThreadLocal<APIRequestContext>` trong `ApiClientFactory`, nên xếp vào phần phải nắm.

Bảng ở mục sau được phân loại theo 3 tín hiệu này.

## Phải nắm (live code được) và biết thêm {#on-tap-lo-trinh-s3}

### Java (M1): ưu tiên số 1 vì đang yếu nhất

| Phải nắm, tự gõ được | Biết thêm, đọc hiểu là đủ |
|---|---|
| String: `trim`, `split("\\s+")`, `substring`, `equals`, `isBlank`, `String.format`, `String.join` | `StringBuilder` tối ưu, regex phức tạp |
| `if` / `for` / `for-each` / `break` / `continue`, toán tử 3 ngôi | `switch` kiểu mới, nhãn `break` |
| **List, Set, Map**: `ArrayList`, `LinkedHashSet`, `TreeSet`, `LinkedHashMap`, `getOrDefault`, `merge`, `entrySet` | `Comparator.comparing().thenComparing()`, `PriorityQueue` |
| Chặn null: kiểm `x == null` trước khi gọi hàm, `"FAIL".equals(v)` | `Optional` chuỗi dài |
| Exception: `try/catch`, `throw new IllegalArgumentException(...)`, checked và unchecked | Tự viết exception riêng |
| Class, constructor, `extends`, `@Override`, `super`, interface và lambda | Generics `<T extends ...>`, wildcard |
| `static`, `final`, `ThreadLocal` (M5 dùng) | Stream nâng cao (`groupingBy`, `flatMap`) |
| Jackson `readTree` / `path` / `asText` (đọc JSON của API) | Tự viết serializer |

### XPath (M2): đã vững 70 đến 80%, chỉ cần giữ tay

| Phải nắm | Biết thêm |
|---|---|
| `normalize-space()`, `contains()`, `@id` / `@name` ổn định | `position()`, `last()`, `translate()` |
| **Neo theo hàng**: `//tr[td[normalize-space()='X']]` | Trục `following::` / `preceding::` (không có sibling) |
| `following-sibling::td[n]`, `preceding-sibling::td[1]`, `ancestor::` | Gộp nhiều biểu thức bằng dấu gạch đứng |
| Không dùng `[N]` cứng cho hàng. Tham số hoá bằng `String.format("...'%s'...", x)` | XPath 2.0 (Playwright không hỗ trợ) |

### Playwright (M3): mới 40 đến 50%, cần luyện thêm

| Phải nắm | Biết thêm |
|---|---|
| `Playwright.create()`, `launch`, `newContext`, `newPage`, `navigate`, `title` | Nhiều context song song, `storageState` |
| `locator`, `fill`, `click`, `check`, `selectOption`, `hover` | `dblclick`, `dragTo`, `evaluate` |
| Đọc: `innerText`, `inputValue`, `allInnerTexts`, `count`, `nth`, `all()` | `textContent` và `innerText` khác nhau chỗ nào |
| **`assertThat(locator).hasText / isVisible / hasValue`**, `waitFor`, không `Thread.sleep` | `waitForResponse`, `waitForFunction` |
| `page.onceDialog(...)` **trước** click, `page.waitForPopup(...)` | Frame, `frameLocator` |
| `setInputFiles(Path.of(...))` | Download, tracing, video, screenshot (M5 bài 5 dạy lại) |

### API (M4)

| Phải nắm | Biết thêm |
|---|---|
| Ý nghĩa 200, 201, 204, 400, 401, 403, 404, 409, 500 | 3xx, 429 |
| `APIRequestContext`: `get` / `post` / `put` / `delete`, `setHeader`, `setData`, `setQueryParam` | Tự viết interceptor |
| Đọc body bằng Jackson, kiểm tra **cả status lẫn body** | JSON Schema, contract test |
| Chuỗi bước (tạo, đọc lại theo id, xoá) và test âm (thiếu key, sai dữ liệu) | Idempotency chi tiết |
| `dispose()` khi xong (không có `close()`) | REST Assured (Secondary Track), Postman script |

## M5 học gì? Chuẩn bị trước những gì? {#on-tap-lo-trinh-s4}

| Bài M5 | Nội dung | Kiến thức cũ cần có |
|---|---|---|
| 1 | Kiến trúc POM 1 chiều: tests → pages → BasePage → PlaywrightActions ("WebUI") → Playwright API; BaseTest, ConfigReader | class, `extends`, constructor, `static` |
| 2 | `Locators.create(xpath)`, quy tắc ưu tiên XPath, CommonLocators, hàm `verify*`, `@Step`, quy tắc chờ spinner | XPath neo theo hàng, `String.format` |
| 3 | Viết test case: dữ liệu `LinkedHashMap`, `@Test` có 4 thuộc tính, `logger.step/passed/failed`, **không Assert, không hard wait** | Map, vòng lặp, web-first assertion |
| 4 | API POM: BaseApiTest, `ThreadLocal<APIRequestContext>`, services, endpoints, models (Lombok, Jackson) | `APIRequestContext`, Jackson, `ThreadLocal` |
| 5 | Chạy bằng Maven, TestNG XML; trace, video, Allure | Lệnh `mvn test` |
| 6 | Git branch, GitLab Merge Request review | `git` cơ bản |

:::note Liên hệ với bộ bài tập
- Bộ 1 luyện Map, String, exception, interface và Jackson (dùng cho M5 bài 3, 4).
- Bộ 2 luyện XPath trong `page.locator` (bài 2).
- Bộ 3 luyện `APIRequestContext` (bài 4).
- Bộ 4 luyện thao tác trang thật (bài 1, 3).
:::

## Mẹo live code bài "Write a Java function" {#on-tap-lo-trinh-s5}

Gần như mọi đề M1 đều theo 4 bước. Gõ khung trước, rồi mới nghĩ phần giữa:

```java
static Map<Character, Integer> countCharacters(String input) {
    Map<Character, Integer> result = new LinkedHashMap<>(); // 1. tạo chỗ chứa kết quả
    if (input == null || input.isEmpty()) {                 // 2. chặn null/rỗng, trả luôn
        return result;
    }                                                       //    ĐÓNG ngoặc if ở đây
    for (char c : input.toCharArray()) {                    // 3. duyệt
        result.put(c, result.getOrDefault(c, 0) + 1);       //    "banana": b=1, a=1, n=1, a=2, n=2, a=3
    }
    return result;                                          // 4. trả: {b=1, a=3, n=2}
}
```

:::warn Lỗi đã làm mất điểm M1
- Vòng `for` bị đặt **bên trong** khối `if` sau `return`. Đóng ngoặc `if` ngay sau `return result;`.
- Gõ sai tên hàm: `toChartArray` (đúng là `toCharArray`).
- Thiếu `;` cuối dòng. Editor của Coach không tự đóng ngoặc, nên trước khi nộp hãy xem dấu "✓ { } ( ) balanced".
:::
