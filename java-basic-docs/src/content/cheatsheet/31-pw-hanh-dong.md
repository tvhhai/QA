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

:::tip Mẹo
- `fill` xóa rồi điền ngay, nhanh và ổn định; chỉ dùng `type`/`pressSequentially` khi cần sự kiện từng phím (gợi ý tìm kiếm).
- Checkbox, radio: `check()` gọi nhiều lần vẫn ở trạng thái chọn.
:::

:::danger Dễ sai
- `click()` vào checkbox đang chọn sẽ **bỏ chọn**.
- `selectOption` trên dropdown tự vẽ bằng `div` → lỗi; phải `click` mở rồi `click` mục.
- Locator khớp nhiều phần tử mà gọi hành động → lỗi strict mode; thu hẹp locator hoặc `.first()`.
- Menu hover: phải `hover()` trước rồi mới `click` mục con.
:::
