---
group: playwright
icon: pi-globe
title: Playwright: vòng đời và điều hướng
---
```java
Playwright playwright = Playwright.create();
Browser browser = playwright.chromium().launch();
BrowserContext context = browser.newContext();        // mỗi test một context: nhẹ, cách ly cookie/session
Page page = context.newPage();
page.navigate(url);                                    // mặc định chờ sự kiện load
page.navigate(url, new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));   // trả về sớm
page.close();  context.close();  browser.close();  playwright.close();      // đóng ngược lại
```

:::tip Mẹo
- Mỗi test một `BrowserContext` mới: nhẹ hơn mở `Browser` mới, và cách ly cookie, localStorage, session.
- Chạy song song: mỗi luồng giữ `Page` riêng (ví dụ qua `ThreadLocal`).
:::

:::danger Dễ sai
- Quên `close()` → trình duyệt treo lại, máy chậm dần khi chạy nhiều test.
- Đóng `browser` trước `context`/`page` → lỗi khi dọn dẹp; đóng theo thứ tự ngược với lúc mở.
- `navigate` mặc định chờ sự kiện `load`; trang có quảng cáo hoặc script chậm thì dùng `DOMCONTENTLOADED`.
- Dùng chung một `Page` cho nhiều test → test sau dính trạng thái của test trước.
:::
