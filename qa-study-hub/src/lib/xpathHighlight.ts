// Tô màu cú pháp XPath (không cần Shiki): trục, hàm, thuộc tính, chuỗi, số, từ khóa, toán tử, tên thẻ.
// Màu lấy từ biến --tk-* trong theme/colors.css nên tự đổi theo sáng/tối.

const esc = (s: string) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;')

const RULES: [RegExp, string][] = [
  [/^"[^"]*"|^'[^']*'/, 'str'],
  [/^[a-z][a-z-]*::/, 'axis'],
  [/^[a-z][a-z-]*(?=\s*\()/, 'fn'],
  [/^@(\*|[\w:.-]+)/, 'attr'],
  [/^\d+(\.\d+)?/, 'num'],
  [/^(and|or|div|mod)(?=\s)/, 'kw'],
  [/^(\/\/|\/|\.\.|\.|!=|<=|>=|=|<|>|\||\+|-(?=\s)|,)/, 'op'],
  [/^[[\]()]/, 'br'],
  [/^(\*|[\w][\w.-]*)/, 'tag'],
]

export function highlightXPath(src: string): string {
  let out = ''
  let s = src
  let prevSignificant = ''
  while (s.length) {
    const ws = s.match(/^\s+/)
    if (ws) { out += ws[0]; s = s.slice(ws[0].length); continue }
    let hit = false
    for (const [re, cls] of RULES) {
      const m = s.match(re)
      if (!m) continue
      let kind = cls
      // "and/or/div/mod" chỉ là từ khóa khi đứng sau một giá trị, không phải tên thẻ
      if (kind === 'kw' && (prevSignificant === '' || prevSignificant === 'op' || prevSignificant === 'axis')) kind = 'tag'
      out += `<span class="tk-${kind}">${esc(m[0])}</span>`
      s = s.slice(m[0].length)
      prevSignificant = kind
      hit = true
      break
    }
    if (!hit) { out += esc(s[0]); s = s.slice(1) }
  }
  return out
}

const FN = 'count|normalize-space|contains|starts-with|not|string|concat|translate|substring(?:-before|-after)?|string-length|local-name|name|number|position|last|text|node|comment|boolean|sum|floor|ceiling|round|true|false|lang|id'

/** Đoán một đoạn code trong câu có phải XPath không (để tô màu XPath thay vì để màu chung). */
export function looksXPath(c: string): boolean {
  const t = c.trim()
  if (!t || /[;{}]|\bnew\b|\bpage\.|\bLocator\b|\bdriver\./.test(t)) return false
  return (
    /^\(*\.{0,2}\//.test(t) ||
    /^\.\.?$/.test(t) ||
    /^@/.test(t) ||
    /^[a-z][a-z-]*::/.test(t) ||
    /^[\w*-]+\[/.test(t) ||
    /^\[.*\]$/.test(t) ||
    new RegExp(`^(${FN})\\(`).test(t)
  )
}

/** Khối code không ghi ngôn ngữ: coi là XPath nếu phần lớn dòng là đường đi XPath. */
export function looksXPathBlock(code: string): boolean {
  const lines = code.split('\n').map((l) => l.trim()).filter(Boolean)
  if (!lines.length || /[;{}]/.test(code)) return false
  return lines.filter((l) => /\/\/|::|\[@/.test(l)).length >= Math.ceil(lines.length / 2)
}
