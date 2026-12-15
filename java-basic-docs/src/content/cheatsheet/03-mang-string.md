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
