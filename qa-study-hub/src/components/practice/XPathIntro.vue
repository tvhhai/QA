<script setup lang="ts">
import XPathInput from './XPathInput.vue'
import { computed, ref } from 'vue'
import { evaluateXPath } from '@/lib/evaluateXPath'
import { highlightXPath } from '@/lib/xpathHighlight'
import { wrapCode } from '@/lib/markdown'

const { position } = defineProps<{ position: boolean }>()
const areas = ['profile', 'billing']
const names = position ? ['Nhóm 1', 'Nhóm 2'] : ['Hồ sơ', 'Thanh toán']
const html = position
  ? '<section><div>A</div><div>B</div></section>\n<section><div>C</div><div>D</div></section>'
  : [
      '<main>',
      ...areas.map(
        (id) => `  <section id="${id}">
    <button>Lưu</button>
    <button>Hủy</button>
  </section>`,
      ),
      '</main>',
    ].join('\n')
const doc = new DOMParser().parseFromString(html, 'text/html')
const main = position ? doc.body : doc.querySelector('main')!
const groups = Array.from(main.children)
const target = groups[0].children[0]
const path = "//section[@id='profile']"
function selectGroup(i: number) {
  return position ? '(//section)[' + (i + 1) + ']' : "//section[@id='" + areas[i] + "']"
}
function selectChild(i: number, k: number, el: Element) {
  return position
    ? '(//div)[' + (i * 2 + k + 1) + ']'
    : selectGroup(i) + "/button[.='" + el.textContent + "']"
}
const steps = position
  ? [
      [
        'Đầu mỗi nhóm',
        '//div[1]',
        'Đếm lại từ 1 ở mỗi section. A đứng đầu nhóm trái và C đứng đầu nhóm phải.',
      ],
      ['Đầu toàn trang', '(//div)[1]', 'Gom A, B, C, D rồi lấy vị trí 1. Chỉ A được chọn.'],
      ['Cuối mỗi nhóm', '//div[last()]', 'Mỗi nhóm có một thẻ cuối. Nhóm trái chọn B, nhóm phải chọn D.'],
      ['Cuối toàn trang', '(//div)[last()]', 'Sau khi gom nhóm, chỉ D đứng cuối. Thử thay last() bằng 3.'],
    ]
  : [
      ['Tất cả nút', '//button', 'Tìm thẻ button ở bất kỳ độ sâu nào. Cả hai khu vực đều có nút Lưu và Hủy.'],
      [
        'Theo chữ',
        "//button[.='Lưu']",
        'Dấu chấm lấy nội dung của từng nút để so sánh. Vẫn còn hai nút Lưu.',
      ],
      ['Chọn khu vực', path, 'Tìm section có thuộc tính id bằng profile. Ta đang chọn cả vùng Hồ sơ.'],
      [
        'Chọn nút con',
        path + '/button',
        'Dấu / ở đây đi xuống đúng một cấp. Chỉ hai nút nằm ngay trong Hồ sơ được chọn.',
      ],
      [
        'Đúng nút Lưu',
        path + "/button[.='Lưu']",
        'Giữ lại nút có chữ Lưu trong Hồ sơ. Thử đổi profile thành billing để chuyển khu vực.',
      ],
    ]
const expr = ref(steps[0][1])
const current = computed(() => steps.findIndex((s) => s[1] === expr.value.trim()))
const result = computed(() => evaluateXPath(doc, expr.value, doc))
const hits = computed(() => (result.value.kind === 'nodes' ? result.value.nodes : []))
const hit = (el: Element) => hits.value.includes(el)
const message = computed(() => {
  const r = result.value
  if (r.kind === 'error') return 'Kiểm tra dấu nháy và ngoặc. Thử ' + steps[0][1]
  if (r.kind === 'value') return 'Giá trị trả về là ' + r.value + '. Muốn chọn thẻ, thử ' + steps[0][1]
  if (!r.nodes.length) return 'Không tìm thấy. Kiểm tra chữ hoa, dấu tiếng Việt và tên thuộc tính.'
  if (r.nodes.some((n) => n.nodeType !== 1 || !main.contains(n)))
    return 'Sơ đồ chỉ hiện các thẻ trong ví dụ. Dùng phòng thử DOM để xem các loại khác.'
  if (current.value >= 0) return steps[current.value][2]
  if (position) return 'Thử chuyển ngoặc tròn để so sánh đếm trong từng nhóm với đếm trên cả trang.'
  if (r.nodes.length === 1 && r.nodes[0] !== target) {
    const el = r.nodes[0] as Element
    const i = groups.findIndex((g) => g.contains(el))
    if (i >= 0)
      return el === groups[i]
        ? 'Bạn đã chọn vùng ' + names[i] + '. Thêm /button để tìm hai nút bên trong.'
        : 'Đang chọn ' + el.textContent + ' trong ' + names[i] + '. Hãy thử đổi chữ hoặc id để chọn nút khác.'
  }
  return r.nodes.length === 1 && r.nodes[0] === target
    ? 'Đúng nút Lưu của Hồ sơ. Thử viết một cách khác.'
    : 'Mục tiêu là một nút Lưu duy nhất trong Hồ sơ. Chọn một bước phía trên để xem gợi ý.'
})
</script>

<template>
  <section class="walk" :aria-label="position ? 'Vị trí trong XPath' : 'Chọn nút Lưu của Hồ sơ'">
    <div class="steps">
      <button
        v-for="([name, code], i) in steps"
        :key="code"
        :aria-pressed="current === i"
        @click="expr = code"
      >
        {{ i + 1 }}. {{ name }}
      </button>
    </div>
    <div class="stage">
      <strong>Sửa XPath để thử</strong>
      <XPathInput v-model="expr" :label="position ? 'XPath theo vị trí' : 'XPath đầu tiên'" />
      <div class="status" aria-live="polite">
        <b v-if="result.kind === 'nodes'">{{ hits.length }} kết quả</b>
        {{ message }}
      </div>
      <div class="chart">
        <div class="root" :class="{ hit: hit(main) }">{{ main.localName }}</div>
        <div class="branches">
          <div v-for="(el, i) in groups" :key="areas[i]" class="branch">
            <button
              class="node"
              :aria-label="names[i]"
              :class="{ hit: hit(el) }"
              @click="expr = selectGroup(i)"
            >
              section <span v-if="!position">id="{{ areas[i] }}"</span>
            </button>
            <div class="buttons">
              <button
                v-for="(child, k) in Array.from(el.children)"
                :key="k"
                :class="{ hit: hit(child) }"
                :aria-label="names[i] + ' · ' + child.textContent"
                @click="expr = selectChild(i, k, child)"
              >
                <small>{{ child.localName }}</small>{{ child.textContent }}
              </button>
            </div>
            <strong>{{ names[i] }}</strong>
          </div>
        </div>
      </div>
      <small>Bấm vào vùng hoặc nút để tạo XPath. Viền xanh kèm dấu ✓ chỉ các thẻ khớp.</small>
      <details>
        <summary>Xem mã HTML và cách đọc màu</summary>
        <p>
          <span class="tk-tag">Tên thẻ</span> · <span class="tk-attr">@thuộc tính</span> ·
          <span class="tk-str">‘giá trị’</span>
        </p>
        <code v-html="highlightXPath(expr)"></code>
        <div v-html="wrapCode(html, 'html')"></div>
      </details>
    </div>
  </section>
</template>

<style scoped>
.walk {
  margin: 18px 0;
  border: 1px solid var(--line);
  border-radius: 12px;
  background: var(--card);
  overflow: hidden;
  container-type: inline-size;
}
.stage {
  padding: clamp(12px, 3cqw, 22px);
}
button {
  font: inherit;
  color: inherit;
  border: 1px solid var(--line);
  background: var(--card);
  border-radius: 6px;
  min-height: 40px;
}
button,
summary {
  cursor: pointer;
}
.steps {
  display: flex;
  flex-wrap: wrap;
  border-bottom: 1px solid var(--line);
}
.steps button {
  flex: 1 0 auto;
  padding: 10px;
  font-size: 14px;
  border: 0;
  border-bottom: 3px solid transparent;
  border-radius: 0;
}
.steps button[aria-pressed='true'],
button:hover {
  color: var(--primary);
  background: var(--primary-soft);
  border-color: currentColor;
}
button:focus-visible {
  outline-offset: -3px;
}
strong,
summary {
  font-size: 14px;
  font-weight: 600;
}
.status {
  color: var(--secondary);
  line-height: 1.5;
  font-size: 15px;
  min-height: 3em;
}
b {
  color: var(--text);
  margin-right: 8px;
}
.chart {
  text-align: center;
  margin: 14px 0;
  font-size: 15px;
}
.root,
.node {
  font: 14px/1.4 var(--font-mono);
  padding: 6px 10px;
}
.root {
  width: fit-content;
  margin: auto;
  border: 1px solid var(--line);
  border-radius: 6px;
  position: relative;
}
.root::after,
.branch::before {
  content: '';
  display: block;
  width: 1px;
  height: 15px;
  background: var(--secondary);
  position: absolute;
  left: 50%;
  top: 100%;
}
.branches,
.buttons {
  display: grid;
  grid-template-columns: 1fr 1fr;
  position: relative;
  padding-top: 15px;
}
.branch {
  position: relative;
  padding: 15px 4px 0;
}
.branch::before {
  top: 0;
}
.branch::after {
  content: '';
  width: 50%;
  border-top: 1px solid var(--secondary);
  position: absolute;
  top: 0;
  left: 0;
}
.branch:first-child::after {
  left: 50%;
}
.node {
  color: var(--tk-tag);
}
.node span {
  color: var(--tk-attr);
}
.buttons {
  gap: 8px;
  max-width: 240px;
  margin: 0 auto 8px;
}
.buttons::before {
  content: '';
  position: absolute;
  top: 0;
  left: 50%;
  border-left: 1px solid var(--secondary);
  height: 8px;
}
.buttons::after {
  content: '';
  position: absolute;
  top: 8px;
  left: calc(25% - 2px);
  right: calc(25% - 2px);
  height: 7px;
  border: 1px solid var(--secondary);
  border-bottom: 0;
}
.buttons button {
  position: relative;
  padding: 9px 0 6px;
}
.buttons small {
  display: block;
  font: 12px var(--font-mono);
}
.hit {
  box-shadow: inset 0 0 0 2px var(--success);
  background: color-mix(in srgb, var(--success) 9%, var(--card));
}
.hit::before {
  content: '✓ ';
  color: var(--success);
  font-weight: 700;
}
.buttons .hit::before {
  position: absolute;
  top: -6px;
  right: -3px;
  color: var(--card);
  background: var(--success);
  border-radius: 50%;
  font: 700 12px/17px var(--font-sans);
  width: 17px;
}
small {
  color: var(--secondary);
  font-size: 13px;
}
details {
  border-top: 1px solid var(--line);
  margin-top: 12px;
  padding-top: 10px;
}
summary {
  color: var(--primary);
}
code {
  display: block;
  margin-top: 12px;
  white-space: pre-wrap;
  overflow-wrap: anywhere;
}
@container (max-width:440px) {
  .node span {
    display: block;
  }
  .node {
    padding: 6px 2px;
    font-size: 12px;
  }
  .buttons {
    gap: 4px;
  }
  .buttons small {
    font-size: 10px;
  }
  .steps button {
    padding: 8px;
    font-size: 13px;
  }
}
</style>
