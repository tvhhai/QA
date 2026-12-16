import guide from './guide.md?raw'
import phases from './phases.json'
import skills from './skills.json'
import fdeSkills from './fdeSkills.json'
import type { SearchHit } from '@/types'

export { phases, skills, fdeSkills }

export const sections = [
  { id: 'plan', title: 'Giai đoạn', body: '' },
  { id: 'skills', title: 'Kỹ năng QA', body: '' },
  ...guide.split(/^## /m).slice(1).map(part => {
    const [header, ...body] = part.trim().split(/\r?\n/)
    const [id, title] = header.split(' | ')
    return { id, title, body: body.join('\n') }
  }),
]
export const roadmapPath = (id: string) => id === 'plan' ? '/roadmap' : '/roadmap/' + id

export function roadmapSearch(): SearchHit[] {
  const extra: Record<string, string> = {
    plan: phases.flatMap(p => [p.title, p.goal, ...p.tasks, p.fde, p.done]).join(' '),
    skills: skills.flatMap(g => g.items.map(i => i[0])).join(' '),
    fde: fdeSkills.flatMap(g => g.items.map(i => i[0])).join(' '),
  }
  return sections.map(({ id, title, body }) => ({
    kind: 'roadmap', parentId: id, parentTitle: 'Roadmap QA & FDE', sectionId: id,
    title, text: body.replace(/[#*|`]/g, '') + ' ' + (extra[id] ?? ''),
  }))
}

export const checklists: Record<string, { title: string; tasks: string[] }> = {
  setup: {
    title: 'Java cho người đã biết frontend · 2–4 tuần',
    tasks: [
      'Khai báo kiểu, viết class và interface, thử kế thừa.',
      'Dùng collection, generic, stream và Optional để lọc dữ liệu test.',
      'Xử lý exception và đóng tài nguyên bằng try-with-resources.',
      'Viết test JUnit có tham số, phân biệt BeforeAll và BeforeEach.',
      'Đọc cấu trúc Maven, dependency, plugin và profile.',
      'Thử locator, auto-wait, assertThat, trace và codegen với Playwright.',
    ],
  },
  testing: {
    title: 'Rà tính năng trong 5 phút',
    tasks: [
      'Viết một câu mô tả ai làm gì và muốn đạt kết quả nào.',
      'Nêu một cách gây lỗi cho mỗi góc nhìn SFDIPOT.',
      'Chọn các mục áp dụng được từ checklist chung.',
      'Ghi một tình huống chưa rõ để xác nhận với PO hoặc dev.',
      'Bổ sung tình huống còn thiếu sau khi phát hiện lỗi.',
    ],
  },
}
