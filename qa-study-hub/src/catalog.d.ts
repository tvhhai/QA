declare module 'virtual:lessons' {
  type Summary = {
    path: string
    sections: { id: string; title: string; exercises: { id: string; title: string }[] }[]
  }
  const data: {
    chapters: (Omit<import('./types').Chapter, 'sections' | 'files'> & Summary)[]
    pages: (Omit<import('./types').DocPage, 'sections' | 'intro'> & Summary)[]
  }
  export default data
}
declare module 'virtual:search' {
  const hits: import('./types').SearchHit[]
  export default hits
}
