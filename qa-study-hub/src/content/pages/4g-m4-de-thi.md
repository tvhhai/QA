---
group: m4
id: m4-de-thi
title: M4 · Đề thi tổng kết (15 câu / 45 phút)
icon: pi pi-stopwatch
summary: Cả 15 câu của đề tổng kết M4, đáp án ngắn viết theo barem C1/C2/C3 của Coach, kèm cách gõ tay nhanh. Lần 1 được 46% (69/150) vì bỏ trống 4 câu, sót ý và gõ sai.
---

Đề tổng kết **15 câu, 45 phút**, tức khoảng 3 phút một câu, **không paste, không thoát trang**. Code trong đề là **ảnh tĩnh**: không cuộn, không zoom, không copy được, có câu bị cắt giữa chừng. Mọi thứ phải gõ tay. Mỗi câu 10 điểm, chấm theo **3 tiêu chí C1, C2, C3** (3 hoặc 4 điểm mỗi tiêu chí). Cần **từ 80%** tổng điểm, mỗi chủ đề từ 60%, chủ đề P0 từ 70%.

## Bài học từ lần thi 1 (46%) {#m4-de-thi-s1}

| Mất điểm vì | Điểm mất | Cách tránh |
|---|---|---|
| Bỏ trống Q12 đến Q15 | 40 | Mỗi câu tối đa 3 phút, hết giờ thì sang câu khác. Viết 1 dòng vẫn hơn để trống |
| Sót ý mà đề có hỏi (Q2, Q3, Q8, Q9, Q10) | khoảng 25 | Trước khi gõ, đếm các ý đề hỏi. Mỗi ý trả lời 1 dòng |
| Gõ sai: `collectionVaribles`, `setBaseuRL`, `APIresponse`, `ress`, thiếu `;` | khoảng 10 | Tên biến 1 đến 2 chữ cái (`c`, `r`, `t`). Gõ lại khung code mỗi ngày đến khi thuộc |
| Q11 hết giờ, mới gõ 2 dòng | 10 | Câu code dài làm cuối. Gõ khung `try/finally` trước, các bước sau tính sau |

:::tip Đọc đề tìm barem
Câu hỏi thường liệt kê sẵn các ý: "(1)... (2)... (3)..." hoặc "explain X, Y **and** why Z". Mỗi ý gần như là một tiêu chí chấm. Ý "why" thường đáng 4 điểm và cũng là ý hay bị quên nhất (Q2, Q10).
:::

## Gõ tay cho nhanh {#m4-de-thi-s4}

Code trong đề là ảnh nên không chép ra được, phải gõ tay hết. Có 5 cách bớt việc gõ:

1. **Spot the Bug: không bao giờ gõ lại code của đề.** Chỉ dẫn số dòng trong ảnh (`L06`) và viết dòng đã sửa. Mỗi lỗi một dòng theo mẫu `L06: lỗi -> sửa`, sau đó là vài dòng code đúng. Q1 và Q7 làm theo cách này vẫn được 9/10.
2. **Write Snippet: bỏ phần đề đã cho**. Không cần import, khai báo class hay comment. Chỉ viết thân hàm.
3. **Thuộc 3 khung code, vì đề nào cũng xoay quanh chúng:**
   - Playwright API: `newContext(setBaseURL)`, `try { post/get; if (status != 200) throw ...; return ... } finally { dispose(); }`. Dùng cho Q5, Q11.
   - REST Assured: `given().spec(..).when().get(..).then().spec(..)` và `new RequestSpecBuilder()...build();`. Dùng cho Q3, Q4.
   - Postman: `pm.test("x", () => pm.expect(...).to.eql(...));`. Dùng cho Q1, Q13.
4. **Predict Output: không chép code.** Chỉ viết các dòng output và 2 đến 3 dòng giải thích.
5. Mỗi sáng gõ lại 3 khung này trong file `Bai3Api` (trang **Ôn tập · Bộ bài tập**) cho tới khi gõ không sai chữ nào.

## Đáp án theo barem {#m4-de-thi-s2}

Thứ tự Q1 đến Q15 theo đúng báo cáo thi lần 1. Mã `API-EXAM-xx` ghi trong ngoặc để đối chiếu.

### Q1 (API-EXAM-08). Postman chaining hỏng (Spot the Bug) · lần 1: 9/10

- **C1**: sửa 200 thành 201.
- **C2**: đặt đúng tên biến `orderRef` (phân biệt hoa thường).
- **C3**: `return code === 200` không làm test fail, phải dùng `pm.expect`.

```js
// L03: POST create returns 201, not 200
pm.test("placed", () => pm.expect(pm.response.code).to.eql(201));
// L06: name must match {{orderRef}} (case-sensitive)
pm.collectionVariables.set("orderRef", pm.response.json().reference);
// L10: returning false never fails pm.test, use pm.expect
pm.test("readable", () => pm.expect(pm.response.code).to.eql(200));
```

### Q2 (API-EXAM-25). Phân lớp client thay "God Test" (Theory) · lần 1: 5/10

Lần 1 viết danh sách Owns/Avoids quá dài và **thiếu ý "why raw reply" đáng 4 điểm**.

```text
BaseApiClient: transport only - context lifecycle, base URL, auth headers, JSON, logging, dispose. No endpoint paths.
ShipmentApiClient: endpoint methods issueKey(), cancel(id) - paths, payloads, parse JSON with Jackson
  (not split()). They return the raw APIResponse and never assert.
Thin TestNG class: test data, scenario and ALL assertions. No URLs, no raw HTTP.
Why raw reply: the same cancel() must give 200 for the owner and 403 for another user.
  An assert inside the client would break the negative test. The expected result belongs to the test.
```

### Q3 (API-EXAM-19). given/when/then và spec dùng lại (Theory) · lần 1: 6/10

Lần 1 **thiếu dòng về spec builder (4 điểm)**.

```text
given(): request setup - base URI, auth, headers, path/query params, body.
when(): the HTTP call - get("/users/{id}").
then(): assertions - status, headers, body matchers.
extract().path("email"): returns the email value (String) so the next step can use it.
Reuse: build host+auth once with RequestSpecBuilder and status 200 once with ResponseSpecBuilder,
  then every check is given().spec(req)...then().spec(res). A change is made in one place, not 20.
```

### Q4 (API-EXAM-20). RequestSpecBuilder và ResponseSpecBuilder (Write Snippet) · lần 1: 8/10

Lần 1 sai `setBaseUri(billingRequest)`, sai tên `expectStatus` và thiếu `;`.

```java
return new RequestSpecBuilder().setBaseUri(billingHost).setBasePath("/api/v2")
  .addHeader("X-Api-Key", apiKey).setAccept(ContentType.JSON).build();

return new ResponseSpecBuilder().expectStatusCode(expectedStatus)
  .expectContentType(ContentType.JSON)
  .expectBody("error.code", notNullValue())
  .expectBody("error.message", notNullValue()).build();

given().spec(billingRequest(billingHost, apiKey)).pathParam("invoiceId", "abc")
  .when().get("/invoices/{invoiceId}")
  .then().spec(errorContract(400));
```

### Q5 (API-EXAM-13). `createTicketViaApi` với Playwright (Write Snippet) · lần 1: 8/10

Lần 1 gõ sai `setBaseuRL`, `APIresponse`, `ress`. Đúng là `setBaseURL`, `APIResponse`.

```java
APIRequestContext r = playwright.request().newContext(
  new APIRequest.NewContextOptions().setBaseURL(baseUrl));
try {
  APIResponse res = r.post("/api/tickets", RequestOptions.create().setData(payload));
  if (!res.ok()) throw new IllegalStateException("create failed " + res.status());
  return res.text();
} finally {
  r.dispose();
}
```

### Q6 (API-EXAM-11). Phân loại test theo taxonomy (Theory) · lần 1: 9/10

Phần giải thích lần 1 dài 3 câu. Một câu là đủ điểm.

```text
T1 functional/positive. T2 negative + boundary/validation. T3 AuthZ (role permission).
T4 contract/schema. T5 stateful chained workflow. T6 non-functional (rate limit 429).
Positive-only gives false confidence: it never tests invalid input, permissions, schema drift,
  state changes or limits - where real bugs live - so all green while the API is still broken.
```

### Q7 (API-EXAM-05). Dựng query string sai (Spot the Bug) · lần 1: 9/10

Lần 1 thiếu một dấu `+` và viết tắt `...` ở dòng page.

```text
L09: status is in the path ("/pets/" + status) -> 404. It must be a query param on /pets.
L11: second "?" must be "&", so page is not ignored.
L10: category is not URL-encoded, "Dogs & Cats" is split at "&".
```

```java
return baseUrl + "/pets?status=" + URLEncoder.encode(status, StandardCharsets.UTF_8)
  + "&category=" + URLEncoder.encode(category, StandardCharsets.UTF_8)
  + "&page=" + pageNumber;
```

### Q8 (API-EXAM-16). Test lai: seed bằng API, kiểm bằng UI (Theory) · lần 1: 7/10

Lần 1 **thiếu "tên unique + kiểm 201"**, viết sai `waitingForResponse` và không ghi dạng (predicate, callback).

```text
C1 Seed with context.request(): it shares the browser's session cookie.
   playwright.request().newContext() is isolated (no cookie), so it would need manual auth.
C2 POST the pet with name "pet-" + runId, assert 201, keep the id. Then:
   page.waitForResponse(r -> r.url().contains("/pets") && r.ok(), () -> page.navigate("/adoption"));
   assertThat(page.getByText(name)).isVisible();
C3 Cleanup: DELETE /pets/{id} in finally (or @AfterMethod), so it runs even if the UI assert fails.
```

### Q9 (API-EXAM-27). Log làm lộ token, mật khẩu (Spot the Bug) · lần 1: 5/10

Lần 1 chỉ xoá header và body khỏi log. **Barem cần che bằng `***` theo tên khoá, không phân biệt hoa thường, và chỉ in body khi lỗi.**

```text
1. defaultHeaders printed -> "Authorization: Bearer <token>" leaks.
2. request body printed -> the password of auth/token leaks.
3. response body printed -> the returned access_token leaks.
```

```java
static String mask(String key, String value) {
  return key.toLowerCase().matches(".*(authorization|token|password|secret|cookie).*") ? "***" : value;
}
// log: method + path + masked headers; after the call: status + path
System.out.println(">>> " + method + " " + path);
APIResponse r = labApi.fetch(path, options);
System.out.println("<<< " + r.status() + " " + path);
if (!r.ok()) System.out.println(maskJson(r.text())); // body only on failure, keys masked with ***
return r;
```

### Q10 (API-EXAM-03). PUT thay toàn bộ vs PATCH cập nhật một phần (Predict Output) · lần 1: 3/10

:::warn Ảnh đề bị cắt ở dòng 16
Ảnh chỉ hiện tới `profileU42 = new LinkedHashMap<>()`, không thấy dữ liệu ban đầu và các lệnh in. Ảnh không cuộn hay zoom được. Barem cho biết 4 dòng in ra có nhãn **`MERGED`, `REPLACED`, `REPEAT_SAME`, `TEAM_LOST`** và chấm cả **thứ tự khoá trong MERGED**.

Khi đề bị cắt, ghi rõ giả định ở dòng đầu (ví dụ `Assume U-42 = {name=Linh, team=QA, role=viewer}`), rồi viết output theo giả định đó. Người chấm thấy logic đúng sẽ cho điểm, phần giải thích C2 và C3 (6 điểm) không phụ thuộc vào dữ liệu.
:::

Hai hàm trong đề:
- `replaceWhole` trả `new LinkedHashMap<>(incoming)`, tức chỉ còn `{role=auditor}`.
- `mergeFields` chép `current` rồi `putAll(incoming)`.

Với `LinkedHashMap`, `put` vào một khoá đã có thì **chỉ đổi giá trị, khoá vẫn ở vị trí cũ**.

Ví dụ profile ban đầu là `{name=Linh, team=QA, role=viewer}`:

```text
Assume U-42 = {name=Linh, team=QA, role=viewer} (image cut at line 16)
MERGED: {name=Linh, team=QA, role=auditor}
REPLACED: {role=auditor}
REPEAT_SAME: true
TEAM_LOST: true
```

- `MERGED`: role vẫn đứng cuối như ban đầu, chỉ đổi giá trị.
- `REPEAT_SAME`: chạy PATCH lần 2 với cùng body thì kết quả bằng lần 1.
- `TEAM_LOST`: sau PUT không còn khoá `team`.

```text
PUT replaces the whole resource: fields missing from a partial body (name, team) are deleted.
That is why many APIs reject a partial PUT with 400/422. Send the full body with PUT, or use PATCH.
PATCH with the same body twice gives the same map (idempotent here), so REPEAT_SAME is true.
```

### Q11 (API-EXAM-17). OAuth, gọi Bearer và parse BigDecimal (Write Snippet) · lần 1: 0/10

Lần 1 hết giờ. Gõ khung `try/finally` trước, rồi điền từng bước.

```java
APIRequestContext c = playwright.request().newContext(
  new APIRequest.NewContextOptions().setBaseURL(billingRoot));
try {
  APIResponse t = c.post("oauth/token", RequestOptions.create().setForm(FormData.create()
    .set("grant_type", "client_credentials").set("client_id", "qa-runner")
    .set("client_secret", clientSecret)));
  if (t.status() != 200) throw new IllegalStateException("token " + t.status());
  String tk = new ObjectMapper().readTree(t.text()).get("access_token").asText();

  APIResponse r = c.get("invoices/" + invoiceId, RequestOptions.create()
    .setHeader("Authorization", "Bearer " + tk).setQueryParam("currency", "EUR"));
  if (r.status() != 200) throw new IllegalStateException("invoice " + r.status());
  return new ObjectMapper().readTree(r.text()).get("amountDue").decimalValue();
} finally {
  c.dispose();
}
```

`billingRoot` kết thúc bằng `/`, nên đường dẫn phải **không có `/` ở đầu** (`oauth/token`). Có `/` ở đầu thì đường dẫn ghi đè mất phần `/api/v2/`.

### Q12. Gán status code cho 8 sự cố (Theory) · lần 1: để trống

Đáp án lấy theo barem:

```text
a 415  b 403  c 401  d 409  e 422  f 400  g 405  h 404
401 vs 403: 401 = not authenticated (missing/invalid token). 403 = logged in but no permission.
400 vs 422: 400 = malformed request (broken JSON, wrong type). 422 = valid JSON but fails business rules.
404 vs 405: 404 = resource does not exist. 405 = path exists but method not allowed (Allow header lists methods).
409: conflict with current state (duplicate / version clash). 415: wrong Content-Type.
```

### Q13. Script Postman cho danh sách đơn + Newman (Write Snippet) · lần 1: để trống

```js
const o = pm.response.json();
pm.test("200 fast", () => {
  pm.response.to.have.status(200);
  pm.expect(pm.response.responseTime).to.be.below(800);
});
pm.test("all open", () => {
  pm.expect(o).to.be.an("array").that.is.not.empty;
  o.forEach(x => pm.expect(x.state).to.eql("open"));
});
pm.test("total header", () => pm.response.to.have.header("X-Total-Count"));
pm.collectionVariables.set("firstOpenOrder", o[0].reference);
```

```text
newman run webshop.postman_collection.json -e staging.postman_environment.json -r cli,junit --reporter-junit-export results.xml
Newman exits non-zero when a test fails, so the nightly CI job turns red.
```

### Q14. `SafeHeaderLogger` vẫn lộ thông tin đăng nhập (Predict Output) · lần 1: để trống

Chưa có ảnh đề. Barem cho biết:
- **C1**: dòng `Proxy-Authorization` **không bị che**, vì `mask` dùng `equals("authorization")`.
- **C2**: Basic auth chỉ là Base64, giải mã ra `user:password` ngay.
- **C3**: sửa bằng `contains`/`endsWith` hoặc một danh sách từ khoá rộng hơn.

```text
Line with Proxy-Authorization: Basic ... still leaks: equals("authorization") only matches that exact name.
Basic credentials are Base64, not encryption - anyone can decode user:password.
```

```java
static String mask(String name, String value) {
  String n = name.toLowerCase();
  return n.contains("authorization") || n.contains("token") || n.contains("secret")
      || n.contains("cookie") || n.contains("password") ? "***" : value;
}
```

Bốn dòng in ra: đọc header trong đề. Header nhạy cảm in `***`, riêng `Proxy-Authorization` (code cũ) in nguyên giá trị.

### Q15. `StatusTriage` gán nhãn cho status code (Predict Output) · lần 1: để trống

Chưa có ảnh đề. Barem cho biết dòng in ra có **`302=UNEXPECTED`**.

```text
Output: one line "code=LABEL" per code in input order, e.g. ... 302=UNEXPECTED ...
Order matters: 401, 403, 429 must be checked BEFORE the generic 4xx range,
  otherwise they fall into the general client-error label and lose their meaning.
Families: 2xx success, 3xx redirect, 4xx client error, 5xx server error.
429 = too many requests: wait for the Retry-After header, then retry.
```

## Câu bị cắt đề hoặc chưa có ảnh {#m4-de-thi-s3}

| Câu | Vấn đề | Khi thi lại |
|---|---|---|
| Q10 (API-EXAM-03) | Ảnh dừng ở dòng 16, không thấy dữ liệu `profileU42` và lệnh in | Ghi giả định ở dòng đầu, viết đủ 4 nhãn và giải thích |
| Q9 (API-EXAM-27) | Ảnh dừng ở dòng 16, không thấy dòng log response | Nêu đủ 3 secret theo barem (header, request body, response body) |
| Q14, Q15 | Lần 1 bỏ trống, chưa chụp đề | Chụp lại ảnh đề để bổ sung output chính xác |
