---
group: m4
id: m4-de-thi
title: M4 · Đề thi tổng kết (15 câu / 45 phút)
icon: pi pi-stopwatch
summary: 11 câu đã gặp của đề tổng kết API testing + Java + Playwright (Postman, REST Assured, Playwright API, kiến trúc client). Mỗi câu có giải thích đề bằng tiếng Việt và đáp án tiếng Anh gọn để gõ tay. Câu API-EXAM-03 chưa có đủ đề (ảnh bị cắt).
---

Đề tổng kết **15 câu, 45 phút**, tức khoảng 3 phút một câu, **không paste, không thoát trang**. Mỗi câu 10 điểm. Trang này gom các câu đã gặp, sắp theo mã đề `API-EXAM-xx`. Phần "Đề" viết tiếng Việt để hiểu nhanh; khối đáp án là tiếng Anh, viết ngắn để kịp gõ tay.

## Chiến thuật 45 phút {#m4-de-thi-s1}

1. **Làm câu ngắn trước**: Short Answer, Spot the Bug, Predict Output. Câu Code Snippet dài để sau.
2. **Spot the Bug**: mỗi lỗi một dòng `line + lỗi + cách sửa`. Chỉ viết lại code đúng phần bị lỗi.
3. **Code Snippet**: bỏ import, bỏ comment, đặt tên biến 1 đến 2 chữ cái (`c`, `r`, `res`).
4. Mỗi câu tối đa 3 phút. Gõ dở vẫn có thể được điểm từng phần, đừng bỏ trống.
5. **Predict Output**: kéo hết khung code trước khi trả lời, đề hay bị cắt ở dòng cuối.

## Đáp án gọn từng câu {#m4-de-thi-s2}

### API-EXAM-03. PUT thay thế toàn bộ vs PATCH cập nhật một phần (Predict Output)

**Đề:** `replaceWhole` (PUT) và `mergeFields` (PATCH) cùng nhận body `{role=auditor}` cho profile U-42. Viết đúng 4 dòng in ra và nói điều này cho biết gì về việc gửi body thiếu với PUT.

Lưu ý: ảnh đề bị cắt sau dòng 16 (`profileU42 = new LinkedHashMap<>()`), chưa thấy dữ liệu ban đầu và các lệnh in, nên chưa có đáp án 4 dòng chắc chắn. Lấy ví dụ profile `{name=Linh, role=viewer}`:

```text
before: {name=Linh, role=viewer}
incoming: {role=auditor}
PUT: {role=auditor}
PATCH: {name=Linh, role=auditor}
```

```text
PUT replaces the whole resource: a partial body silently deletes the missing fields (name is lost).
Send the full body with PUT, or use PATCH for partial updates.
```

### API-EXAM-05. Dựng query string sai cho tìm pet (Spot the Bug)

**Đề:** `searchUrl("available", "Dogs & Cats", 2)` phải gọi `GET /pets` lọc theo status, category, page, nhưng server trả 404 và bỏ qua page. Tìm 3 lỗi khi dựng URL và viết lại method.

```text
1. L09: status is put in the path ("/pets/" + status) -> 404. It must be a query param on /pets.
2. L11: second param uses "?" instead of "&", so page is ignored.
3. L10: category is not URL-encoded: "Dogs & Cats" is split at "&".
```

```java
public String searchUrl(String status, String category, int pageNumber) {
  return baseUrl + "/pets"
    + "?status=" + URLEncoder.encode(status, StandardCharsets.UTF_8)
    + "&category=" + URLEncoder.encode(category, StandardCharsets.UTF_8)
    + "&page=" + pageNumber;
}
```

Kết quả: `.../pets?status=available&category=Dogs+%26+Cats&page=2`.

### API-EXAM-08. Postman chaining hỏng giữa đặt đơn và đọc đơn (Spot the Bug)

**Đề:** Request 1 đặt đơn thành công nhưng runner báo đỏ. Request 2 gọi `/orders/{{orderRef}}` bị 404 mà check vẫn xanh. Tìm 3 lỗi script và viết lại script sau response.

```text
1. L03: expects 200, but POST create returns 201 -> request 1 is red.
2. L06: sets "orderref" but URL uses {{orderRef}} (variable names are case-sensitive).
3. L10: "return code === 200" has no pm.expect, so the test always passes.
```

```js
// Request 1
pm.test("placed", () => pm.expect(pm.response.code).to.eql(201));
pm.collectionVariables.set("orderRef", pm.response.json().reference);
// Request 2
pm.test("readable", () => pm.expect(pm.response.code).to.eql(200));
```

### API-EXAM-11. Phân loại test case theo taxonomy API testing (Short Answer)

**Đề:** Phân loại 6 test case vào các nhóm (functional/positive, negative và boundary/validation, AuthN và AuthZ, contract/schema, stateful chained workflow, non-functional) và giải thích vì sao bộ test chỉ có nhóm đầu tạo ra tin tưởng sai.

| Test | Category |
|---|---|
| T1 POST /pets valid, 201 | Functional / positive |
| T2 name = "", 422 | Negative + boundary/validation |
| T3 learner 403, admin 204 | AuthZ (permission by role) |
| T4 every item matches the Pet schema | Contract / schema |
| T5 POST, GET, PATCH, DELETE, GET 404 | Stateful chained workflow |
| T6 rate limit, 429 + Retry-After | Non-functional |

```text
A positive-only suite says nothing about invalid input, wrong permissions, schema drift,
broken workflows or limits. The real bugs live there, so everything is green
while the API is still insecure and fragile (false confidence).
```

### API-EXAM-13. REST API với Playwright `APIRequestContext` (Code Snippet)

**Đề:** Viết `createTicketViaApi`: tạo context với base URL, POST `/api/tickets` kèm payload, ném `IllegalStateException` nếu `response.ok()` false, trả `response.text()`, luôn `dispose()` trong `finally`.

```java
public String createTicketViaApi(Playwright playwright, String baseUrl, Map<String, Object> payload) {
  APIRequestContext r = playwright.request().newContext(
    new APIRequest.NewContextOptions().setBaseURL(baseUrl));
  try {
    APIResponse res = r.post("/api/tickets", RequestOptions.create().setData(payload));
    if (!res.ok()) {
      throw new IllegalStateException("Create ticket failed: " + res.status());
    }
    return res.text();
  } finally {
    r.dispose();
  }
}
```

### API-EXAM-16. Test lai UI + API: seed bằng API, kiểm bằng trình duyệt (Short Answer)

**Đề:** Test UI cần pet có tên unique hiện trong trang adoption list. Thay vì tạo qua 6 màn hình UI (90 giây), tạo bằng API. Nêu: dùng context nào để seed và vì sao (`context.request()` hay `playwright.request().newContext()`), kiểm trên UI thế nào, đồng bộ với list call bằng `page.waitForResponse(...)` ra sao, dọn dẹp thế nào.

```text
1. Seed: context.request() - it shares the session cookie of the browser context.
   newContext() has no cookie, so it needs manual auth.
2. Verify: page.waitForResponse(...) around page.navigate, then assert the name is visible.
3. Cleanup: DELETE the pet in finally (or @AfterMethod).
```

Nếu cần code: đăng ký `waitForResponse` **trước** lúc `navigate` (trong callback) để không bỏ lỡ response.

```java
Response r = page.waitForResponse(x -> x.url().contains("/pets") && x.ok(),
  () -> page.navigate("/adoption"));
assertThat(page.getByText(name)).isVisible();
```

### API-EXAM-17. OAuth client-credentials, gọi Bearer và parse số thập phân (Code Snippet)

**Đề:** Viết `readAmountDue`: 1 context với base URL, POST form `oauth/token` lấy `access_token` (Jackson), GET `invoices/<id>?currency=EUR` kèm Bearer, mỗi bước phải HTTP 200, trả `amountDue` dạng `BigDecimal`, luôn release context.

```java
APIRequestContext c = playwright.request().newContext(
  new APIRequest.NewContextOptions().setBaseURL(billingRoot));
try {
  APIResponse t = c.post("oauth/token", RequestOptions.create().setForm(
    FormData.create().set("grant_type", "client_credentials")
      .set("client_id", "qa-runner").set("client_secret", clientSecret)));
  if (t.status() != 200) throw new IllegalStateException("token " + t.status());
  String tk = MAPPER.readTree(t.text()).get("access_token").asText();

  APIResponse r = c.get("invoices/" + invoiceId, RequestOptions.create()
    .setHeader("Authorization", "Bearer " + tk).setQueryParam("currency", "EUR"));
  if (r.status() != 200) throw new IllegalStateException("invoice " + r.status());
  return new BigDecimal(MAPPER.readTree(r.text()).get("amountDue").asText());
} finally {
  c.dispose();
}
```

`billingRoot` kết thúc bằng `/`, nên đường dẫn phải **tương đối, không có `/` ở đầu** (`oauth/token`, `invoices/...`). Có `/` đầu thì nó ghi đè `/api/v2/`.

### API-EXAM-19. REST Assured given/when/then và specification dùng lại (Short Answer)

**Đề:** Giải thích mỗi phần `given()`, `when()`, `then()` chứa gì, `extract().path("email")` trả gì, và `RequestSpecBuilder` / `ResponseSpecBuilder` bỏ lặp thế nào khi 20 test dùng chung host, auth, kỳ vọng.

```text
given(): request setup (baseUri, path/query params, headers, auth, body).
when():  the action (HTTP method + path).
then():  validations (status, headers, body matchers).
extract().path("email"): returns the value at that JSON path as a Java object (String).
```

```java
RequestSpecification rs = new RequestSpecBuilder()
  .setBaseUri("https://identity.example.test")
  .setAuth(oauth2(adminAccessToken)).build();
ResponseSpecification ps = new ResponseSpecBuilder().expectStatusCode(200).build();

String e = given().spec(rs).pathParam("userId", 42).queryParam("expand", "roles")
  .when().get("/users/{userId}")
  .then().spec(ps).body("roles", hasItem("auditor"))
  .extract().path("email");
```

Host và auth khai báo một lần, mỗi test chỉ thêm phần riêng.

### API-EXAM-20. `RequestSpecBuilder` và `ResponseSpecBuilder` cho error contract (Code Snippet)

**Đề:** Hoàn thành `InvoiceSpecs`: (1) `billingRequest` (host, base path `/api/v2`, header `X-Api-Key`, Accept JSON), (2) `errorContract(status)` (status, content type JSON, `error.code` và `error.message` không null), (3) `malformedInvoiceIdIsRejected` gọi `GET /invoices/{invoiceId}` với `abc` và chỉ kiểm qua `errorContract(400)`.

```java
public static RequestSpecification billingRequest(String billingHost, String apiKey) {
  return new RequestSpecBuilder()
    .setBaseUri(billingHost).setBasePath("/api/v2")
    .addHeader("X-Api-Key", apiKey).setAccept(ContentType.JSON).build();
}

public static ResponseSpecification errorContract(int expectedStatus) {
  return new ResponseSpecBuilder()
    .expectStatusCode(expectedStatus).expectContentType(ContentType.JSON)
    .expectBody("error.code", notNullValue())
    .expectBody("error.message", notNullValue()).build();
}

public void malformedInvoiceIdIsRejected(String billingHost, String apiKey) {
  given().spec(billingRequest(billingHost, apiKey)).pathParam("invoiceId", "abc")
  .when().get("/invoices/{invoiceId}")
  .then().spec(errorContract(400));
}
```

### API-EXAM-25. Kiến trúc client phân lớp vs "God Test" (Short Answer)

**Đề:** Test gom hết vào một method (dựng URL, xin key, bóc JSON bằng `split`, assert) và bị copy vào 24 test khác. Mô tả cách tách thành `BaseApiClient`, `ShipmentApiClient` và một class TestNG mỏng, mỗi tầng sở hữu gì và tránh gì, và vì sao method endpoint trả response thô thay vì tự assert.

| Layer | Owns | Must avoid |
|---|---|---|
| `BaseApiClient` | context, base URL, headers/auth, generic `get/post`, dispose | endpoint paths, business logic, assertions |
| `ShipmentApiClient` | paths, payloads, JSON parsing (`issueKey`, `cancel`) | assertions, test data, creating contexts |
| TestNG class | scenario, test data, assertions | URLs, raw HTTP, JSON string scraping |

```text
Endpoint methods return the raw response because the same method serves positive and negative
tests (200 vs 403): the expected result belongs to the test. Asserting inside the client hides
intent, and an API change is then fixed in one client class, not in 24 tests.
```

### API-EXAM-27. Debug log làm lộ token và mật khẩu (Spot the Bug)

**Đề:** `BaseApiClient.send` in mọi request và response, mà console CI dùng chung cả phòng ban. Tìm 3 secret bị lộ khi chạy `auth/token` + `DELETE pets/102` và viết lại log vẫn hữu ích nhưng không lộ gì.

Lưu ý: ảnh đề bị cắt ở dòng 16, lỗi thứ 3 suy ra từ dòng log response nằm bên dưới.

```text
1. defaultHeaders is printed: the Authorization: Bearer token leaks.
2. The request body is printed: the password of the auth/token login leaks.
3. The response body is printed: the returned access token leaks.
```

```java
System.out.println(">>> " + method + " " + path);
APIResponse r = labApi.fetch(path, options);
System.out.println("<<< " + r.status() + " " + path);
return r;
```

Chỉ log method, path và status. Không log header hay body; nếu cần thì che bằng `***`.

## Câu hay bị cắt đề {#m4-de-thi-s3}

| Mã đề | Vấn đề |
|---|---|
| API-EXAM-03 | Khung code bị cắt từ dòng 16, chưa thấy dữ liệu `profileU42` và các lệnh in |
| API-EXAM-27 | Khung code bị cắt ở dòng 16, không thấy dòng log response |
