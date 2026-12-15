---
group: ref
id: jsts
title: Java ↔ JavaScript / TypeScript
icon: pi pi-arrow-right-arrow-left
summary: Bảng đối chiếu để người đã biết JS/TS dựng "bản đồ" Java trong đầu nhanh nhất: giống ở đâu, khác ở đâu, bẫy nào hay dính.
---

## Bức tranh lớn

Hai thế giới này giải cùng một bài toán theo hai kiểu: **JS/TS** = ngôn ngữ linh hoạt, một luồng, chạy trên Node/trình duyệt; **Java** = ngôn ngữ kiểu tĩnh chặt, nhiều luồng thật, chạy trên JVM.

::diagram build-pipelines | Cả hai đều "biên dịch rồi chạy" — nhưng TS xóa kiểu, còn bytecode Java vẫn giữ kiểu

| | JavaScript / TypeScript | Java |
|---|---|---|
| Biên dịch | TS → JS (`tsc`, esbuild…); JS chạy trực tiếp | `.java` → bytecode `.class` (`javac`) |
| Môi trường chạy | Node.js (V8) / trình duyệt | JVM |
| Kiểu | JS động; TS tĩnh nhưng **chỉ lúc compile** | tĩnh, kiểm tra compile **và** lúc chạy |
| Mô hình chạy | 1 luồng + event loop (`async/await`) | nhiều luồng thật (+ virtual thread) |
| Gói / build | npm / pnpm, `package.json` | Maven / Gradle, `pom.xml` |
| Thư viện nằm ở | `node_modules/` (trong project) | `~/.m2/` (dùng chung toàn máy) |
| Test | Jest, Vitest, Playwright Test | JUnit, TestNG, Playwright Java |
| Định dạng code | ESLint + Prettier | Checkstyle, Spotless, formatter của IDE |
| Giá trị "không có" | `undefined` và `null` | chỉ `null` (và `Optional`) |

:::note Hai điều đáng nhớ nhất
1. **Java bắt bạn khai báo kiểu** cho mọi thứ và kiểm tra rất chặt: nhiều chữ hơn, nhưng lỗi bị bắt sớm và IDE gợi ý cực chuẩn.
2. **Mọi thứ nằm trong class.** Không có hàm/biến đứng một mình ngoài class (kể cả `main`).
:::

## Cú pháp tương đương

| Việc | TypeScript | Java |
|---|---|---|
| Biến | `let x: number = 5` | `int x = 5;` |
| Hằng | `const PI = 3.14` | `final double PI = 3.14;` |
| Suy luận kiểu | `let s = "a"` | `var s = "a";` (vẫn tĩnh!) |
| In ra | `console.log(x)` | `System.out.println(x);` |
| Chuỗi nội suy | `` `Chào ${ten}` `` | `"Chào " + ten` / `"Chào %s".formatted(ten)` |
| Hàm | `function cong(a: number, b: number) {…}` | `static int cong(int a, int b) {…}` (trong class) |
| Arrow / lambda | `x => x * 2` | `x -> x * 2` |
| Mảng động | `const a = [1, 2]; a.push(3)` | `var a = new ArrayList<>(List.of(1, 2)); a.add(3);` |
| Từ điển | `new Map<string, number>()` | `new HashMap<String, Integer>()` |
| Object tạm | `{ ten: "An", tuoi: 20 }` | `record Nguoi(String ten, int tuoi) {}` rồi `new Nguoi("An", 20)` |
| Duyệt | `for (const x of arr)` | `for (int x : arr)` |
| So sánh bằng | `a === b` | số: `a == b`; chuỗi/object: `a.equals(b)` |
| Có thể null | `x?.y ?? "mặc định"` | `Optional.ofNullable(x).map(..).orElse("mặc định")` |
| Spread | `[...a, ...b]` | `new ArrayList<>(a)` rồi `addAll(b)` |
| Destructuring | `const {x, y} = p` | `p.x()`, hoặc record pattern (Java 21) |
| Union kiểu | `type S = A \| B` | `sealed interface S permits A, B` |
| Enum | `enum Color {Red}` / union chuỗi | `enum Color { RED }` (là class đầy đủ) |
| async | `await fetch(...)` | gọi đồng bộ, hoặc `CompletableFuture` / virtual thread |
| Import | `import { x } from './a'` | `import com.foo.X;` (theo package, không theo đường dẫn file) |

## Những khác biệt dễ vấp nhất

:::danger Top bẫy khi chuyển từ JS/TS sang Java
1. **`7 / 2` là `3`** (chia số nguyên). JS luôn ra `3.5`.
2. **`==` trên chuỗi so sánh địa chỉ.** Dùng `.equals()`. Không có `===`.
3. **Không có truthy/falsy.** `if (list)`, `if (str)`, `if (n)` đều là lỗi biên dịch; phải là `boolean` thật.
4. **Mảng cố định**, không `push`. Muốn co giãn dùng `ArrayList`.
5. **`str.length()` mà `arr.length`** — cái có ngoặc, cái không.
6. **`HashMap` không giữ thứ tự** (khác `Map` của JS). Cần thứ tự → `LinkedHashMap`.
7. **Không có tham số mặc định/optional.** Dùng overload.
8. **Lambda chỉ đọc được biến local "effectively final"**; không `i++` biến bên ngoài từ trong lambda.
9. **Checked exception**: gọi `Files.readString` mà không `try/catch`/`throws` là lỗi biên dịch.
10. **Không có object literal**, `undefined`, `any` (có `Object` nhưng phải ép kiểu).
:::

## Điểm giống (bạn đã biết sẵn)

- **Cú pháp C-style**: `if/else`, `for`, `while`, `switch`, `try/catch/finally`, `{ }`, `;` — gần như y hệt.
- **Class & kế thừa**: `class`, `extends`, `super`, `static`, `abstract`, `instanceof`, getter/setter theo quy ước.
- **Chuỗi bất biến**, `substring/indexOf/split/replace/toLowerCase` quen mặt.
- **Lambda + chuỗi biến đổi dữ liệu**: `filter/map/reduce` ↔ Stream.
- **Generics** có cú pháp `<T>` như TS, và cũng bị xóa lúc chạy (erasure).
- **Truyền tham trị** cho object (bản sao của tham chiếu) y như JS.

## Ánh xạ hệ sinh thái cho người làm QA Automation

| Bạn quen (JS/TS) | Bên Java |
|---|---|
| `npm install`, `package.json` | `mvn install` / thêm `<dependency>` vào `pom.xml` |
| `npm test` | `mvn test` |
| Jest / Vitest (`expect(x).toBe(y)`) | JUnit (`assertEquals(y, x)`) — **thứ tự đối số: (mong đợi, thực tế)**, ngược trực giác `expect(thực tế)` |
| `describe` / `it` / `beforeEach` | class test / `@Test` / `@BeforeEach` |
| Playwright Test (TS) | Playwright Java: **API gần như giống**, khác ở cú pháp và `try-with-resources` thay `await` |
| `await page.click(..)` | `page.click(..)` (đồng bộ, không `await`) |
| `axios` / `fetch` | `HttpClient` (có sẵn từ Java 11) / RestAssured |
| `JSON.parse` | Jackson `ObjectMapper` / Gson |
| `faker` | `net.datafaker` (Datafaker) |
| `dayjs` / `date-fns` | `java.time` (có sẵn) |
| ESLint | Checkstyle / SpotBugs / IDE inspections |

:::qa
Lời khuyên thực tế: đọc Java **đừng "dịch từng dòng" sang JS trong đầu** mà hãy nhớ 3 ý: (1) kiểu tĩnh nên IDE gợi ý được hết — hãy dựa vào nó, (2) object là instance của class đã khai báo, (3) mọi thứ có thể lỗi (checked exception) đều được trình biên dịch nhắc. Khi test fail, đọc **stack trace** từ dòng `at` đầu tiên thuộc code của bạn.
:::
