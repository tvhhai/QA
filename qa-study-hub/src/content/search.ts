import interview from './interview.json'
import { roadmapSearch } from './roadmap'
import type { SearchHit } from '@/types'
import hits from 'virtual:search'
export function searchIndex(): SearchHit[] {
  return [
    ...roadmapSearch(),
    ...interview.flatMap((t) =>
      t.questions.map((q) => ({
        kind: 'interview' as const,
        parentId: t.id,
        parentTitle: 'Phỏng vấn · ' + t.title,
        sectionId: t.id + '-' + q.key,
        title: q.en,
        text: [q.vi, q.answer, q.translation, ...q.words.flat()].join(' '),
      })),
    ),
    ...hits,
  ]
}
