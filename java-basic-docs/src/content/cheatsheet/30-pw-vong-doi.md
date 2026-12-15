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
