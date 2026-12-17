// M4 Lesson 2, bài 1 (khởi động): script Postman > tab "Tests" cho POST {{baseUrl}}/pets
// Đây là JavaScript (Postman sandbox), không phải Java. Không có test tự động, tự đối chiếu với ví dụ.
//
// Ví dụ response: 201 Created, header Content-Type: application/json; charset=utf-8
//   body {"id":106,"name":"Nemo","status":"available",...}, environment petName = "Nemo"
// Kết quả mong đợi: 3 pm.test đều xanh, và environment petId = 106 (cho GET {{baseUrl}}/pets/{{petId}})

pm.test("Status is 201", function () {
    pm.response.to.have.status(201);
});

const body = pm.response.json();

pm.test("Body has a numeric id and the requested name", function () {
    pm.expect(body.id).to.be.a("number");
    pm.expect(body.name).to.eql(pm.environment.get("petName"));
});

pm.test("Content-Type is JSON", function () {
    pm.expect(pm.response.headers.get("Content-Type")).to.include("application/json");
});

pm.environment.set("petId", body.id);
