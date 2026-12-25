export const meta = {
  name: 'batch-audit',
  description: 'Independent audit: quiz auditor and lexicographer with online sources, then a skeptic arbiter',
  phases: [{ title: 'Audit' }, { title: 'Arbitrate' }],
}
// args: {root, sets: [...]}
const q = `${args.root}/scripts/validate/quiz_review`
const go = (f, s) => `Read ${q}/prompts/${f} and carry it out for set ${s}. The set's folder is ${q}/_work/${s}. Open no other project files.`
return await pipeline(args.sets,
  s => parallel([
    () => agent(go('auditor_deep.md', s), { label: `audit:${s}`, phase: 'Audit' }),
    () => agent(go('lexicographer.md', s), { label: `lex:${s}`, phase: 'Audit' }),
  ]),
  (r, s) => agent(go('skeptic.md', s) + (r.every(Boolean) ? '' : ' One of the two input files may be missing; say so in the final message.'), { label: `arbiter:${s}`, phase: 'Arbitrate' })
    .then(a => ({ set: s, audit: r, arbiter: a })))
