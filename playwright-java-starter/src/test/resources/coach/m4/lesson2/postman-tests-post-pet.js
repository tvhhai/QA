// M4 Lesson 2, bài 1 (khởi động): script Postman > tab "Tests" cho POST {{baseUrl}}/pets
// Đây là JavaScript (Postman sandbox), không phải Java. Không có test tự động, tự đối chiếu với ví dụ.
//
// Ví dụ response: 201 Created, header Content-Type: application/json; charset=utf-8
//   body {"id":106,"name":"Nemo","status":"available",...}, environment petName = "Nemo"
// Kết quả mong đợi: 3 pm.test đều xanh, và environment petId = 106 (cho GET {{baseUrl}}/pets/{{petId}})

// TODO 1: pm.test "Status is 201" dùng pm.response.to.have.status(201)
// TODO 2: const body = pm.response.json(); pm.test thứ hai dùng pm.expect:
//         id là number, name bằng pm.environment.get("petName")
// TODO 3: pm.test kiểm tra header Content-Type có chứa "application/json"
// TODO 4: pm.environment.set("petId", body.id)
