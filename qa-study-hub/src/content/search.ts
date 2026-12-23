import { practiceAll } from '@/features/interview/catalog'
import { roadmapSearch } from './roadmap'
import type { SearchHit } from '@/types'
import hits from 'virtual:search'
export function searchIndex(): SearchHit[] {
  return [
    ...roadmapSearch(),
    ...practiceAll.map((q) => ({
      kind: 'interview' as const,
      parentId: q.groupId,
      parentTitle: 'Phỏng vấn · ' + q.topic,
      sectionId: q.id,
      title: q.en,
      text: [
        q.vi,
        q.answer,
        q.translation,
        ...q.words.flat(),
        q.script.q,
        q.script.tag,
        ...q.script.variants.flatMap((v) => [v.en, v.vi]),
      ].join(' '),
    })),
    ...hits,
  ]
}
