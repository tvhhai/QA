import { z } from 'zod'

const key = z
  .string()
  .min(1)
  .max(256)
  .refine((k) => !(k in Object.prototype) && k !== 'prototype')
const checks = z.record(key, z.literal(true))
const notes = z.record(key, z.string())
const reviews = z.record(
  key,
  z.object({ due: z.number().nonnegative(), streak: z.number().int().nonnegative() }),
)
const schema = z.object({
  version: z.literal(1),
  resume: z
    .string()
    .regex(/^(?:\/(?:chuong|tai-lieu)\/[a-zA-Z0-9_-]+(?:#[a-zA-Z0-9_-]+)?)?$/)
    .default(''),
  data: z.object({ sections: checks, exercises: checks, bookmarks: checks, notes }),
  reviews,
  roadmap: z.record(key, z.union([z.boolean(), z.number()])),
  saved: z.array(key),
})
export type Backup = z.infer<typeof schema>
export const parseBackup = (value: unknown) => schema.parse(value)
export const emptyBackup = (): Backup => ({
  version: 1,
  resume: '',
  data: { sections: {}, exercises: {}, bookmarks: {}, notes: {} },
  reviews: {},
  roadmap: {},
  saved: [],
})

// An absent base means first connection. Never infer a deletion on first sync.
function reconcile<T>(
  left: Record<string, T>,
  right: Record<string, T>,
  base: Record<string, T>,
  conflict: (a: T, b: T) => T,
) {
  const out: Record<string, T> = {}
  for (const k of new Set([...Object.keys(left), ...Object.keys(right)])) {
    const a = left[k],
      b = right[k],
      old = JSON.stringify(base[k])
    const value =
      JSON.stringify(a) === old
        ? b
        : JSON.stringify(b) === old
          ? a
          : a === undefined
            ? b
            : b === undefined
              ? a
              : conflict(a, b)
    if (value !== undefined) out[k] = value
  }
  return out
}
export function mergeBackup(a: Backup, b: Backup, base = emptyBackup()): Backup {
  const out = emptyBackup()
  out.resume = a.resume && a.resume !== base.resume ? a.resume : b.resume || a.resume
  for (const k of ['sections', 'exercises', 'bookmarks'] as const)
    out.data[k] = reconcile(a.data[k], b.data[k], base.data[k], () => true)
  out.data.notes = reconcile(a.data.notes, b.data.notes, base.data.notes, (l, r) =>
    l === r ? l : l + '\n\n—— Bản khác ——\n' + r,
  )
  out.reviews = reconcile(a.reviews, b.reviews, base.reviews, (l, r) => (l.due < r.due ? l : r))
  out.roadmap = reconcile(a.roadmap, b.roadmap, base.roadmap, (l, r) =>
    typeof l === 'number' ? Math.max(l, Number(r)) : l || r,
  )
  const entries = (list: string[]) => Object.fromEntries(list.map((id) => [id, true]))
  out.saved = Object.keys(reconcile(entries(a.saved), entries(b.saved), entries(base.saved), () => true))
  return out
}
