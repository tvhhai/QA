---
group: java
icon: pi-th-large
title: Mảng
---
```java
int[] a = new int[5];            int[] b = {3, 1, 2};
a.length;                        // độ dài (không có ngoặc, khác String.length())
int[][] g = new int[3][4];       g[1][2] = 7;
Arrays.toString(b);              Arrays.sort(b);       Arrays.fill(a, 0);
Arrays.copyOf(b, 5);             Arrays.equals(x, y);  Arrays.asList(1, 2, 3);
int[] c = b;                     // c và b là HAI TÊN của CÙNG một mảng (tham chiếu)
```

:::tip Mẹo
- In mảng: `Arrays.toString(a)`; in thẳng `a` chỉ ra địa chỉ kiểu `[I@1b6d3586`.
- Mảng có kích thước cố định; cần thêm bớt thì dùng `ArrayList`.
:::

:::danger Dễ sai
- Chỉ số mảng chạy từ `0` đến `length - 1`; truy cập `a[a.length]` → `ArrayIndexOutOfBoundsException`.
- `a.length` (thuộc tính) khác `s.length()` (hàm của String) khác `list.size()`.
- `int[] c = b;` không copy mảng: sửa `c` là sửa luôn `b`. Muốn copy dùng `Arrays.copyOf`.
- `a == b` so địa chỉ; so nội dung mảng dùng `Arrays.equals(a, b)`.
:::
