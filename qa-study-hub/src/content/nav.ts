// Cấu hình nhóm của sidebar. Thêm nhóm mới: thêm vào đây và đặt `group:` trong front matter của trang.
export interface NavGroupDef {
  id: string
  label: string
  icon: string
}

export const PAGE_GROUPS: NavGroupDef[] = [
  { id: 'm1', label: 'Java · M1', icon: 'pi pi-book' },
  { id: 'm2', label: 'XPath · M2', icon: 'pi pi-search' },
  { id: 'm3', label: 'Playwright · M3', icon: 'pi pi-globe' },
  { id: 'm4', label: 'API Testing · M4', icon: 'pi pi-server' },
  { id: 'm5', label: 'Framework · M5', icon: 'pi pi-sitemap' },
  { id: 'review', label: 'Ôn tập · Live code', icon: 'pi pi-bolt' },
  { id: 'foundation', label: 'QA căn bản', icon: 'pi pi-briefcase' },
  { id: 'ref', label: 'Tham khảo', icon: 'pi pi-compass' },
]
export const groupLabel = (id: string) => PAGE_GROUPS.find((g) => g.id === id)?.label ?? 'Tham khảo'
