import type { Kind } from '@/lib/diagrams'

type Pal = Record<Kind, string[]> & { edge: string; edgeText: string; bg: string; shadow: string }

export const LIGHT: Pal = {
  main: ['#fff1e0', '#f97316', '#7c2d12'],
  blue: ['#e0f2fe', '#0ea5e9', '#0c4a6e'],
  green: ['#dcfce7', '#22c55e', '#14532d'],
  red: ['#fee2e2', '#ef4444', '#7f1d1d'],
  purple: ['#ede9fe', '#8b5cf6', '#4c1d95'],
  gray: ['#f1f5f9', '#94a3b8', '#1e293b'],
  edge: '#94a3b8', edgeText: '#475569', bg: '#ffffff', shadow: 'rgba(0,0,0,0.12)',
}
export const DARK: Pal = {
  main: ['#431407', '#fb923c', '#ffedd5'],
  blue: ['#082f49', '#38bdf8', '#e0f2fe'],
  green: ['#052e16', '#4ade80', '#dcfce7'],
  red: ['#450a0a', '#f87171', '#fee2e2'],
  purple: ['#2e1065', '#a78bfa', '#ede9fe'],
  gray: ['#1e293b', '#64748b', '#e2e8f0'],
  edge: '#64748b', edgeText: '#cbd5e1', bg: '#0f172a', shadow: 'rgba(0,0,0,0.30)',
}
