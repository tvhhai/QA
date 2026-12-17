// Cấu hình nhóm của sidebar. Thêm nhóm mới: thêm vào đây và đặt `group:` trong front matter của trang.
export interface NavGroupDef { id: string; label: string; icon: string }

export const PAGE_GROUPS: NavGroupDef[] = [
  { id: 'm1', label: 'Coach M1 · Java', icon: 'pi pi-book' },
  { id: 'm2', label: 'Coach M2 · XPath', icon: 'pi pi-search' },
  { id: 'm3', label: 'Coach M3 · Playwright', icon: 'pi pi-globe' },
  { id: 'm4', label: 'Coach M4 · API Testing', icon: 'pi pi-server' },
  { id: 'ref', label: 'Tham khảo', icon: 'pi pi-compass' },
]
export const groupLabel = (id: string) => PAGE_GROUPS.find((g) => g.id === id)?.label ?? 'Tham khảo'
