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
