---
group: playwright
icon: pi-cursor
title: Playwright: locator và hành động
---
```java
page.locator("#name").fill("Minh");                    // xóa rồi nhập (mặc định); type() gõ từng phím
page.locator("#name").clear();     page.locator("#name").press("Enter");
page.locator("#male").check();                          // radio/checkbox: dùng check(), không click()
page.locator("#country").selectOption("canada");        // CHỈ cho <select> thật; nhận String[] để chọn nhiều
page.locator("#comboBox").click();                      // dropdown tự vẽ: click mở rồi click mục
page.locator("//button[normalize-space()='Point Me']").hover();
page.locator("//button[normalize-space()='Copy Text']").dblclick();
page.locator("#draggable").dragTo(page.locator("#droppable"));
page.locator(String.format("//label[normalize-space() = '%s']/preceding-sibling::input", label)).check();
```
