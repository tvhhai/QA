---
group: xpath
icon: pi-search
title: XPath: công thức nền
---
| Cần | Viết | Ví dụ |
|---|---|---|
| tìm ở bất kỳ đâu | `//` | `//input` |
| bất kỳ tên thẻ | `*` | `//*[@id = "employeeTable"]` |
| lọc theo thuộc tính | `[@ATTR = "VAL"]` | `//input[@name = "username"]` |
| class chứa một token | `[contains(@class, "TOKEN")]` | `//*[contains(@class, "spinner")]` |
| bắt đầu bằng | `[starts-with(@ATTR, "abc")]` | `//*[starts-with(@id, "menu_")]` |
| text, bỏ khoảng trắng thừa | `[normalize-space() = "TEXT"]` | `//button[normalize-space() = "Save"]` |
| text chứa một phần | `[contains(normalize-space(), "TEXT")]` | `//*[contains(normalize-space(), "Saved")]` |
| nhiều điều kiện | `and`, `or`, `not(...)` | `//*[@role = "option" and normalize-space() = "Admin"]` |
| chứa con bên trong | `[.//*[...]]` | `button[.//*[contains(@class, "bi-pencil")]]` |
| số thứ tự cột dữ liệu | `[N]` | `/*[@role = "cell"][3]` |
| gộp hai tập | `A \| B` | mỗi vế là một đường đi đầy đủ |
