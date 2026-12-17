import { test, expect } from '@playwright/test'
import { spawn } from 'node:child_process'
import { mkdtempSync } from 'node:fs'
import { tmpdir } from 'node:os'
import { join } from 'node:path'
import { once } from 'node:events'
import { randomUUID } from 'node:crypto'

test('cloud control remains accessible in local-only preview', async ({page}) => {
  await page.goto('/')
  const cloud = page.locator('.sync-state')
  await expect(cloud).toBeVisible()
  await expect(cloud).toHaveAttribute('title', /Chỉ lưu trên máy/)
  await cloud.click()
  await expect(page.locator('#sync')).toBeVisible()
  await expect(page.getByText(/Đang lưu trên trình duyệt/)).toBeVisible()
})

test('old profile, reading preference, bookmarks and reload', async ({ page }) => {
  await page.goto('/')
  await page.evaluate(() => {
    localStorage.setItem(
      'java-basic-progress-v1',
      JSON.stringify({
        sections: { 'ch01-s1': true },
        exercises: { 'ch01-bai1': true },
        bookmarks: { 'ch01-s1': true },
        notes: { 'ch01-s1': 'Ghi chú cũ' },
      }),
    )
    localStorage.setItem('qa-interview-saved', '["java-types"]')
    localStorage.setItem('qa-review-v1', '{"java-string":{"streak":1,"due":9999999999999}}')
    localStorage.setItem('qa-hub-roadmap-v1', '{"skills-0-0":2}')
  })
  await page.reload()
  await page.getByText('Đã biết JS/TS').click()
  await page.goto('/#/chuong/ch01')
  await expect(page.getByText('2/12 phần đọc và bài tập')).toBeVisible()
  await expect(page.locator('.js').first()).toBeVisible()
  await page.goto('/#/danh-dau')
  await expect(page.getByText('Ghi chú cũ')).toBeVisible()
  await expect(page.getByText('How is Java different from JavaScript?')).toBeVisible()
  const download = page.waitForEvent('download')
  await page.getByText('Tải bản sao JSON').click()
  const file = await (await download).path()
  await page.evaluate(() => localStorage.clear())
  await page.reload()
  page.once('dialog', (d) => d.accept())
  await page.locator('input[type=file]').setInputFiles(file)
  await expect(page.getByText('Ghi chú cũ')).toBeVisible()
  await page.reload()
  await expect(page.getByText('Ghi chú cũ')).toBeVisible()
  expect(
    await page.evaluate(() => JSON.parse(localStorage.getItem('qa-hub-roadmap-v1')!)['skills-0-0']),
  ).toBe(2)
  expect(
    await page.evaluate(() => JSON.parse(localStorage.getItem('qa-review-v1')!)['java-string'].streak),
  ).toBe(1)
})
test('XPath, theme, active navigation and return to last lesson', async ({ page }, info) => {
  await page.goto('/#/tai-lieu/m2-tra-nhanh')
  const intro = page.locator('.doc-intro .walk')
  await intro.locator('.steps button').last().click()
  await expect(intro.locator('.hit')).toHaveCount(1)
  await intro.locator('textarea').fill('//button')
  await expect(intro.locator('.hit')).toHaveCount(4)
  await page.getByLabel('Đổi giao diện sáng/tối').click()
  await expect(page.locator('html')).toHaveClass(/app-dark/)
  if (info.project.name === 'mobile') await page.getByLabel('Mở menu').click()
  const menu = page.locator('.nav-list:visible')
  await menu.getByText('Luyện tập', { exact: true }).click()
  await expect(menu.locator('.nav-panel.open')).toHaveCount(2)
  await menu.getByText('Bắt đầu', { exact: true }).click()
  await expect(menu.locator('.nav-panel.open')).toHaveCount(2)
  await menu.getByText('Tổng quan', { exact: true }).click()
  await expect(page.locator('.continue')).toHaveAttribute('href', /m2-tra-nhanh/)
})
test('search, language, mock, grading, review', async ({ page }) => {
  await page.goto('/')
  await page.locator('.search-box').click()
  await page.getByLabel('Từ khóa').fill('How do severity and priority differ')
  await page.locator('.results a').first().click()
  await page.locator('.switch button').first().click()
  await page.locator('button.answer').click()
  await expect(page.locator('#answer p')).toHaveCount(1)
  await page.locator('.mock button').click()
  await expect(page.locator('.words')).toHaveCount(0)
  await page.locator('button.answer').click()
  await page.getByText('Chưa nhớ', { exact: true }).click()
  await expect(page.locator('.line')).toContainText('2 / 5')
  await page.goto('/#/on-nhanh')
  await page.getByText('10 phút', { exact: true }).click()
  await page.getByText('Bắt đầu ôn').click()
  await expect(page.locator('.review small')).toContainText('1 / 10')
})
test('layout and mobile tables', async ({ page }) => {
  for (const path of [
    '',
    'cheatsheet',
    'roadmap',
    'chuong/ch01',
    'tai-lieu/m2-tra-nhanh',
    'phong-van',
    'danh-dau',
    'on-nhanh',
  ]) {
    await page.goto('/#/' + path)
    await page.waitForFunction(() => document.querySelector('main h1'))
    await page.waitForTimeout(350)
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth), path).toBe(true)
    if (path === 'cheatsheet') {
      await page.getByText('Chỉ cú pháp').click()
      expect(
        await page
          .locator('.table-wrap')
          .evaluateAll((els) => els.every((e) => e.scrollWidth <= e.clientWidth)),
      ).toBeTruthy()
    }
  }
})
test('two independent profiles merge via real SQLite and reject stale writes', async ({
  page,
  browser,
  request,
}, info) => {
  const port = info.project.name === 'mobile' ? '18788' : '18787'
  const token = randomUUID()
  const server = spawn(process.execPath, ['sync.mjs'], {
    env: {
      ...process.env,
      QA_DATA_DIR: mkdtempSync(join(tmpdir(), 'qa-study-')),
      QA_SYNC_TOKEN: token,
      QA_PORT: port,
    },
  })
  try {
    await once(server.stdout, 'data')
    const url = 'http://127.0.0.1:' + port + '/progress'
    expect((await request.get(url)).status()).toBe(401)
    const headers = { Authorization: 'Bearer ' + token }
    const initial = await (await request.get(url, { headers })).json()
    const second = await browser.newPage({ viewport: page.viewportSize() })
    for (const p of [page, second]) {
      await p.route('http://127.0.0.1:8787/progress', (r) => r.continue({ url }))
      await p.goto('http://127.0.0.1:4173/#/danh-dau')
      await p.getByText('Đồng bộ hai máy qua SQLite').click()
      await p.getByLabel('Khóa đồng bộ').fill(token)
    }
    for (const [p, topic] of [
      [page, 'java'],
      [second, 'xpath'],
    ] as const) {
      await p.goto('http://127.0.0.1:4173/#/phong-van/' + topic)
      await p.locator('.line button').click()
      await p.goto('http://127.0.0.1:4173/#/danh-dau')
      await p.getByText('Đồng bộ hai máy qua SQLite').click()
      await p.getByLabel('Khóa đồng bộ').fill(token)
      await p.getByText('Đồng bộ ngay').click()
      await expect(p.getByRole('status').filter({ hasText: 'Đã đồng bộ' })).toBeVisible()
    }
    await page.getByText('Đồng bộ ngay').click()
    await expect(page.locator('.saved-row')).toHaveCount(2)
    await expect(second.locator('.saved-row')).toHaveCount(2)
    expect((await request.put(url, { headers, data: initial })).status()).toBe(409)
    await second.close()
  } finally {
    server.kill()
  }
})
