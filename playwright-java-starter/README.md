# playwright-java-starter

Khung mẫu QA Automation: **Java + Playwright + JUnit + Page Object**. Có sẵn 17 test UI (TodoMVC) và 3 test API.

## Yêu cầu
- JDK 17 trở lên (project biên dịch ở mức Java 17, chạy được trên 17, 21, 25)
- Maven 3.6.3 trở lên
- Có Internet lần đầu (Maven tải thư viện, Playwright tải trình duyệt Chromium)

## Chạy test
```
mvn test                         # chạy tất cả
mvn test -Dheaded=true           # hiện cửa sổ trình duyệt để quan sát
mvn test -Dtest=TodoMvcTest      # chỉ 1 class
mvn test -Dtest=TodoMvcTest#addTodo   # chỉ 1 test
mvn test -Dgroups=smoke          # chỉ test gắn @Tag("smoke")
mvn test -DbaseUrl=https://...   # đổi địa chỉ ứng dụng cần test
```

## Khi test fail
Trace và ảnh chụp màn hình được lưu ở `target/playwright/`. Mở trace (xem từng bước, DOM, network):
```
mvn exec:java -e -D exec.classpathScope=test -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace target/playwright/<tên>-trace.zip"
```

Ghi lại thao tác thành code (codegen) để học locator:
```
mvn exec:java -e -D exec.classpathScope=test -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://demo.playwright.dev/todomvc"
```

## Cấu trúc
```
src/test/java/qa/starter/
  base/BaseUiTest.java     Vòng đời trình duyệt, context riêng cho mỗi test, lưu trace khi fail
  pages/TodoPage.java      Page Object: nơi duy nhất biết selector
  tests/TodoMvcTest.java   Test UI, mỗi test ghi rõ nhóm trong test-checklist.md
  tests/ApiExampleTest.java  Test API không cần trình duyệt
```

## Nguyên tắc đã áp dụng
1. Test không chứa selector, chỉ gọi Page Object.
2. Mỗi test dùng BrowserContext mới nên độc lập, không phụ thuộc thứ tự.
3. Không dùng `Thread.sleep`. `assertThat(...)` của Playwright tự chờ và thử lại (mặc định 5 giây).
4. Ưu tiên locator theo vai trò, nhãn, placeholder, testid thay vì CSS dài.
5. Test fail thì để lại bằng chứng (trace + ảnh) để điều tra mà không cần chạy lại.

## Lưu ý
- Test chạy trên site demo công khai (`demo.playwright.dev`, `jsonplaceholder.typicode.com`). Dịch vụ ngoài có thể chậm hoặc lỗi tạm thời, đó không phải lỗi của code test.
- Chạy song song cần mỗi luồng một Playwright riêng (đối tượng Playwright không an toàn khi dùng chung giữa các luồng). Hiện tại các test chạy tuần tự.
- Lần đầu chạy có thể thấy cảnh báo `Corrupted channel by directly writing to native stream`: đó là log tiến trình tải trình duyệt, vô hại.

## Bước tiếp theo gợi ý
- Thay `TodoPage` bằng Page Object cho ứng dụng thật ở công ty.
- Thêm test theo `test-checklist.md` cho từng tính năng.
- Thêm CI (GitHub Actions/GitLab CI) chạy `mvn test` mỗi lần push và lưu `target/playwright` làm artifact.
