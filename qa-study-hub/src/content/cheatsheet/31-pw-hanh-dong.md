---
group: playwright
icon: pi-cursor
title: Playwright: locator và hành động
---
```java
page.locator("#name").fill("Minh");                    // ô có "Lan" -> thành "Minh" (xóa cũ rồi gán); type() sẽ ra "LanMinh"
page.locator("#name").clear();                          // ô thành rỗng
page.locator("#name").press("Enter");                   // bấm phím Enter trong ô (gửi form, tìm kiếm)
page.locator("#male").check();                          // chưa chọn -> chọn; đã chọn -> giữ nguyên (click() thì bỏ chọn)
page.locator("#country").selectOption("canada");        // CHỈ cho <select> thật: chọn option có value="canada"
page.locator("#colors").selectOption(new String[]{"red", "green"});   // <select multiple>: chọn cùng lúc 2 mục
page.locator("#comboBox").click();                      // dropdown tự vẽ (div): click 1 mở menu, rồi click dòng cần chọn
page.locator("//button[normalize-space()='Point Me']").hover();       // rê chuột vào nút -> menu con bung ra
page.locator("//button[normalize-space()='Copy Text']").dblclick();   // bấm đúp (copy chữ ô 1 sang ô 2)
page.locator("#draggable").dragTo(page.locator("#droppable"));        // kéo ô #draggable thả lên ô #droppable (chữ ô đích đổi thành "Dropped!")
page.locator(String.format("//label[normalize-space() = '%s']/preceding-sibling::input", label)).check();
//   label = "Sunday": tìm chữ Sunday, đi lùi sang ô input đứng trước nó (HTML: <input> rồi mới tới <label>) rồi tick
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
