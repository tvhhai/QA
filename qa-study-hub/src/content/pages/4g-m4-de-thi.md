---
group: m4
id: m4-de-thi
title: M4 · Đề thi tổng kết (15 câu / 60 phút)
icon: pi pi-stopwatch
summary: 24 câu M4. Bản 60 phút cập nhật đề, đáp án và tiêu chí chấm theo lượt QA ngày 19/12/2026. Các lượt 45 phút được giữ để đối chiếu.
---

**15 câu trong 60 phút** (trung bình 4 phút/câu). Giữ toàn màn hình, không dán từ ngoài. Câu đã nộp sẽ khóa, không thể quay lại. Cần đạt ít nhất **80% tổng điểm**. Với chủ đề có **từ 4 câu**, điểm sàn là 70% cho P0 và 60% cho chủ đề khác. Chủ đề có 1–3 câu chỉ dùng để tự đánh giá.

## Bản 60 phút · 19/12/2026 {#m4-de-thi-s9}

Lượt QA đạt **140/150 (93%)** sau khoảng 48 phút, không dùng clipboard. Cả 15 đề đều đã có trong 24 mục. Dùng mã API-EXAM để tra vì thứ tự thay đổi. Cột “Mục” giữ số thứ tự của tài liệu.

| Câu thi | Mã | Mục | Điểm | Cập nhật |
|---|---|---|---:|---|
| 1 | 10 | N1 | 10 | Đã đối chiếu URL, payload, cờ cURL và cách che thông tin. |
| 2 | 19 | Q3 | 10 | Giữ đáp án về spec dùng lại. |
| 3 | 12 | N6 | 7 | Đã sửa 5 dòng output. Thiếu đề xuất biên bổ sung mất 3 điểm. |
| 4 | 16 | Q8 | 7 | Phải assert 201 khi seed dù đề chưa ghi rõ. |
| 5 | 23 | N9 | 10 | Giữ các kiểm tra schema, items, page và thời gian. |
| 6 | 13 | Q5 | 10 | Chữ ký hàm đã hiển thị đủ. |
| 7 | 14 | N8 | 10 | Giữ cách sửa URL và dispose. |
| 8 | 08 | Q1 | 10 | Đề chưa nêu status thực tế. Ghi rõ giả định tạo thành công trả 201. |
| 9 | 01 | N4 | 10 | Đã thấy GraphQL body. **REVIEW** vì bỏ ví dụ kiểm thử gRPC vẫn đủ điểm. |
| 10 | 06 | Q15 | 10 | Đủ 35 dòng. Đề đã hỏi rõ nhóm status và Retry-After. |
| 11 | 25 | Q2 | 6 | Thiếu sửa JSON parsing mất 4 điểm dù đã giải thích negative test. |
| 12 | 05 | Q7 | 10 | Gửi status qua query và encode riêng từng giá trị. |
| 13 | 26 | N7 | 10 | Giữ đúng interface và cleanup. |
| 14 | 09 | Q13 | 10 | Đề đã hỏi lịch CI và exit code. Viết ý (c) dưới lệnh CLI. |
| 15 | 28 | Q14 | 10 | Đã đối chiếu bốn dòng và sửa điều kiện che header. |

**Cần kiểm tra lại** mã 03, 27 và 30 vì chưa gặp trong lượt 60 phút. Các ghi nhận lỗi bên dưới thuộc bản cũ trừ khi có chú thích mới.

## Bài học từ lần thi 1 (46%) {#m4-de-thi-s1}

| Mất điểm vì | Điểm mất | Cách tránh |
|---|---|---|
| Bỏ trống Q12 đến Q15 | 40 | Mỗi câu tối đa 3 phút, hết giờ thì sang câu khác. Viết 1 dòng vẫn hơn để trống |
| Sót ý mà đề có hỏi (Q2, Q3, Q8, Q9, Q10) | khoảng 25 | Trước khi gõ, đếm các ý đề hỏi. Mỗi ý trả lời 1 dòng |
| Gõ sai: `collectionVaribles`, `setBaseuRL`, `APIresponse`, `ress`, thiếu `;` | khoảng 10 | Tên biến 1 đến 2 chữ cái (`c`, `r`, `t`). Gõ lại khung code mỗi ngày đến khi thuộc |
| Q11 hết giờ, mới gõ 2 dòng | 10 | Không quay lại được câu trước. Gõ khung `try/finally` trước, các bước sau tính sau |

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

1. **Đáp án đúng nhưng câu bị bỏ trống thì vẫn 0 điểm.** Lỗi lớn nhất vẫn là hết giờ. Tiết kiệm thời gian ở câu ngắn để dành cho câu dài phía sau. Không thể đổi thứ tự.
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

## Lịch sử bản 45 phút · 82% {#m4-de-thi-s7}

**13 câu trùng, 2 câu mới.** Tìm theo mã API-EXAM vì thứ tự thay đổi. Cột đầu là thứ tự lượt QA ngày 18/12/2026. Q1–Q15 trong cột ghi chú thuộc lần 1, N1–N7 thuộc lần 2. N8 và N9 bổ sung bên dưới.

| Lượt QA | API-EXAM | Ghi chú | Điểm /10 | Kết luận và việc cần làm |
|---|---|---|---:|---|
| 1 | 08 | Q1 | 10 | Postman chaining. Nên ghi rõ contract tạo đơn trả 201. |
| 2 | 11 | Q6 | 10 | Đủ sáu ca. Phân biệt thiếu token với thiếu quyền. |
| 3 | 16 | Q8 | 10 | Đủ dữ kiện. Nên đưa sẵn endpoint danh sách thay cho ảnh import. |
| 4 | 25 | Q2 | 10 | Đủ dữ kiện để giải thích tại sao client trả raw response. |
| 5 | 19 | Q3 | 10 | Đủ dữ kiện về REST Assured và tái sử dụng spec. |
| 6 | 14 | N8 | 10 | Mới. Dòng 16 kết thúc class, đủ code. |
| 7 | 26 | N7 | 10 | Đủ interface. Đã sửa chữ ký giả định trong ghi chú. |
| 8 | 06 | Q15 | 3 | **REVIEW · thiếu mã**. Thiếu input, nhánh cuối và lệnh in. |
| 9 | 13 | Q5 | 10 | **REVIEW · hiển thị**. Chữ ký bị cắt ngang nhưng editor có đủ. |
| 10 | 01 | N4 | 10 | **REVIEW · hiển thị**. Có thể suy ra GraphQL từ URL, cần hiện cả body. |
| 11 | 30 | N5 | 6 | **REVIEW · thiếu mã**. Không thấy thứ tự tám thao tác. |
| 12 | 23 | N9 | 10 | Mới. Cùng nghiệp vụ đơn mở với câu sau, khác công cụ và tiêu chí. |
| 13 | 09 | Q13 | 7 | **REVIEW · barem**. Hỏi rõ lịch chạy CI và exit code. |
| 14 | 27 | Q9 | 7 | **REVIEW · ảnh và barem**. Thiếu log response, cần thống nhất cách chấm. |
| 15 | 03 | Q10 | 0 | **REVIEW · thiếu mã**. Cố ý đảo PUT/PATCH để thử chấm. |

**Giải thích kết quả cũ.** Fundamentals 13/30 chỉ gồm 3 câu nên thuộc diện miễn điểm sàn theo Rules mới. 3/4 là số chủ đề P0 đạt ngưỡng, không phải công thức xét đậu.

### Thời gian thực tế và giới hạn 45 phút

| Nhóm | Đồng hồ còn lại | Đã dùng | Trung bình/câu |
|---|---|---:|---:|
| 1–5 | 45:00 → 41:03 | 3:57 | 47 giây |
| 6–10 | 41:03 → 30:42 | 10:21 | 124 giây |
| 11–15 | 30:42 → khoảng 10:05 | 20:37 | 247 giây |

Khoảng 7.953 ký tự trong ô trả lời, gồm khung và thụt dòng tự động. Ước tính gõ khoảng 6.900–7.100 ký tự. Bình quân cả bài khoảng 200 ký tự/phút tính cả đọc, sửa và chờ. Nhịp gõ cuối chỉ khoảng 120 ký tự/phút. Lượt QA chủ động giảm tốc, không đại diện cho một người gõ đều từ đầu.

Với 7.000 ký tự và 15 phút đọc, suy nghĩ, sửa và chuyển câu, còn 30 phút nhập liệu. Cần khoảng **233 ký tự/phút**. Ở 150 ký tự/phút chỉ đủ 4.500 ký tự, tương đương khoảng 10 câu có độ dài trung bình. Để kiểm tra mốc 45 phút, đo riêng thời gian đọc đến phím đầu, gõ và sửa, chờ lưu từng câu trên nhóm học viên. Ghi riêng 4 câu xác minh sau nộp, mỗi câu tối đa 2 phút. Lượt này cả bốn hỏi về null hoặc rỗng ở câu 1–4. Nên hỏi theo tình huống thực tế của từng lời giải.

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

### Q2 (API-EXAM-25). Phân lớp client thay "God Test" (Theory) · lần 1: 5/10 · Nêu rõ thay split bằng Jackson và giải phóng context trong finally.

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

### Q5 (API-EXAM-13). `createTicketViaApi` với Playwright (Write Snippet) · lần 1: 8/10 · lần 2 (Q7): 8/10 · Đã sửa ảnh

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

### Q8 (API-EXAM-16). Test lai: seed bằng API, kiểm bằng UI (Theory) · lần 1: 7/10 · lần 2 (Q4): 8/10 · REVIEW yêu cầu 201

Lần 1 **thiếu "tên unique + kiểm 201"**, viết sai `waitingForResponse` và không ghi dạng (predicate, callback).

```text
C1 Seed with context.request(): it shares the browser's session cookie.
   playwright.request().newContext() is isolated (no cookie), so it would need manual auth.
C2 POST the pet with name "pet-" + runId, assert 201, keep the id. Then:
   page.waitForResponse(r -> r.url().contains("/pets") && r.ok(), () -> page.navigate("/adoption"));
   assertThat(page.getByText(name)).isVisible();
C3 Cleanup: DELETE /pets/{id} in finally (or @AfterMethod), so it runs even if the UI assert fails.
```

### Q9 (API-EXAM-27). Log làm lộ token, mật khẩu (Spot the Bug) · lần 1: 5/10 · REVIEW ảnh và barem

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

### Q10 (API-EXAM-03). PUT thay toàn bộ vs PATCH cập nhật một phần (Predict Output) · lần 1: 3/10 · REVIEW thiếu mã

:::warn Ảnh đề bị cắt ở dòng 16
Ảnh chỉ hiện tới `profileU42 = new LinkedHashMap<>()`, không thấy dữ liệu ban đầu và các lệnh in. Ảnh không cuộn hay zoom được. Barem cho biết 4 dòng in ra có nhãn **`MERGED`, `REPLACED`, `REPEAT_SAME`, `TEAM_LOST`** và chấm cả **thứ tự khoá trong MERGED**.

Nếu thiếu ảnh, chỉ có thể minh họa bằng giả định. Không có căn cứ đảm bảo điểm output. Phần giải thích vẫn làm được.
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

### Q13 (API-EXAM-09). Script Postman cho danh sách đơn + Newman (Write Snippet) · lần 1: để trống · lần 2: 2/10 · Đã sửa đề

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
Schedule this command nightly in CI (e.g. cron 0 2 * * *). Newman exits non-zero on test failure, so fail the job.
```

### Q14 (API-EXAM-28). SafeHeaderLogger · 10/10

Bốn dòng theo thứ tự chèn trong LinkedHashMap của đề mẫu. Giữ nguyên scheme của Authorization.

```text
Authorization: Bearer ***
X-Lab-Session: nga-lab
X-Api-Key: ***
Proxy-Authorization: Basic YWRtaW46cHc=
```

Line 4 leaks Basic credentials. Exact equality with authorization misses proxy-authorization. Base64 is reversible encoding, not encryption.

Chỉ thay điều kiện trong hàm hiện có, giữ nguyên nhánh che API key và password.

```java
String lower = name.toLowerCase(java.util.Locale.ROOT);
if (lower.equals("authorization") || lower.equals("proxy-authorization")) {
  int space = value.indexOf(' ');
  return space > 0 ? value.substring(0, space) + " ***" : "***";
}
```

### Q15 (API-EXAM-06). `StatusTriage` gán nhãn cho status code (Predict Output) · lần 1: để trống · lần 2 (Q1): 6/10 · Đã sửa ảnh và đề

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

### N1 (API-EXAM-10) (lần 2 Q5). cURL trả 415 (Theory) · lần 2: 7/10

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

### N4 (lần 2 Q9) (API-EXAM-01). 5 kiểu API (Theory) · lần 2: 0/10 · Đã sửa ảnh · REVIEW barem từng kiểu API

Lần 2 bị cắt giữa chừng ở chữ "B = SOAP: one", nên 0 điểm. Câu Theory này ngắn, cần trả lời ngay khi gặp.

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

### N5 (lần 2 Q12) (API-EXAM-30). `ChainedLifecycleTrace` (Predict Output) · lần 2: để trống · REVIEW thiếu mã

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

### N6 (API-EXAM-12) (lần 2 Q13). `PaginationProbe` (Predict Output) · lần 2: để trống

Barem: có 12 pet, phải ra `items=2` ở trang 3 và `items=0` ở trang 4. Như vậy `limit=5` và `totalPages = ceil(12/5) = 3`.

Năm lần gọi (page, limit) là (1,5), (3,5), (4,5), (0,5), (1,100). Chỉ in năm dòng sau rồi giải thích riêng.

```text
200 items=5 totalPages=3
200 items=2 totalPages=3
200 items=0 totalPages=3
400
400
```

```text
totalPages = ceil(12/5) = 3 (integer: (12 + 5 - 1) / 5). Page 3 holds the last 12 - 10 = 2 pets.
Page past the end is not an error in this model: it is a valid page number, the slice is just empty -> items=0.
Page 0 and limit 100 violate bounds. Also test both sides of each limit boundary.
Boundary values: limit 1, 50 (valid) and 0, 51 (invalid); page 1 (valid) and 0 (invalid).
```

### N7 (lần 2 Q14) (API-EXAM-26). `bookingRoundTrip` (Write Snippet) · lần 2: để trống · Đã đối chiếu

Đề có sẵn `operatorBookings` và `mapper`. ID là String. Dùng `book(Map)`, `read(id)`, `amend(id, Map)`, `cancel(id)`. Chỉ điền thân hàm, giả sử TestNG Assert, Map và UUID có sẵn.

```java
var api = operatorBookings;
String guest = "guest-" + UUID.randomUUID();
String id = null;
boolean cancelled = false;
try {
  APIResponse b = api.book(Map.of("guest", guest, "nights", 1));
  id = mapper.readTree(b.body()).path("bookingId").asText(null);
  Assert.assertEquals(b.status(), 201);
  Assert.assertNotNull(id);

  APIResponse g = api.read(id);
  Assert.assertEquals(g.status(), 200);
  Assert.assertEquals(mapper.readTree(g.text()).get("guest").asText(), guest);

  APIResponse p = api.amend(id, Map.of("nights", 3));
  Assert.assertEquals(p.status(), 200);
  Assert.assertEquals(mapper.readTree(p.text()).get("nights").asInt(), 3);

  Assert.assertEquals(api.cancel(id).status(), 204);
  cancelled = true;
  Assert.assertEquals(api.read(id).status(), 404);
} finally {
  if (id != null && !cancelled) api.cancel(id);
}
```

Chạy thử từng nhánh:

| Tình huống | `id` | `cancelled` | `finally` làm gì |
|---|---|---|---|
| Không có ID để dọn | `null` | `false` | Không thể gọi cancel |
| PATCH lỗi | `105` | `false` | Gọi `cancel(105)` để dọn |
| Chạy hết, đúng hết | `105` | `true` | Không xoá lần 2, vì đã huỷ rồi |

## Hai câu mới từ lượt QA {#m4-de-thi-s8}

### N8 (API-EXAM-14). InvoiceLookupProbe · Spot the Bug · 10/10

Base URL kết thúc bằng `/api/v2`. Đường dẫn bắt đầu bằng `/` sẽ bỏ cả tiền tố. Nếu chỉ xóa dấu `/` ở đầu đường dẫn thì `v2` vẫn có thể bị thay thế. Dùng base có dấu `/` cuối, path tương đối và giải phóng context ngay cả khi có lỗi.

```java
public int fetchInvoiceStatus(String invoiceNumber, String apiKey) {
  var api = engine.request().newContext(
      new APIRequest.NewContextOptions().setBaseURL(BILLING_ROOT + "/"));
  try {
    return api.get("invoices/" + invoiceNumber,
        RequestOptions.create().setHeader("X-Api-Key", apiKey)).status();
  } finally {
    api.dispose();
  }
}
```

### N9 (API-EXAM-23). verifyOpenOrdersContract · Write Snippet · 10/10

Thân hàm REST Assured. Khác Q13 Postman ở cấu trúc `items`, schema, phân trang và ngưỡng 2 giây.

```java
given().spec(shopSpec)
  .queryParam("state", "open").queryParam("pageSize", 50)
.when().get("/orders")
.then().statusCode(200).contentType(ContentType.JSON)
  .body(matchesJsonSchemaInClasspath("schemas/order-page.json"))
  .body("items.state", everyItem(equalTo("open")))
  .body("page.size", equalTo(50))
  .time(lessThan(2000L));
```

## Lịch sử review bản 45 phút {#m4-de-thi-s3}

**Ưu tiên sửa ảnh trước khi chấm lại.** Kiểm tra dòng cuối và chiều rộng từng ảnh so với source, giữ thụt dòng và cho phép phóng to trong bài. Với câu yêu cầu output chính xác, cung cấp cả dữ liệu, thứ tự gọi và chuỗi định dạng. Nếu thiếu, tạm loại câu hoặc chấm lại tiêu chí bị ảnh hưởng.

| Mã và mục | Khác biệt giữa bài QA và ghi chú | Sửa đề hoặc barem |
|---|---|---|
| 06 · Q15 | Giải thích đúng thứ tự 401/403/429. Thiếu dòng output (4 điểm) và nhóm status cùng Retry-After (3 điểm). Ghi chú có cả hai từ barem cũ. | Hiện cả main và nhánh sau dòng 16. Hỏi rõ nhóm mã và cách xử lý 429 nếu chấm thêm 3 điểm. |
| 30 · N5 | Giải thích đúng 401/403 và lần xóa thứ hai. Thiếu chuỗi tám mã (4 điểm) đã có trong ghi chú từ barem. | Hiện cả thứ tự gọi, token và ID từng bước. Không khẳng định học viên thấy đủ code khi ảnh chỉ đến create. |
| 09 · Q13 | Lệnh Newman có environment và JUnit. Bài QA bỏ qua cách lên lịch dù đề có chữ nightly. Ghi chú cũ đã có non-zero, đề chưa hỏi rõ ý này. Mất cả 3 điểm. | Chia điểm cho lệnh, lịch CI và exit code. Làm rõ pageSize trong ảnh có bắt buộc hay không. |
| 27 · Q9 | Nêu đủ ba nguồn lộ bí mật. Bài QA chỉ log method, route mẫu và status, dùng routeTemplate chưa định nghĩa. Barem yêu cầu che khóa bất kể hoa thường và giới hạn body khi lỗi. Mất 3 điểm. | Hiện đoạn log response. Chấp nhận bỏ hẳn payload nếu đủ dữ liệu debug, hoặc yêu cầu rõ masking và ví dụ log lỗi đã che. Hàm maskJson trong ghi chú là mã minh họa. |
| 03 · Q10 | Sai cố ý ở PUT/PATCH. Ảnh cũng thiếu profile và bốn lệnh in. Ví dụ Linh trong ghi chú chỉ là giả định. | Hiện thứ tự khóa, dữ liệu và lệnh in. Hỏi rõ về 400/422 và PATCH lặp lại. Kiểm tra lại với một lỗi duy nhất khi ảnh đầy đủ. |

**Vẫn làm được dù ảnh thiếu** ở mã 13 nhờ chữ ký trong editor, mã 01 nhờ URL và mô tả, mã 27 nhờ luồng xác thực trong đề. Với mã 06, 30, 03 chỉ giải thích được một phần, không thể suy ra toàn bộ output từ ảnh. Mã 14 và 26 có đủ phần cần dùng dù ảnh kết thúc ở dòng 16.

Đã đối chiếu Q14, N1 và N6 ngày 19/12. Xem bảng bản 60 phút đầu trang để biết trạng thái hiện tại.
