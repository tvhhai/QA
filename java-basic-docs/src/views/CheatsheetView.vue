<script setup>
import { renderMd } from '../lib/markdown'

const panels = [
  {
    icon: 'pi-box', title: 'Kiểu dữ liệu',
    md: `
| Kiểu | Ví dụ | Ghi chú |
|---|---|---|
| \`int\` | \`42\` | số nguyên 32 bit (~±2,1 tỉ) |
| \`long\` | \`42L\` | số nguyên 64 bit |
| \`double\` | \`3.14\` | số thực (mặc định) |
| \`boolean\` | \`true\` | chỉ true / false |
| \`char\` | \`'A'\` | 1 ký tự, nháy ĐƠN |
| \`String\` | \`"Admin"\` | chuỗi, nháy KÉP, là object |

\`\`\`java
int a = 7, b = 2;
a / b;          // 3   (chia số nguyên)
a / (double) b; // 3.5
a % b;          // 1   (chia lấy dư)
\`\`\``,
  },
  {
    icon: 'pi-font', title: 'String hay dùng',
    md: `
\`\`\`java
s.length();              s.charAt(0);
s.substring(1, 4);       s.indexOf("ab");
s.toLowerCase();         s.trim();
s.contains("x");         s.replace("a", "b");
s.split(",");            String.join("-", list);
s.equals(t);             s.equalsIgnoreCase(t);   // KHÔNG dùng == để so sánh nội dung
String.format("%02d:%.1f %s", 5, 2.55, "ok");
new StringBuilder().append(1).append("a").reverse().toString();
\`\`\``,
  },
  {
    icon: 'pi-list', title: 'Collections',
    md: `
\`\`\`java
List<String> ds = new ArrayList<>();   ds.add("a"); ds.get(0); ds.size(); ds.contains("a");
Set<Integer> s  = new HashSet<>();     s.add(1);   // tự loại trùng
Map<String,Integer> m = new HashMap<>();
m.put("a", 1);  m.get("a");  m.getOrDefault("z", 0);
m.merge("a", 1, Integer::sum);         // đếm
for (Map.Entry<String,Integer> e : m.entrySet()) { e.getKey(); e.getValue(); }
List.of(1, 2, 3);                      // danh sách bất biến
\`\`\``,
  },
  {
    icon: 'pi-exclamation-triangle', title: 'Exception thường gặp',
    md: `
| Exception | Khi nào |
|---|---|
| \`NullPointerException\` | gọi method trên \`null\` |
| \`ArrayIndexOutOfBoundsException\` | truy cập \`a[i]\` ngoài phạm vi |
| \`NumberFormatException\` | \`Integer.parseInt("abc")\` |
| \`ArithmeticException\` | chia số nguyên cho 0 |
| \`IllegalArgumentException\` | tham số sai (do bạn ném) |
| \`ClassCastException\` | ép kiểu object sai |

\`\`\`java
try { ... } catch (NumberFormatException e) { ... } finally { ... }
throw new IllegalArgumentException("Thông báo");
\`\`\``,
  },
  {
    icon: 'pi-filter', title: 'Stream & lambda',
    md: `
\`\`\`java
list.stream().filter(x -> x > 0).map(x -> x * 2).toList();
list.stream().mapToInt(Integer::intValue).sum();
list.stream().anyMatch(x -> x > 5);
list.stream().collect(Collectors.groupingBy(String::length));
list.stream().max(Comparator.comparingInt(String::length)); // Optional
opt.orElse("mặc định");   opt.isPresent();   opt.orElseThrow();
list.forEach(System.out::println);
\`\`\``,
  },
  {
    icon: 'pi-verified', title: 'JUnit 5 (cho QA)',
    md: `
\`\`\`java
@Test void tenTest() { ... }
@BeforeEach void setUp() { ... }
assertEquals(expected, actual);          // thứ tự: (mong đợi, thực tế)
assertEquals(2.5, actual, 0.0001);       // số thực: thêm sai số
assertTrue(cond);   assertFalse(cond);   assertNull(x);
assertThrows(IllegalArgumentException.class, () -> f(-1));
assertAll(() -> ..., () -> ...);         // chạy hết, báo tất cả lỗi
\`\`\`
> Chạy: \`mvn test\` · một class: \`mvn test -Dtest=TenLopTest\``,
  },
]
const rendered = panels.map((p) => ({ ...p, html: renderMd(p.md.trim()) }))
</script>

<template>
  <div>
    <h1 style="letter-spacing:-.02em;margin-top:0"><i class="pi pi-bolt" style="color:var(--accent)"></i> Cheatsheet</h1>
    <p style="color:var(--muted)">Tra nhanh những thứ hay quên nhất. Mỗi khối code có nút sao chép.</p>
    <div class="cheat-grid">
      <section v-for="p in rendered" :key="p.title" class="panel">
        <h2><i class="pi" :class="p.icon" style="color:var(--accent);margin-right:8px"></i>{{ p.title }}</h2>
        <div class="prose" v-html="p.html"></div>
      </section>
    </div>
  </div>
</template>
