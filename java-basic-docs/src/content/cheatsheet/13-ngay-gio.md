---
group: java
icon: pi-calendar
title: Ngày giờ, Regex, BigDecimal
---
```java
LocalDate d = LocalDate.of(2026, 12, 15);   d.plusDays(7);   d.getDayOfWeek();
LocalDateTime now = LocalDateTime.now();
DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");   now.format(f);
LocalDate.parse("2026-12-15");     ChronoUnit.DAYS.between(a, b);     Duration.between(t1, t2).toMillis();

Pattern p = Pattern.compile("(\\d+)-(\\w+)");   Matcher m = p.matcher(s);
if (m.find()) { m.group(1); }
s.matches("\\d{3}");     s.replaceAll("\\s+", " ");

BigDecimal a = new BigDecimal("0.1");           // dùng chuỗi, không dùng double
a.add(b);  a.multiply(b);  a.setScale(2, RoundingMode.HALF_UP);
a.compareTo(b) == 0;                            // so sánh số, không dùng equals (0.10 khác 0.1)
```
