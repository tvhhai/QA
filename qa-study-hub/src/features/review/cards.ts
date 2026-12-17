import source from '@/content/review.md?raw'

export const cards = source
  .trim()
  .split(/^## /m)
  .slice(1)
  .map((chunk) => {
    const [header, ...body] = chunk.trim().split(/\r?\n/)
    const [id, topic, question] = header.split(' | ')
    return { id, topic, question, answer: body.join('\n') }
  })
export const topics = [...new Set(cards.map((c) => c.topic))]
