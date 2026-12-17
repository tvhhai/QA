import lessons from 'virtual:lessons'
export const getChapters = () => lessons.chapters
export const getPages = () => lessons.pages
export const pagesInGroup = (group: string) => getPages().filter((p) => p.group === group)
export type ChapterInfo = (typeof lessons.chapters)[number]
