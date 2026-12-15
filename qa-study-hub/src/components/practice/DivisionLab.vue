<script setup lang="ts">
import { computed, ref } from 'vue'
import PracticePanel from './PracticePanel.vue'

defineProps<{ title: string }>()
const a = ref(7)
const b = ref(2)
const valid = computed(() => [a.value, b.value].every(n => Number.isInteger(n) && Math.abs(n) <= 999))
const quotient = computed(() => Math.trunc(a.value / b.value) || 0)
const decimal = computed(() => {
  if (b.value === 0) return a.value === 0 ? 'NaN' : a.value > 0 ? 'Infinity' : '-Infinity'
  const n = a.value / b.value
  if (Object.is(n, -0)) return '-0.0'
  return Number.isInteger(n) ? n.toFixed(1) : String(n)
})
function setPair(x: number, y: number) {
  a.value = x
  b.value = y
}
</script>

<template>
  <PracticePanel kind="Thử phép chia" :title="title">
    <template #actions><button type="button" @click="setPair(7, 2)">Đặt lại</button></template>
    <div class="controls">
      <label>Số bị chia (a)<input v-model.number="a" type="number" min="-999" max="999" /></label>
      <label>Số chia (b)<input v-model.number="b" type="number" min="-999" max="999" /></label>
    </div>
    <div class="controls">
      <button type="button" @click="setPair(-7, 2)">−7 / 2</button>
      <button type="button" @click="setPair(8, 2)">8 / 2</button>
      <button type="button" @click="setPair(7, 0)">7 / 0</button>
    </div>
    <div aria-live="polite" aria-atomic="true">
      <p v-if="!valid" class="feedback">Nhập hai số nguyên từ −999 đến 999.</p>
      <template v-else>
        <div class="result">
          <code>a / b</code><output>{{ b === 0 ? 'ArithmeticException' : quotient }}</output>
          <small>Hai toán hạng đều là int.</small>
        </div>
        <div class="result">
          <code>(double) a / b</code><output>{{ decimal }}</output>
          <small>Ép kiểu trước khi chia. Java thực hiện phép chia số thực.</small>
        </div>
        <div class="result">
          <code>(double) (a / b)</code><output>{{ b === 0 ? 'ArithmeticException' : quotient.toFixed(1) }}</output>
          <small>Chia số nguyên trước, sau đó mới chuyển kết quả sang double.</small>
        </div>
        <p class="feedback" v-if="b === 0">Chia số nguyên cho 0 gây lỗi lúc chạy. Với double, 0.0 / 0 cho NaN, còn số khác 0 chia cho 0 cho vô cực có dấu.</p>
        <p class="feedback" v-else-if="a % b">Phép chia số nguyên bỏ phần lẻ về phía 0. Ép kiểu sau đó chỉ đổi {{ quotient }} thành {{ quotient.toFixed(1) }}.</p>
        <p class="feedback" v-else>Phép chia hết nên giá trị bằng nhau. Dòng đầu trả về int, hai dòng sau trả về double.</p>
      </template>
    </div>
  </PracticePanel>
</template>
