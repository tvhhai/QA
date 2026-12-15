---
group: java
icon: pi-list
title: Collections
---
```java
List<String> ds = new ArrayList<>();   ds.add("a"); ds.get(0); ds.size(); ds.contains("a");
Set<Integer> s  = new HashSet<>();     s.add(1);   // tự loại trùng
Map<String,Integer> m = new HashMap<>();
m.put("a", 1);  m.get("a");  m.getOrDefault("z", 0);
m.merge("a", 1, Integer::sum);         // đếm
for (Map.Entry<String,Integer> e : m.entrySet()) { e.getKey(); e.getValue(); }
List.of(1, 2, 3);                      // danh sách bất biến
Collections.sort(ds);   ds.sort(Comparator.reverseOrder());   ds.remove("a");
```

:::tip Mẹo
- Khai báo bằng interface: `List<String> ds = new ArrayList<>();` để dễ đổi cài đặt.
- Cần giữ thứ tự thêm vào: `LinkedHashMap`, `LinkedHashSet`; cần tự sắp xếp: `TreeMap`, `TreeSet`.
:::

:::danger Dễ sai
- `List.of(...)` là **bất biến**: gọi `add` → `UnsupportedOperationException`.
- `list.remove(1)` với `List<Integer>` xóa **vị trí 1**, không phải giá trị 1; muốn xóa giá trị: `list.remove(Integer.valueOf(1))`.
- `map.get(key)` trả `null` khi không có key; cộng dồn mà quên → `NullPointerException`. Dùng `getOrDefault` hoặc `merge`.
- `HashMap` không giữ thứ tự; đừng dựa vào thứ tự in ra.
:::
