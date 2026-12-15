---
group: java
icon: pi-file
title: File và JSON (Jackson)
---
```java
Path p = Path.of("data", "a.txt");
String t = Files.readString(p);      List<String> lines = Files.readAllLines(p);
Files.writeString(p, "nội dung");    Files.exists(p);     Files.createDirectories(p.getParent());

ObjectMapper om = new ObjectMapper();
String json = om.writeValueAsString(obj);                       // object -> JSON
Person x = om.readValue(json, Person.class);                    // JSON -> object
List<Person> l = om.readValue(json, new TypeReference<List<Person>>() {});
```
