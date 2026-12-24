export const meta = {
  name: 'batch-write',
  description: 'Per set: author, two independent critics, senior editor',
  phases: [{ title: 'Write' }, { title: 'Criticize' }, { title: 'Edit' }],
}
// args: {root, batch, sets: [...]}
const { root, batch, sets } = args
const dir = `${root}/scripts/validate/batch`
const go = (f, s) => `Read ${dir}/prompts/${f} and do that task for set ${s}. Repository root: ${root}. Batch name: ${batch}; <batch> = ${dir}/_work/${batch}.`
return await pipeline(sets,
  s => agent(go('writer.md', s), { label: `write:${s}`, phase: 'Write' }),
  (w, s) => parallel([
    () => agent(go('critic_en.md', s), { label: `critic-en:${s}`, phase: 'Criticize' }),
    () => agent(go('critic_ru.md', s), { label: `critic-ru:${s}`, phase: 'Criticize' }),
  ]).then(c => ({ w, c })),
  (p, s) => agent(go('editor.md', s) + (p.c.every(Boolean) ? '' : ' One critic file may be missing; then do that critic\'s checks yourself.'), { label: `edit:${s}`, phase: 'Edit' })
    .then(e => ({ set: s, writer: p.w, critics: p.c, editor: e })))
