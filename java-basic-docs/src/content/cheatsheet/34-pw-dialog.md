---
group: playwright
icon: pi-window-maximize
title: Playwright: dialog, popup, file (L4, L5 chưa kiểm)
---
Phần này viết theo tiêu đề của Lesson 5, **chưa làm bài nên chưa kiểm trên Coach**:

```java
page.onceDialog(d -> d.accept());                       // đăng ký TRƯỚC khi bấm nút gây ra dialog
Page popup = page.waitForPopup(() -> page.locator("#PopUp").click());
locator.setInputFiles(Paths.get("src/test/resources/a.txt"));          // đường dẫn tương đối, không dùng ổ đĩa tuyệt đối
Download dl = page.waitForDownload(() -> page.locator("#txtDownloadLink").click());
dl.saveAs(Paths.get("target/downloads/info.txt"));
```
