import { definePreset } from '@primeuix/themes'
import Aura from '@primeuix/themes/aura'
import { useDark } from '@vueuse/core'
import './colors.css'

const darkClass = 'app-dark'
export const isDark = useDark({ selector: 'html', attribute: 'class', valueDark: darkClass, valueLight: '' })

const primary = {
  color: 'var(--primary)', contrastColor: 'var(--on-primary)',
  hoverColor: 'color-mix(in srgb, var(--primary) 88%, var(--text))',
  activeColor: 'color-mix(in srgb, var(--primary) 76%, var(--text))',
}
const scheme = {
  primary,
  text: { color: 'var(--text)', mutedColor: 'var(--secondary)' },
  highlight: { background: 'var(--primary-soft)', color: 'var(--primary)' },
}
export const theme = {
  preset: definePreset(Aura, { semantic: { colorScheme: { light: scheme, dark: scheme } } }),
  options: { darkModeSelector: '.' + darkClass, cssLayer: false },
}
