<script setup lang="ts">
import { computed, ref } from 'vue'
import PracticePanel from './PracticePanel.vue'

defineProps<{ title: string }>()
const seconds = ref(3725)
const padded = ref(true)
const valid = computed(() => Number.isInteger(seconds.value) && seconds.value >= 0 && seconds.value <= 359999)
const parts = computed(() => [
  Math.floor(seconds.value / 3600),
  Math.floor(seconds.value % 3600 / 60),
  seconds.value % 60,
])
const format = computed(() => Array(3).fill(padded.value ? '%02d' : '%d').join(':'))
const display = computed(() => parts.value.map(n => String(n).padStart(padded.value ? 2 : 1, '0')).join(':'))
</script>

<template>
  <PracticePanel kind="Thử định dạng" :title="title">
    <template #actions><button type="button" @click="seconds = 3725; padded = true">Đặt lại</button></template>
    <div class="controls">
      <label>Tổng số giây (n)<input type="number" v-model.number="seconds" min="0" max="359999" /></label>
      <button v-for="n in [59, 60, 3600]" :key="n" type="button" @click="seconds = n">{{ n }} giây</button>
    </div>
    <label class="padding"><input type="checkbox" v-model="padded" /> Đệm số 0 ở đầu mỗi phần</label>
    <div aria-live="polite" aria-atomic="true">
      <p v-if="!valid" class="feedback">Nhập số nguyên từ 0 đến 359999 giây để giờ nằm trong khoảng 00–99.</p>
      <template v-else>
        <div class="parts">
          <div v-for="(part, i) in parts" :key="i">
            <small>{{ ['Giờ', 'Phút', 'Giây'][i] }}</small>
            <strong>{{ part }}</strong>
          </div>
        </div>
        <div class="result">
          <code>String.format("{{ format }}", gio, phut, giay)</code>
          <output>{{ display }}</output>
          <small>{{ padded ? '%02d thêm số 0 nếu giá trị chỉ có một chữ số.' : '%d in số nguyên theo độ dài thực tế.' }}</small>
        </div>
        <details>
          <summary>Xem cách tách giờ, phút, giây</summary>
          <code>gio = n / 3600</code>
          <code>phut = (n % 3600) / 60</code>
          <code>giay = n % 60</code>
        </details>
      </template>
    </div>
  </PracticePanel>
</template>

<style scoped>
.padding { display: flex; align-items: center; gap: 8px; cursor: pointer; font-size: 15px; }
input[type=checkbox] { margin: 0; accent-color: var(--primary); width: 17px; height: 17px; }
.parts { display: grid; grid-template-columns: repeat(3, 1fr); text-align: center; margin: 16px 0; padding: 10px 0; background: var(--bg); }
.parts div + div { border-left: 1px solid var(--line); }
small { color: var(--secondary); }
strong { display: block; font-size: 22px; font-variant-numeric: tabular-nums; }
summary { cursor: pointer; color: var(--primary); font-size: 15px; }
details code { display: block; margin-top: 6px; }
</style>
