---
group: review
id: on-tap-bai-tap
title: Ôn tập · Bộ bài tập chạy bằng main (Java + XPath + Playwright + API)
icon: pi pi-play
summary: 4 bộ bài có sẵn đầu vào, chạy main là ra ✓/✗. Làm từ nhanh đến chậm - Java thuần, XPath + Playwright không mạng, API với server giả, rồi trang M3 thật.
---

## Cách chạy {#on-tap-bai-tap-s1}

Code nằm ở `playwright-java-starter/src/test/java/qa/starter/practice/`. Bạn sửa file ở đó. Đáp án cùng tên class nằm trong thư mục con `dapan/`.

| Bộ | File | Nội dung | Thời gian chạy | Cần mạng? |
|---|---|---|---|---|
| 1 | `Bai1Java` | 12 hàm Java kiểu đề thi M1, 35 phép kiểm | dưới 1 giây | Không |
| 2 | `Bai2XPathPlaywright` | 3 chuỗi XPath + 7 thao tác Playwright trên HTML dựng sẵn, 17 phép kiểm | khoảng 5 giây | Không |
| 3 | `Bai3Api` | 8 hàm gọi Pet API giả bằng `APIRequestContext` + Jackson, 12 phép kiểm | khoảng 5 giây | Không |
| 4 | `Bai4TrangM3` | 8 thao tác trên trang M3 thật, 13 phép kiểm | 15 đến 30 giây | Có |

Mở PowerShell ở thư mục `playwright-java-starter` rồi chạy:

```powershell
.\run-practice.ps1 Bai1Java
.\run-practice.ps1 Bai1Java -DapAn
```

Lệnh thứ hai chạy bản đáp án để so kết quả. Trong VS Code cũng có thể bấm **Run** ngay trên hàm `main`.

Kết quả in ra từng dòng, ví dụ:

```
✓ "banana"                    mong đợi={b=1, a=3, n=2} | thực tế={b=1, a=3, n=2}
✗ [1, 2, 3, 4, 3]             mong đợi=true | thực tế=false
✗ 1. nút Save tìm thấy đúng 1 mong đợi=1 | lỗi=PlaywrightException (...)

Kết quả: 12/35 đúng
```

Bản khung (chưa làm) đã đúng sẵn vài ca null/rỗng nên không bắt đầu từ 0. Hàm nào ném lỗi chỉ bị ✗ ở dòng đó, các bài khác vẫn chạy tiếp.

:::tip Cách luyện để thuộc code
1. Làm Bộ 1 không nhìn đáp án, bấm giờ.
2. Bài nào ✗ thì mở `dapan/Bai1Java.java` xem **đúng bài đó**, đóng lại, gõ lại.
3. Hôm sau xoá thân hàm (hoặc `git checkout` file) và làm lại. Đạt 35/35 trong 25 phút thì sang Bộ 2.
:::

## Bộ 1 · Java thuần (Bai1Java) {#on-tap-bai-tap-s2}

Đúng dạng đề thi M1: "Write a Java function", có đầu vào và kết quả mẫu. Dữ liệu lấy từ việc QA hằng ngày.

:::exercise ontap-b1-1 | 1. countCharacters - đếm ký tự (đề M1 bị 30%) | easy
`"banana"` → `{b=1, a=3, n=2}` (giữ thứ tự gặp đầu tiên). `null` hoặc chuỗi rỗng → `{}`.
---hint---
- `new LinkedHashMap<>()` để giữ thứ tự.
- `result.put(c, result.getOrDefault(c, 0) + 1)`.
- Đóng ngoặc `if` ngay sau `return result;`.
:::

:::exercise ontap-b1-2 | 2. countStatusGroups - gom status code | easy
`[200, 201, 404, 500, 404]` → `{2xx=2, 4xx=2, 5xx=1}`.
---hint---
- Chia nguyên: `404 / 100` = `4`, nên `(code / 100) + "xx"` ra `"4xx"`.
:::

:::exercise ontap-b1-3 | 3. containsDuplicate | easy
`[1, 2, 3, 4, 3]` → `true`; `[1, 2, 3]` → `false`; `null` → `false`.
---hint---
- `Set.add(x)` trả `false` khi `x` đã có trong set.
:::

:::exercise ontap-b1-4 | 4. uniqueInOrder - bỏ id trùng | easy
`[A, C, A, B, C]` → `[A, C, B]`.
---hint---
- `new ArrayList<>(new LinkedHashSet<>(ids))`.
:::

:::exercise ontap-b1-5 | 5. findMinAndMax | medium
`[14, -3, 29, 0, 8]` → `[-3, 29]`; mảng rỗng hoặc `null` → `IllegalArgumentException`.
---hint---
- Gán `min = max = values[0]` rồi duyệt so sánh.
- `throw new IllegalArgumentException("...")`.
:::

:::exercise ontap-b1-6 | 6. secondLargest - số lớn thứ hai khác nhau | medium
`[4, 1, 7, 3, 7, 5]` → `5`; `[7, 7]` → lỗi.
---hint---
- `TreeSet` tự bỏ trùng và sắp xếp tăng dần.
- `set.lower(set.last())` là số đứng ngay trước số lớn nhất.
:::

:::exercise ontap-b1-7 | 7. parseValidIntegers - try/catch | medium
`[" 42 ", "abc", null, "-7", "12.5"]` → `[42, -7]`.
---hint---
- Bỏ qua `null` bằng `continue`.
- `Integer.parseInt(s.trim())` đặt trong `try`, `catch (NumberFormatException e)` thì bỏ qua.
:::

:::exercise ontap-b1-8 | 8. normalizeName - chuẩn hoá họ tên | medium
`"  jOHN   smith "` → `"John Smith"`; chuỗi trắng hoặc `null` → chuỗi rỗng.
---hint---
- `raw.trim().split("\\s+")` tách theo một hoặc nhiều khoảng trắng.
- `w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase()`.
- `String.join(" ", list)`.
:::

:::exercise ontap-b1-9 | 9. failedTests - duyệt Map | easy
`{login=PASS, search=FAIL, cart=FAIL, logout=null}` → `[cart, search]` (xếp A đến Z).
---hint---
- `for (Map.Entry<String, String> e : results.entrySet())`.
- `"FAIL".equals(e.getValue())`: đặt chuỗi hằng trước để không lỗi khi giá trị là null.
- `Collections.sort(list)`.
:::

:::exercise ontap-b1-10 | 10. filter - interface + lambda | easy
`filter([200, 404, 201, 500], s -> s >= 200 && s < 300)` → `[200, 201]`.
---hint---
- Gọi `rule.accept(code)` trong vòng lặp.
:::

:::exercise ontap-b1-11 | 11. dueDate - LocalDate | easy
`("2026-12-28", 5)` → `"02/01/2027"`.
---hint---
- `LocalDate.parse(iso).plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))`.
:::

:::exercise ontap-b1-12 | 12. availableNames - Jackson đọc JSON API | medium
`{"data":[{"name":"Buddy","status":"available"},{"name":"Max","status":"sold"}]}` → `[Buddy]`.
---hint---
- `MAPPER.readTree(json).path("data")` rồi `for (JsonNode pet : data)`.
- `path()` không lỗi khi thiếu field, nên không có `data` thì danh sách rỗng.
:::

## Bộ 2 · XPath + Playwright, không cần mạng (Bai2XPathPlaywright) {#on-tap-bai-tap-s3}

HTML chép lại phần form, `BookTable` và `productTable` của trang M3, nạp bằng `page.setContent(HTML)`. Không mất thời gian tải trang, chạy bao nhiêu lần cũng ra cùng kết quả.

:::exercise ontap-b2-1 | 1 đến 3. Viết chuỗi XPath (chưa cần trình duyệt) | easy
- `buttonByText("Save")` → `//button[normalize-space()='Save']`
- `cellRightOf("Learn Java", 3)` → `//table[@name='BookTable']//td[normalize-space()='Learn Java']/following-sibling::td[3]`
- `productRow("Laptop")` → `//table[@id='productTable']//tr[td[normalize-space()='Laptop']]`
---hint---
- `String.format("...'%s'...[%d]", text, n)`: `%s` cho chuỗi, `%d` cho số.
- `tr[td[...]]` nghĩa là chọn hàng `tr` có ô con `td` thoả điều kiện (neo theo hàng).
:::

:::exercise ontap-b2-2 | 4 đến 6. Form: fill, check, selectOption | easy
- `fillAndSave("Hai", "hai@test.vn", "male")` → `"Saved: Hai"`
- `checkByLabel("Sunday")` → `true`, và Monday vẫn chưa tick
- `selectCountry("japan")` → `"japan"`
---hint---
- Ô checkbox nằm trước label: `//label[normalize-space()='Sunday']/preceding-sibling::input[1]`.
- `selectOption(value)` rồi đọc lại bằng `inputValue()`.
:::

:::exercise ontap-b2-3 | 7 đến 9. Đọc bảng | medium
- `bookPrice("Learn Java")` → `500`
- `booksOf("Mukesh")` → `[Learn Java, Master In Selenium]`
- `totalBySubject()` → `{Selenium=3300, Java=500, Javascript=1300, JAVA=2000}`
---hint---
- `allInnerTexts()` trả `List<String>` của mọi phần tử khớp.
- Duyệt hàng: `rows.nth(i).locator("td").allInnerTexts()`, rồi `map.merge(subject, price, Integer::sum)`.
:::

:::exercise ontap-b2-4 | 10. pickProduct - tick checkbox trong hàng và trả giá | medium
`pickProduct("Laptop")` → `19.99`. Chỉ ô của Laptop được tick, Tablet thì không.
---hint---
- `Locator row = page.locator(productRow(name))`, rồi `row.locator("input").check()`.
- `Double.parseDouble(price.replace("$", "").trim())`.
:::

## Bộ 3 · API với server giả (Bai3Api) {#on-tap-bai-tap-s4}

`main` tự dựng một Pet API trên `localhost` (dùng `HttpServer` có sẵn của JDK), cùng kiểu sandbox M4. Bạn chỉ viết phía client, dùng `APIRequestContext` đã có `baseURL`.

| Yêu cầu | Kết quả |
|---|---|
| `GET /pets?status=available` | 200 `{"data":[...]}` |
| `GET /pets/2` | 200 `{"data":{"id":2,"name":"Max",...}}` |
| `GET /pets/999` | 404 `{"error":{"code":"PET_NOT_FOUND"}}` |
| `POST /pets` có header `X-Api-Key: qa-key` | 201, thiếu key thì 401, thiếu `name` thì 400 |

:::exercise ontap-b3-1 | 1 đến 4. GET: status, đọc field, query param, mã lỗi | easy
- `statusOf("/pets/1")` → `200`
- `petName(2)` → `"Max"`
- `namesByStatus("available")` → `[Buddy, Tweety]`
- `errorCodeOf(999)` → `"PET_NOT_FOUND"`
---hint---
- `api.get(path).status()`.
- `MAPPER.readTree(res.text()).path("data").path("name").asText()`.
- `RequestOptions.create().setQueryParam("status", status)`, không tự nối `?status=`.
:::

:::exercise ontap-b3-2 | 5 và 6. POST có header, test âm | medium
- `createPet("Kitty", "available")` → `4`; tên rỗng thì status khác 201, ném `IllegalStateException`.
- `postWithoutKey("Ghost")` → `401`.
---hint---
- `RequestOptions.create().setHeader("X-Api-Key", API_KEY).setData(body)`; `body` là `Map`, Playwright tự đổi sang JSON.
- `if (res.status() != 201) throw new IllegalStateException("Expected 201 but got " + res.status());`
:::

:::exercise ontap-b3-3 | 7 và 8. Chuỗi bước và đếm theo status | medium
- `createThenRead("Nemo")` → `"Nemo"` (tạo xong GET lại theo id mới)
- `countByStatus()` → `{available=2, sold=1}`
---hint---
- Gọi lại hàm bài 5 và bài 2.
- `counts.merge(status, 1, Integer::sum)`.
:::

## Bộ 4 · Trang M3 thật (Bai4TrangM3) {#on-tap-bai-tap-s5}

Chạy trên `https://testautomationpractice.blogspot.com/`, trang Coach dùng ở M3. Làm sau cùng vì cần mạng và chạy lâu nhất. Muốn xem trình duyệt chạy thì đổi `HEADLESS` thành `false`.

:::exercise ontap-b4-1 | 1 đến 3. Mở trang, điền form, dropdown | easy
- `openAndGetTitle()` → `"Automation Testing Practice"`
- `fillForm("Hai Tran", "0901234567", "HCM", "Sunday")` → `"Hai Tran"`, đã chọn Female và tick Sunday
- `selectCountry("japan")` → `"japan"`
---hint---
- Chọn ngày theo chữ label, không dùng id: `//label[normalize-space()='%s']/preceding-sibling::input[1]`.
:::

:::exercise ontap-b4-2 | 4. totalPriceOf - BookTable + cộng dồn | medium
`totalPriceOf("Mukesh")` → `3500`; `totalPriceOf("Amit")` → `1300`.
---hint---
- Cột Price nằm sau cột Author 2 ô: `.../td[normalize-space()='Mukesh']/following-sibling::td[2]`.
:::

:::exercise ontap-b4-3 | 5 và 6. Dialog và kéo thả | medium
- `cancelConfirm()` → `"You pressed Cancel!"`
- `dragAndDrop()` → `"Dropped!"`
---hint---
- `page.onceDialog(d -> d.dismiss())` phải đặt **trước** `click()`.
- `assertThat(page.locator("#droppable")).hasText("Dropped!")` tự chờ, không cần sleep.
:::

:::exercise ontap-b4-4 | 7 và 8. Bảng phân trang và tab mới | hard
- `allProductNames()` → 20 tên, tên đầu là `"Smartphone"`
- `newTabUrl()` → url bắt đầu bằng `http`, tab con đã đóng
---hint---
- `for (Locator link : page.locator("#pagination li a").all()) { link.click(); ... }`.
- `Page child = page.waitForPopup(() -> nút.click()); child.waitForLoadState();`.
:::
