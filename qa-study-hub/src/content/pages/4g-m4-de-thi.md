---
group: m4
id: m4-de-thi
title: M4 · Đề thi tổng kết (15 câu / 45 phút)
icon: pi pi-stopwatch
summary: 23 câu của đề tổng kết M4 (lần 1 và câu mới ở lần 2), đáp án ngắn viết theo barem C1/C2/C3 của Coach, kèm cách gõ tay nhanh. Lần 1 được 46%, lần 2 được 34%, chủ yếu vì bỏ trống câu và gõ sai.
---

Đề tổng kết **15 câu, 45 phút**, tức khoảng 3 phút một câu, **không paste, không thoát trang**. Code trong đề là **ảnh tĩnh**: không cuộn, không zoom, không copy được, có câu bị cắt giữa chừng. Mọi thứ phải gõ tay. Mỗi câu 10 điểm, chấm theo **3 tiêu chí C1, C2, C3** (3 hoặc 4 điểm mỗi tiêu chí). Cần **từ 80%** tổng điểm, mỗi chủ đề từ 60%, chủ đề P0 từ 70%.

## Bài học từ lần thi 1 (46%) {#m4-de-thi-s1}

| Mất điểm vì | Điểm mất | Cách tránh |
|---|---|---|
| Bỏ trống Q12 đến Q15 | 40 | Mỗi câu tối đa 3 phút, hết giờ thì sang câu khác. Viết 1 dòng vẫn hơn để trống |
| Sót ý mà đề có hỏi (Q2, Q3, Q8, Q9, Q10) | khoảng 25 | Trước khi gõ, đếm các ý đề hỏi. Mỗi ý trả lời 1 dòng |
| Gõ sai: `collectionVaribles`, `setBaseuRL`, `APIresponse`, `ress`, thiếu `;` | khoảng 10 | Tên biến 1 đến 2 chữ cái (`c`, `r`, `t`). Gõ lại khung code mỗi ngày đến khi thuộc |
| Q11 hết giờ, mới gõ 2 dòng | 10 | Câu code dài làm cuối. Gõ khung `try/finally` trước, các bước sau tính sau |

## Lần 2 (34%): vì sao chép đáp án mà vẫn sai {#m4-de-thi-s5}

Lần 2 được 51/150. Đề **giữ lại 8 câu** của lần 1 và **thay 7 câu mới**. Riêng 8 câu cũ, lẽ ra được 80 điểm nhưng chỉ được 33. Điểm mất chia ra như sau:

| Nguyên nhân | Câu | Điểm mất |
|---|---|---|
| Bỏ trống, mà 3 câu đã có sẵn đáp án ở trang này | Q10, Q11, Q15 (đã có), Q12, Q13, Q14 (câu mới) | 60 |
| Câu mới chưa có đáp án, trả lời thiếu ý | Q5, Q6, Q9 | 20 |
| Trang này chỉ ghi chung chung, không có dòng output chính xác | Q1 (`StatusTriage`) | 4 |
| Chép đáp án nhưng gõ sai hoặc bỏ dòng | Q3: `x.stable` thay `x.state`, đặt sai `)` ở `responseTime`, `cli, junit` có dấu cách, **bỏ dòng "Newman exits non-zero"** | 8 |
| Gõ sai chính tả | Q2, Q4, Q7, Q8 (`2091`, `asertThat`, `questContext`, `setBaseUrl`, `watiForResponse`, `.equal`) | 6 |

Rút ra 3 điều:

1. **Đáp án đúng nhưng câu bị bỏ trống thì vẫn 0 điểm.** Lỗi lớn nhất vẫn là hết giờ. Làm câu ngắn và câu đã thuộc trước, câu Write Snippet dài để sau cùng.
2. **Mỗi dòng trong đáp án là một tiêu chí chấm.** Q3 bỏ dòng "Newman exits non-zero" nên mất 3 điểm. Q5 viết "add the JSON header" mà không viết lệnh, nên mất 3 điểm.
3. **Predict Output phải ghi đúng dòng in ra**, không mô tả định dạng. Q1 chỉ viết "code=LABEL per code" nên mất 4 điểm.

Bảng ứng câu giữa lần 2 và lần 1 (đáp án nằm ở mục tương ứng bên dưới):

| Lần 2 | Câu | Đáp án ở |
|---|---|---|
| Q1 | `StatusTriage` | Q15 |
| Q2 | given/when/then | Q3 |
| Q3 | Postman danh sách đơn + Newman | Q13 |
| Q4 | Test lai API + UI | Q8 |
| Q5 | cURL bị 415 | **N1** (mới) |
| Q6 | Ma trận test lỗi POST pets | **N2** (mới) |
| Q7 | `createTicketViaApi` | Q5 |
| Q8 | `waitForResponse` bị flaky | **N3** (mới) |
| Q9 | REST, SOAP, GraphQL, WebSocket, gRPC | **N4** (mới) |
| Q10 | Dựng query string sai | Q7 |
| Q11 | Postman chaining hỏng | Q1 |
| Q12 | `ChainedLifecycleTrace` | **N5** (mới) |
| Q13 | `PaginationProbe` | **N6** (mới) |
| Q14 | `bookingRoundTrip` | **N7** (mới) |
| Q15 | `InvoiceSpecs` (spec builder) | Q4 |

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

### Q1 (API-EXAM-08). Postman chaining hỏng (Spot the Bug) · lần 1: 9/10 · lần 2 (Q11): để trống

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

### Q3 (API-EXAM-19). given/when/then và spec dùng lại (Theory) · lần 1: 6/10 · lần 2 (Q2): 9/10

Lần 1 **thiếu dòng về spec builder (4 điểm)**.

```text
given(): request setup - base URI, auth, headers, path/query params, body.
when(): the HTTP call - get("/users/{id}").
then(): assertions - status, headers, body matchers.
extract().path("email"): returns the email value (String) so the next step can use it.
Reuse: build host+auth once with RequestSpecBuilder and status 200 once with ResponseSpecBuilder,
  then every check is given().spec(req)...then().spec(res). A change is made in one place, not 20.
```

### Q4 (API-EXAM-20). RequestSpecBuilder và ResponseSpecBuilder (Write Snippet) · lần 1: 8/10 · lần 2 (Q15): để trống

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

### Q5 (API-EXAM-13). `createTicketViaApi` với Playwright (Write Snippet) · lần 1: 8/10 · lần 2 (Q7): 8/10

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

### Q7 (API-EXAM-05). Dựng query string sai (Spot the Bug) · lần 1: 9/10 · lần 2 (Q10): để trống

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

### Q8 (API-EXAM-16). Test lai: seed bằng API, kiểm bằng UI (Theory) · lần 1: 7/10 · lần 2 (Q4): 8/10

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

### Q13. Script Postman cho danh sách đơn + Newman (Write Snippet) · lần 1: để trống · lần 2: 2/10

Lần 2 chép đáp án này nhưng sai 4 chỗ:
- `x.stable` thay `x.state`, mất 4 điểm. Người chấm coi đây là sai tên trường chứ không phải lỗi gõ.
- `pm.expect(pm.response.responseTime.to.be.below(800))` đặt sai `)`. Đúng: `pm.expect(pm.response.responseTime).to.be.below(800)`.
- `-r cli, junit` có dấu cách. Đúng: `-r cli,junit`.
- **Bỏ dòng "Newman exits non-zero"**, mất 3 điểm. Dòng này nằm trong barem.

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

### Q15. `StatusTriage` gán nhãn cho status code (Predict Output) · lần 1: để trống · lần 2 (Q1): 6/10

Lần 2 gặp lại câu này (Q1, được 6/10). **Mất 4 điểm vì chỉ mô tả định dạng mà không ghi dòng in ra.** Barem lần 2 cho đúng dòng output:

```text
201=OK|204=OK_NO_BODY|401=FIX_AUTHN|403=FIX_AUTHZ|415=CLIENT_BUG|429=RETRY_LATER|503=SERVER_BUG|302=UNEXPECTED
Order matters: 401, 403, 429 must be checked BEFORE the generic 4xx range,
  otherwise they fall into the general client-error label and lose their meaning.
Families: 2xx success, 3xx redirect, 4xx client error, 5xx server error.
429 = too many requests: wait for the Retry-After header, then retry.
```

Ảnh đề lần 2 (API-EXAM-06) bị cắt sau dòng 16: thấy được nhãn 2xx, 401, 403, 429 và 4xx còn lại, nhưng **không thấy** nhánh 5xx, 302 và `main`. Dòng output ở trên (gồm `503=SERVER_BUG`, `302=UNEXPECTED`, dấu `|`, thứ tự code) lấy từ barem, chưa đối chiếu được với ảnh.

## Câu mới ở lần 2 (N1 đến N7) {#m4-de-thi-s6}

Trang kết quả không hiện ảnh code của đề, nên đáp án dưới đây viết theo câu hỏi và barem. Chỗ nào phụ thuộc vào code trong ảnh thì có ghi **giả định**. Khi thi, viết giả định ở dòng đầu.

### N1 (lần 2 Q5). cURL trả 415 (Theory) · lần 2: 7/10

Lần 2 **mất 3 điểm vì chỉ viết "add the JSON header" mà không viết lệnh**. Barem yêu cầu viết lệnh đã sửa.

```text
C1 Cause: -d sends Content-Type: application/x-www-form-urlencoded by default.
   The endpoint expects JSON, so it answers 415 Unsupported Media Type. Client mistake, not a server bug.
C2 Fixed command (same URL, key and body as in the image, only the Content-Type header is added):
   curl -i -v -X POST https://staging.shop.example.test/api/v2/orders -H "X-Api-Key: qa-staging-key" -H "Content-Type: application/json" -d '{"sku": "LAMP-01", "quantity": 2}'
C3 -i prints the status line + response headers. -v prints the request headers actually sent
   (proves the Content-Type), so the bug report is reproducible. Mask X-Api-Key/tokens before pasting.
```

URL, key và body trong lệnh đã đối chiếu với ảnh đề (API-EXAM-10): `.../api/v2/orders`, `qa-staging-key`, `{"sku": "LAMP-01", "quantity": 2}`. Chỉ thêm `-H "Content-Type: application/json"`.

### N2 (lần 2 Q6). Ma trận test lỗi cho `POST /pets` (Theory) · lần 2: 3/10

Lần 2 mất 6 điểm vì 2 ý: **429 không nói `Retry-After`**, và danh sách 5 kiểm tra **thiếu "no side effect"**.

```text
400 broken JSON {"name": }                  401 no Authorization header
403 DELETE /pets/{id} with a learner token. POST accepts learner tokens by design (any user may create),
    so the role check (403) is tested on DELETE, which needs a sandbox-admin- token.
409 same id twice ("id": 101)              413 body far over the size limit (e.g. 2 MB name)
415 Content-Type: text/plain               422 valid JSON but missing required "name"
429 X-Simulate-Rate-Limit: true -> 429 + Retry-After header; client waits that long, then retries
Every error response must pass 5 checks:
  1 exact status  2 JSON Content-Type  3 schema error.code + error.message
  4 no sensitive data (no stack trace, token, SQL)  5 no side effect (GET shows no pet created/changed)
```

### N3 (lần 2 Q8). `waitForResponse` bị flaky (Spot the Bug) · lần 2: 8/10

Logic lần 2 đúng hết, mất 2 điểm vì gõ sai `watiForResponse`, `.equal`, `/orrders`, thiếu `#`.

```text
L4-5: click runs BEFORE waitForResponse, so the reply can arrive before the wait starts -> timeout.
      Put the click inside the callback of waitForResponse.
L6: ".*/orders.*" also matches the GET /orders refresh (200). Match POST + exact path.
```

```java
page.locator("#couponCode").fill("WINTER10");
Response r = page.waitForResponse(
  x -> x.url().endsWith("/orders") && x.request().method().equals("POST"),
  () -> page.locator("#placeOrderBtn").click());
Assert.assertEquals(r.status(), 201);
```

### N4 (lần 2 Q9). 5 kiểu API (Theory) · lần 2: 0/10

Lần 2 bị cắt giữa chừng ở chữ "B = SOAP: one", nên 0 điểm. Câu Theory này ngắn, nên làm sớm.

```text
A = REST: resource URL (/books/{isbn}), HTTP verbs, JSON. Test: status code + JSON schema.
B = SOAP: one POST endpoint, XML Envelope/Body, contract in WSDL. Test: errors come as <soap:Fault>, validate XML against WSDL/XSD.
C = GraphQL: single /graphql endpoint, POST query, client picks fields.
    Test: errors arrive with HTTP 200, so assert the "errors" array is absent, not only the status.
WebSocket: HTTP Upgrade (101), then one long full-duplex connection, messages both ways (JSON/text).
    Test: connect, send, wait for pushed messages with a timeout; no status code per message.
gRPC: HTTP/2 + binary Protobuf generated from a .proto contract.
    Test: need generated stubs or grpcurl, check gRPC status codes (e.g. NOT_FOUND), not HTTP codes.
```

### N5 (lần 2 Q12). `ChainedLifecycleTrace` (Predict Output) · lần 2: để trống

Barem cho đúng dòng in ra:

```text
201 422 200 403 401 204 404 404
```

Giả định thứ tự lệnh trong ảnh, suy từ dòng trên: tạo pet (id 106), tạo thiếu dữ liệu, đọc lại, xoá bằng learner token, xoá không có token, xoá bằng admin, xoá lại bằng admin, đọc lại.

```text
201 create id 106. 422 invalid body. 200 read 106.
403 learner token: authenticated but not allowed to delete. 401 no/invalid token.
401 vs 403: authentication (who are you) is checked BEFORE authorization (may you), so a missing token
  gives 401 even on an admin-only route; a valid learner token gets past it and gets 403.
204 admin delete works. 404 second admin DELETE: the pet is already gone, nothing to delete.
404 final GET proves the chained lifecycle really removed it (create -> read -> delete -> read 404).
```

### N6 (lần 2 Q13). `PaginationProbe` (Predict Output) · lần 2: để trống

Barem: có 12 pet, phải ra `items=2` ở trang 3 và `items=0` ở trang 4. Như vậy `limit=5` và `totalPages = ceil(12/5) = 3`.

Giả định 5 lệnh gọi và định dạng dòng in (ảnh đề chưa có):

```text
Assume probes: (page 1, limit 5) (page 3, limit 5) (page 4, limit 5) (page 0, limit 5) (page 1, limit 51)
page=1 limit=5 -> 200 items=5 totalPages=3
page=3 limit=5 -> 200 items=2 totalPages=3
page=4 limit=5 -> 200 items=0 totalPages=3
page=0 limit=5 -> 400 page must be >= 1
page=1 limit=51 -> 400 limit must be 1..50
totalPages = ceil(12/5) = 3 (integer: (12 + 5 - 1) / 5). Page 3 holds the last 12 - 10 = 2 pets.
Page past the end is not an error in this model: it is a valid page number, the slice is just empty -> items=0.
Negative/boundary tests: page 0, limit 51 (and 0), last partial page 3, page past the end 4.
Boundary values: limit 1, 50 (valid) and 0, 51 (invalid); page 1 (valid) and 0 (invalid).
```

### N7 (lần 2 Q14). `bookingRoundTrip` (Write Snippet) · lần 2: để trống

Giả định tên hàm của `BookingApiClient` (đọc lại trong ảnh đề): `book(guest)`, `get(id)`, `patchNights(id, n)`, `cancel(id)`, cùng trả về `APIResponse`. Method khai báo `throws Exception` vì `readTree` ném lỗi checked.

```java
ObjectMapper m = new ObjectMapper();
String guest = "guest-" + UUID.randomUUID();
Long id = null;
boolean cancelled = false;
try {
  APIResponse b = api.book(guest);
  Assert.assertEquals(b.status(), 201);
  id = m.readTree(b.text()).get("bookingId").asLong();

  APIResponse g = api.get(id);
  Assert.assertEquals(g.status(), 200);
  Assert.assertEquals(m.readTree(g.text()).get("guest").asText(), guest);

  APIResponse p = api.patchNights(id, 3);
  Assert.assertEquals(p.status(), 200);
  Assert.assertEquals(m.readTree(p.text()).get("nights").asInt(), 3);

  Assert.assertEquals(api.cancel(id).status(), 204);
  cancelled = true;
  Assert.assertEquals(api.get(id).status(), 404);
} finally {
  if (id != null && !cancelled) api.cancel(id);
}
```

Chạy thử từng nhánh:

| Tình huống | `id` | `cancelled` | `finally` làm gì |
|---|---|---|---|
| Đặt phòng lỗi (không ra 201) | `null` | `false` | Không xoá, vì chưa có booking |
| PATCH lỗi | `105` | `false` | Gọi `cancel(105)` để dọn |
| Chạy hết, đúng hết | `105` | `true` | Không xoá lần 2, vì đã huỷ rồi |

## Câu bị cắt đề hoặc chưa có ảnh {#m4-de-thi-s3}

| Câu | Vấn đề | Khi thi lại |
|---|---|---|
| Q10 (API-EXAM-03) | Ảnh dừng ở dòng 16, không thấy dữ liệu `profileU42` và lệnh in | Ghi giả định ở dòng đầu, viết đủ 4 nhãn và giải thích |
| Q9 (API-EXAM-27) | Ảnh dừng ở dòng 16, không thấy dòng log response | Nêu đủ 3 secret theo barem (header, request body, response body) |
| Q14 | Lần 1 bỏ trống, chưa chụp đề | Chụp lại ảnh đề để bổ sung output chính xác |
| N5, N6, N7 | Trang kết quả không có ảnh code, đáp án dựa vào giả định | Chép các lệnh gọi, tên hàm client, định dạng dòng in từ ảnh đề rồi áp khung đáp án |
