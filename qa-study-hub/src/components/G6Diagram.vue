<script setup lang="ts">
// Vẽ biểu đồ bằng AntV G6 v5. Nhận `spec` (tên trong lib/diagrams.js) hoặc `data` trực tiếp (dùng cho roadmap).
import { onBeforeUnmount, onMounted, ref, watch, computed } from 'vue'
import { Graph, NodeEvent, type NodeData, type EdgeData, type IElementEvent } from '@antv/g6'
import { useDark } from '@vueuse/core'
import { diagrams, type DNode, type DEdge, type DiagramSpec, type Kind } from '@/lib/diagrams'

const props = withDefaults(defineProps<{ spec?: string; data?: DiagramSpec | null; caption?: string }>(), { spec: '', data: null, caption: '' })
const emit = defineEmits<{ 'node-click': [id: string] }>()

const isDark = useDark({ selector: 'html', attribute: 'class', valueDark: 'app-dark', valueLight: '' })
const root = ref<HTMLDivElement | null>(null)
let graph: Graph | null = null

const def = computed<DiagramSpec | undefined>(() => props.data || diagrams[props.spec])
type Pal = Record<Kind, string[]> & { edge: string; edgeText: string; bg: string }

const LIGHT: Pal = {
  main: ['#fff1e0', '#f97316', '#7c2d12'],
  blue: ['#e0f2fe', '#0ea5e9', '#0c4a6e'],
  green: ['#dcfce7', '#22c55e', '#14532d'],
  red: ['#fee2e2', '#ef4444', '#7f1d1d'],
  purple: ['#ede9fe', '#8b5cf6', '#4c1d95'],
  gray: ['#f1f5f9', '#94a3b8', '#1e293b'],
  edge: '#94a3b8', edgeText: '#475569', bg: '#ffffff',
}
const DARK: Pal = {
  main: ['#431407', '#fb923c', '#ffedd5'],
  blue: ['#082f49', '#38bdf8', '#e0f2fe'],
  green: ['#052e16', '#4ade80', '#dcfce7'],
  red: ['#450a0a', '#f87171', '#fee2e2'],
  purple: ['#2e1065', '#a78bfa', '#ede9fe'],
  gray: ['#1e293b', '#64748b', '#e2e8f0'],
  edge: '#64748b', edgeText: '#cbd5e1', bg: '#0f172a',
}

function sizeOf(node: DNode): [number, number] {
  const lines = String(node.label).split('\n')
  const longest = Math.max(...lines.map((l) => [...l].length))
  const w = node.w || Math.max(96, Math.min(240, longest * 8.2 + 32))
  const h = 18 * lines.length + 22
  return node.shape === 'ellipse' ? [w + 16, h + 6] : [w, h]
}

function build() {
  destroy()
  const d = def.value
  if (!d || !root.value) return
  const pal = isDark.value ? DARK : LIGHT
  const fixed = d.nodes.some((nd) => nd.x != null) // có toạ độ sẵn → không chạy layout
  const nodes: NodeData[] = d.nodes.map((nd) => ({ id: nd.id, data: nd as unknown as Record<string, unknown>, ...(fixed ? { style: { x: nd.x, y: nd.y } } : {}) }))
  const edges: EdgeData[] = d.edges.map((ed, i) => ({ id: `e${i}`, source: ed.s, target: ed.t, data: ed as unknown as Record<string, unknown> }))
  const N = (n: NodeData) => n.data as unknown as DNode
  const E = (e: EdgeData) => e.data as unknown as DEdge
  const vertical = d.dir === 'TB' || d.dir === 'BT'

  graph = new Graph({
    container: root.value,
    data: { nodes, edges },
    autoFit: 'view',
    padding: 14,
    background: 'transparent',
    animation: false,
    node: {
      type: (n: NodeData) => (N(n).shape === 'ellipse' ? 'ellipse' : 'rect'),
      style: {
        size: (n: NodeData) => sizeOf(N(n)),
        radius: 10,
        lineWidth: 1.6,
        fill: (n: NodeData) => pal[N(n).kind][0],
        stroke: (n: NodeData) => pal[N(n).kind][1],
        labelText: (n: NodeData) => N(n).label,
        labelFill: (n: NodeData) => pal[N(n).kind][2],
        labelFontSize: 13,
        labelFontWeight: 600,
        labelLineHeight: 18,
        labelPlacement: 'center',
        cursor: () => (d.interactive ? 'pointer' : 'default'),
        shadowColor: 'rgba(0,0,0,0.12)',
        shadowBlur: 6,
        shadowOffsetY: 2,
      },
    },
    edge: {
      type: fixed ? 'line' : vertical ? 'cubic-vertical' : 'cubic-horizontal',
      style: {
        lineWidth: 1.8,
        stroke: (ed: EdgeData) => { const k = E(ed).kind; return k ? pal[k][1] : pal.edge },
        lineDash: (ed: EdgeData) => (E(ed).dashed ? [6, 5] : [0]),
        endArrow: true,
        endArrowSize: 8,
        labelText: (ed: EdgeData) => E(ed).label || '',
        labelFill: pal.edgeText,
        labelFontSize: 11,
        labelBackground: true,
        labelBackgroundFill: pal.bg,
        labelBackgroundOpacity: 0.9,
        labelBackgroundRadius: 4,
      },
    },
    ...(fixed ? {} : { layout: { type: 'dagre', rankdir: d.dir || 'LR', nodesep: 26, ranksep: 54 } }),
    behaviors: ['drag-canvas', 'drag-element', { type: 'zoom-canvas', trigger: ['Control'] }],
  })

  if (d.interactive) graph.on(NodeEvent.CLICK, (evt: IElementEvent) => emit('node-click', String(evt.target.id)))
  graph.render()
}

function destroy() {
  if (graph) {
    try { graph.destroy() } catch { /* đã hủy */ }
    graph = null
  }
}

onMounted(build)
watch([isDark, def], build, { deep: true })
onBeforeUnmount(destroy)
</script>

<template>
  <figure class="diagram">
    <div ref="root" class="diagram-canvas" :style="{ height: (def?.height || 280) + 'px' }"></div>
    <figcaption>
      <i class="pi pi-sitemap"></i>
      <span>{{ caption || 'Sơ đồ (kéo để di chuyển • giữ Ctrl + lăn chuột để phóng to)' }}</span>
    </figcaption>
  </figure>
</template>
