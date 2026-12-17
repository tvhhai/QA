// Phòng thử XPath: dữ liệu các bài lab + hàm phân tích biểu thức, chạy trên DOM thật (DOMParser + document.evaluate = XPath 1.0 của trình duyệt).

export interface LabTask { q: string; answer: string; context?: string }
export interface LabPreset {
  html: string
  /** XPath chọn node đang đứng lúc mở lab. Bỏ trống = document. */
  context?: string
  start?: string
  chips: string[]
  tasks?: LabTask[]
  showText?: boolean
  relations?: boolean
}

export const LABS: Record<string, LabPreset> = {
  dom: {
    html: `<div id="app">
  <!-- form đăng nhập -->
  <p class="title">Xin chào <b>Login</b> ngay</p>
  <input name="username" placeholder="Tên đăng nhập">
</div>`,
    start: '//p/node()',
    showText: true,
    chips: ['//p/node()', '//p/text()', '//p/*', 'string(//p)', 'normalize-space(//p)', '//p[contains(text(), "Login")]', '//p[contains(., "Login")]', '//input/@*', '//comment()', 'count(//*[@id = "app"]/node())'],
    tasks: [
      { q: 'Chọn mảnh chữ " ngay" (text node nằm sau thẻ b).', answer: '//p/text()[last()]' },
      { q: 'Chọn thuộc tính placeholder của ô nhập.', answer: '//input/@placeholder' },
      { q: 'Chọn thẻ p dựa vào chữ "Login" nằm trong thẻ con của nó.', answer: '//p[contains(., "Login")]' },
    ],
  },
  axes: {
    html: `<form id="login">
  <div class="group">
    <label for="u">Username</label>
    <input id="u" name="username" placeholder="Nhập tên">
  </div>
  <div class="group" id="password-group">
    <label for="p">Password</label>
    <input id="p" name="password" type="password">
    <span class="hint">Ít nhất 8 ký tự</span>
  </div>
  <button type="submit">Login</button>
</form>`,
    context: '//*[@id = "p"]',
    start: 'ancestor::*',
    relations: true,
    chips: ['self::*', 'parent::*', '..', 'ancestor::*', 'ancestor-or-self::*', 'preceding-sibling::*', 'following-sibling::*', 'preceding::*', 'following::*', 'attribute::*', '@*', 'child::*', 'descendant::*', 'ancestor::div[1]', '(ancestor::*)[1]'],
    tasks: [
      { q: 'Đang đứng ở ô Password: lấy label "Password" của nó.', answer: 'preceding-sibling::label', context: '//*[@id = "p"]' },
      { q: 'Đang đứng ở ô Password: lấy dòng gợi ý "Ít nhất 8 ký tự".', answer: 'following-sibling::span', context: '//*[@id = "p"]' },
      { q: 'Đang đứng ở ô Password: lấy nút Login (đi lên form rồi xuống).', answer: 'ancestor::form//button', context: '//*[@id = "p"]' },
      { q: 'Đang đứng ở ô Password: lấy ô Username.', answer: 'ancestor::form//input[@name = "username"]', context: '//*[@id = "p"]' },
    ],
  },
  scope: {
    html: `<div id="container">
  <input name="username">
  <div id="password-group">
    <input name="password">
  </div>
  <button>Login</button>
</div>`,
    context: '//*[@id = "password-group"]',
    start: './/input',
    chips: ['//*[@id = "container"]/input', '//*[@id = "container"]//input', './/input', '..//input', '//input', './input', 'input', '../input'],
    tasks: [
      { q: 'Đang đứng ở #password-group: chỉ lấy ô username (anh em của chính nó).', answer: '../input', context: '//*[@id = "password-group"]' },
      { q: 'Đang đứng ở #password-group: lấy mọi input trong cả container.', answer: '..//input', context: '//*[@id = "password-group"]' },
    ],
  },
  functions: {
    html: `<div class="toolbar">
  <button id="save-btn-42"><svg class="icon"><path d="M0 0"/></svg> Lưu</button>
  <button id="delete-btn-17">Xóa</button>
  <span>LOGIN</span>
  <p title='Say "hi"'>It's me</p>
</div>
<table>
  <tr><td>Chrome</td><td>1,234</td><td>950</td></tr>
  <tr><td>Edge</td><td>800</td><td>1200</td></tr>
</table>`,
    start: '//svg',
    chips: [
      '//svg',
      '//*[local-name() = "svg"]/ancestor::button',
      '//span[translate(normalize-space(), "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "abcdefghijklmnopqrstuvwxyz") = "login"]',
      '//button[substring(@id, string-length(@id) - string-length("-42") + 1) = "-42"]',
      'substring-after(//button[1]/@id, "btn-")',
      '//p[normalize-space() = concat("It", "\'", "s me")]',
      '//tr[td = "Chrome"]',
      '//tr[td != "Chrome"]',
      '//tr[not(td = "Chrome")]',
      '//td[. > 1000]',
      '//td[number(translate(., ",", "")) > 1000]',
      'number("1,234")',
    ],
    tasks: [
      { q: 'Lấy nút có icon SVG bên trong (không dùng id).', answer: '//button[.//*[local-name() = "svg"]]' },
      { q: 'Lấy mọi hàng KHÔNG có ô "Chrome".', answer: '//tr[not(td = "Chrome")]' },
      { q: 'Lấy mọi ô số lớn hơn 1000, kể cả ô viết "1,234".', answer: '//td[number(translate(., ",", "")) > 1000]' },
    ],
  },
  pitfalls: {
    html: `<section id="s1">
  <div>A</div>
  <div>B</div>
</section>
<section id="s2">
  <div>C <p>con</p></div>
  <div>D</div>
</section>
<ul>
  <li class="on">Một</li>
  <li>Hai</li>
  <li class="on">Ba</li>
  <li class="on-sale">Bốn</li>
</ul>`,
    start: '//div[1]',
    chips: ['//div[1]', '(//div)[1]', '(//div)[last()]', '//li[@class = "on"][2]', '//li[2][@class = "on"]', '//li[contains(@class, "on")]', '//li[contains(concat(" ", normalize-space(@class), " "), " on ")]', '//div[p]', '//section[.//p]', '//p/ancestor::*[1]', '(//p/ancestor::*)[1]'],
    tasks: [
      { q: 'Lấy div cuối cùng của cả trang (chữ D).', answer: '(//div)[last()]' },
      { q: 'Lấy li thứ 2 trong số các li có đúng class "on" (chữ Ba).', answer: '//li[@class = "on"][2]' },
      { q: 'Lấy mọi li có token class "on", không lấy "on-sale".', answer: '//li[@class = "on"]' },
    ],
  },
  table: {
    html: `<table id="taskTable">
  <tr><th>Name</th><th>Memory (MB)</th><th>CPU (%)</th></tr>
  <tr><td>Chrome</td><td>62.4 MB</td><td>7.2%</td></tr>
  <tr><td>Firefox</td><td>48.1 MB</td><td>3.5%</td></tr>
</table>`,
    start: '//th[normalize-space() = "CPU (%)"]/preceding-sibling::th',
    chips: [
      '//table/tr',
      '//table//tr',
      '//table/tbody/tr',
      '//th[normalize-space() = "CPU (%)"]/preceding-sibling::th',
      'count(//th[normalize-space() = "CPU (%)"]/preceding-sibling::th) + 1',
      '//td[normalize-space() = "Chrome"]/ancestor::tr',
      '//td[normalize-space() = "Chrome"]/ancestor::tr/td[count(//th[normalize-space() = "CPU (%)"]/preceding-sibling::th) + 1]',
    ],
    tasks: [
      { q: 'Lấy ô Memory của hàng Firefox, cột tính theo tiêu đề (không gõ cứng số).', answer: '//td[normalize-space() = "Firefox"]/ancestor::tr/td[count(//th[normalize-space() = "Memory (MB)"]/preceding-sibling::th) + 1]' },
    ],
  },
  playwright: {
    html: `<main>
  <h1>Đăng nhập</h1>
  <form>
    <label for="email">Email</label>
    <input id="email" type="email" placeholder="you@example.com">
    <label><input type="checkbox" name="remember"> Ghi nhớ</label>
    <button type="submit" data-testid="login-btn">Login</button>
    <a href="/forgot">Quên mật khẩu?</a>
  </form>
  <ul>
    <li>Chrome <button>Xóa</button></li>
    <li>Firefox <button>Xóa</button></li>
  </ul>
</main>`,
    start: '//button[normalize-space() = "Login"]',
    chips: ['//button[normalize-space() = "Login"]', '//input[@id = "email"]', '//input[@type = "checkbox"]', '//a', '//h1', '//li[contains(., "Firefox")]//button', '//button[normalize-space() = "Xóa"]'],
  },
}

/* ───────────── Tách bước và viết đầy đủ ───────────── */

export interface Step { sep: '' | '/' | '//'; text: string }

/** Tách đường đi ở các dấu / và // nằm ngoài [ ] ( ) và chuỗi. Trả null nếu không phải một đường đi đơn (có |, or, toán tử...). */
export function splitSteps(expr: string): Step[] | null {
  const s = expr.trim()
  const steps: Step[] = []
  let depth = 0
  let quote = ''
  let cur = ''
  let sep: Step['sep'] = ''
  for (let i = 0; i < s.length; i++) {
    const c = s[i]
    if (quote) { cur += c; if (c === quote) quote = ''; continue }
    if (c === '"' || c === "'") { quote = c; cur += c; continue }
    if (c === '[' || c === '(') depth++
    if (c === ']' || c === ')') depth--
    if (depth === 0 && c === '/') {
      if (cur || steps.length || sep) { if (cur) steps.push({ sep, text: cur }); }
      cur = ''
      if (s[i + 1] === '/') { sep = '//'; i++ } else sep = '/'
      continue
    }
    if (depth === 0 && (c === '|' || c === '=' || c === '<' || c === '>' || c === '+')) return null
    if (depth === 0 && /\s/.test(c)) {
      const rest = s.slice(i).trimStart()
      if (/^(or|and|div|mod)\b/.test(rest) || /^[-*]/.test(rest)) return null
    }
    cur += c
  }
  if (quote || depth !== 0) return null
  if (cur) steps.push({ sep, text: cur })
  else if (sep) return null
  return steps
}

/** Viết một bước rút gọn thành dạng đầy đủ (vị từ [ ] giữ nguyên). */
export function expandStep(text: string): string {
  const t = text.trim()
  if (t.startsWith('(')) return t
  if (t === '.') return 'self::node()'
  if (t === '..') return 'parent::node()'
  if (t.startsWith('@')) return 'attribute::' + t.slice(1)
  if (/^[a-z-]+::/.test(t)) return t
  return 'child::' + t
}

export function expandPath(steps: Step[]): string {
  return steps.map((s) => (s.sep === '//' ? '/descendant-or-self::node()/' : s.sep) + expandStep(s.text)).join('')
}

export function prefixOf(steps: Step[], n: number): string {
  return steps.slice(0, n + 1).map((s) => s.sep + s.text).join('')
}

/* ───────────── Mô tả node ───────────── */

export function nodeLabel(n: Node): string {
  if (n.nodeType === Node.ELEMENT_NODE) {
    const el = n as Element
    let s = el.localName
    if (el.id) s += '#' + el.id
    const cls = el.getAttribute('class')
    if (cls) s += '.' + cls.trim().split(/\s+/).join('.')
    const name = el.getAttribute('name')
    if (name) s += `[name=${name}]`
    const txt = (el.textContent || '').replace(/\s+/g, ' ').trim()
    if (txt && txt.length <= 24) s += ` "${txt}"`
    return s
  }
  if (n.nodeType === Node.ATTRIBUTE_NODE) { const a = n as Attr; return `@${a.name}="${a.value}"` }
  if (n.nodeType === Node.TEXT_NODE) return `#text "${showWs(n.nodeValue || '')}"`
  if (n.nodeType === Node.COMMENT_NODE) return `<!-- ${(n.nodeValue || '').trim()} -->`
  if (n.nodeType === Node.DOCUMENT_NODE) return 'document (gốc)'
  return n.nodeName
}

export const showWs = (s: string) => s.replace(/\n/g, '↵').replace(/ /g, '·')

/* ───────────── Nhận xét biểu thức ───────────── */

export function lint(expr: string, ctxIsDoc: boolean, count: number | null): string[] {
  const tips: string[] = []
  const bare = expr.replace(/"[^"]*"|'[^']*'/g, '""')
  if (/\b(matches|lower-case|upper-case|ends-with|string-join|replace|tokenize)\(/.test(bare))
    tips.push('Hàm này chỉ có từ XPath 2.0. Trình duyệt (cả Selenium, Playwright) chỉ chạy XPath 1.0 nên sẽ báo lỗi.')
  if (!ctxIsDoc && expr.trim().startsWith('/'))
    tips.push('Bắt đầu bằng / là quay về gốc trang, bỏ qua node đang đứng. Muốn tìm bên trong node đang đứng thì thêm dấu chấm: .//… (Playwright tự thêm dấu chấm khi lồng locator, Selenium thì không).')
  if (/[^\s!<>=]=|=[^\s=]/.test(bare)) tips.push('Thiếu khoảng trắng quanh dấu = (luật XP012): viết @name = "x".')
  if (/\[\d+\]/.test(bare.replace(/::[\w*-]+\[1\]/g, ''))) tips.push('Có số vị trí gõ cứng [N]. DOM thêm một phần tử là lệch (XP002). Chỉ dùng khi thứ tự thật sự cố định.')
  if (/text\(\)/.test(bare) && !/\/text\(\)\s*$/.test(bare)) tips.push('text() chỉ là các mảnh chữ trực tiếp; trong hàm như contains() chỉ mảnh đầu được xét. Thường nên dùng . hoặc normalize-space().')
  if (/\.\.\/\.\./.test(bare)) tips.push('Chuỗi ../.. dễ gãy khi dev bọc thêm một lớp. Dùng ancestor::*[điều kiện] để lên đúng khung.')
  if (/contains\(@class,\s*""\)/.test(bare)) tips.push('contains(@class, "on") khớp cả "on-sale", "button". Cần đúng một token thì dùng concat(" ", normalize-space(@class), " ").')
  if (/following::|preceding::/.test(bare) && !/sibling/.test(bare)) tips.push('following:: / preceding:: quét cả phần còn lại của trang, rất dễ ra nhiều kết quả. Thường nên dùng trục -sibling hoặc ancestor rồi đi xuống.')
  if (count === 0 && /(^|[/:])(svg|path|use|g|circle|rect)\b/.test(bare)) tips.push('Thẻ SVG (svg, path, use...) nằm trong namespace SVG nên tên thẻ không khớp. Dùng //*[local-name() = "svg"].')
  if (count === 0) tips.push('Ra 0 phần tử. Kiểm: tên thẻ viết thường, khoảng trắng thừa trong chữ (dùng normalize-space()), trục đã trỏ đúng đích thì đừng thêm //…')
  if (count !== null && count > 1) tips.push(`Khớp ${count} phần tử. Trong Playwright, click() vào locator khớp nhiều phần tử sẽ báo lỗi strict mode; thu hẹp điều kiện hoặc khoanh khung trước.`)
  return tips
}

/* ───────────── Gợi ý Playwright ───────────── */

const ROLE_BY_TAG: Record<string, string> = { button: 'BUTTON', h1: 'HEADING', h2: 'HEADING', h3: 'HEADING', h4: 'HEADING', h5: 'HEADING', h6: 'HEADING', textarea: 'TEXTBOX', select: 'COMBOBOX', table: 'TABLE', tr: 'ROW', td: 'CELL', th: 'COLUMNHEADER', ul: 'LIST', ol: 'LIST', li: 'LISTITEM', nav: 'NAVIGATION', main: 'MAIN', dialog: 'DIALOG' }
const ROLE_BY_INPUT: Record<string, string> = { checkbox: 'CHECKBOX', radio: 'RADIO', submit: 'BUTTON', button: 'BUTTON', reset: 'BUTTON', range: 'SLIDER', number: 'SPINBUTTON', search: 'SEARCHBOX', text: 'TEXTBOX', email: 'TEXTBOX', tel: 'TEXTBOX', url: 'TEXTBOX' }
const clean = (s: string | null | undefined) => (s || '').replace(/\s+/g, ' ').trim()
const q = (s: string) => '"' + s.replace(/\\/g, '\\\\').replace(/"/g, '\\"') + '"'

export function roleOf(el: Element): string | null {
  const explicit = el.getAttribute('role')
  if (explicit) return explicit.toUpperCase().replace(/-/g, '_')
  const tag = el.localName
  if (tag === 'a') return el.hasAttribute('href') ? 'LINK' : null
  if (tag === 'input') return ROLE_BY_INPUT[(el.getAttribute('type') || 'text').toLowerCase()] ?? null
  if (tag === 'img') return el.getAttribute('alt') ? 'IMG' : null
  return ROLE_BY_TAG[tag] ?? null
}

function labelText(el: Element): string {
  const doc = el.ownerDocument
  if (el.id) { const l = doc.querySelector(`label[for="${el.id}"]`); if (l) return clean(l.textContent) }
  const wrap = el.closest('label')
  return wrap ? clean(wrap.textContent) : ''
}

export function nameOf(el: Element): string {
  const aria = el.getAttribute('aria-label')
  if (aria) return clean(aria)
  const tag = el.localName
  if (tag === 'input' || tag === 'textarea' || tag === 'select') {
    const t = (el.getAttribute('type') || '').toLowerCase()
    if (['submit', 'button', 'reset'].includes(t)) return clean(el.getAttribute('value'))
    return labelText(el)
  }
  if (tag === 'img') return clean(el.getAttribute('alt'))
  return clean(el.textContent)
}

export interface PwHint { code: string; note: string; count: number }

/** Đề xuất locator Playwright (Java) cho một phần tử, kèm số phần tử trong trang cùng khớp. */
export function suggestPlaywright(el: Element): PwHint[] {
  const doc = el.ownerDocument
  const all = Array.from(doc.body.querySelectorAll('*'))
  const out: PwHint[] = []
  const tid = el.getAttribute('data-testid')
  if (tid) out.push({ code: `page.getByTestId(${q(tid)})`, note: 'bền nhất, dev phải thêm data-testid', count: all.filter((e) => e.getAttribute('data-testid') === tid).length })
  const role = roleOf(el)
  const name = role ? nameOf(el) : ''
  if (role) {
    const same = all.filter((e) => roleOf(e) === role && (!name || nameOf(e) === name)).length
    out.push({
      code: name ? `page.getByRole(AriaRole.${role}, new Page.GetByRoleOptions().setName(${q(name)}).setExact(true))` : `page.getByRole(AriaRole.${role})`,
      note: 'theo vai trò và tên người dùng nhìn thấy',
      count: same,
    })
  }
  const ctl = ['input', 'textarea', 'select'].includes(el.localName)
  const lab = ctl ? labelText(el) : ''
  if (lab) out.push({ code: `page.getByLabel(${q(lab)})`, note: 'ô nhập có label', count: all.filter((e) => labelText(e) === lab && ['input', 'textarea', 'select'].includes(e.localName)).length })
  const ph = el.getAttribute('placeholder')
  if (ph) out.push({ code: `page.getByPlaceholder(${q(ph)})`, note: 'khi không có label', count: all.filter((e) => e.getAttribute('placeholder') === ph).length })
  const txt = clean(el.textContent)
  if (!ctl && txt && txt.length <= 40 && !role) out.push({ code: `page.getByText(${q(txt)}, new Page.GetByTextOptions().setExact(true))`, note: 'theo chữ hiển thị', count: all.filter((e) => clean(e.textContent) === txt && !Array.from(e.children).some((c) => clean(c.textContent) === txt)).length })
  if (el.id) out.push({ code: `page.locator(${q('#' + el.id)})`, note: 'CSS theo id tĩnh', count: 1 })
  return out
}
