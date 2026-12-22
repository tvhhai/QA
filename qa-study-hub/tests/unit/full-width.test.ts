import { readdirSync, readFileSync } from 'node:fs'
import { join } from 'node:path'
import { expect, test } from 'vitest'

// Rule trong CLAUDE.md: nội dung chính luôn full width.
const files = (dir: string): string[] =>
  readdirSync(dir, { withFileTypes: true }).flatMap((e) =>
    e.isDirectory() ? files(join(dir, e.name)) : /\.(css|vue)$/.test(e.name) ? [join(dir, e.name)] : [],
  )

test('không bó hẹp nội dung bằng max-width', () => {
  const bad = files('src').flatMap((f) => {
    // bỏ điều kiện @media/@container, chỉ xét khai báo CSS
    let css = readFileSync(f, 'utf8')
    if (f.endsWith('.vue')) css = (css.match(/<style[\s\S]*?<\/style>/g) ?? []).join('')
    css = css.replace(/@(media|container)[^{]*/g, '')
    return [...css.matchAll(/max-width\s*:\s*([\d.]+)(px|ch|rem|em)/g)]
      .filter(([, n, unit]) => unit !== 'px' || Number(n) > 400)
      .map(([m]) => `${f}: ${m}`)
  })
  expect(bad).toEqual([])
})
