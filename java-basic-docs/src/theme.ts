import { definePreset } from '@primeuix/themes'
import Aura from '@primeuix/themes/aura'

// Tùy biến theme PrimeVue qua "design token": màu chủ đạo cam (màu Java), nền xám slate.
const scale = (c: string) => Object.fromEntries([50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 950].map((n) => [n, `{${c}.${n}}`]))
const surface = { 0: '#ffffff', ...scale('slate') }

export const JavaPreset = definePreset(Aura, {
  semantic: {
    primary: scale('orange'),
    colorScheme: { light: { surface }, dark: { surface } },
  },
})
