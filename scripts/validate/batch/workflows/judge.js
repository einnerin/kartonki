export const meta = {
  name: 'batch-judge',
  description: 'Blind judge solves the quizzes of each set (recheck.json)',
  phases: [{ title: 'Judge' }],
}
// args: {root, sets: [...]}
const q = `${args.root}/scripts/validate/quiz_review`
return await parallel(args.sets.map(s => () => agent(
  `Read ${q}/prompts/judge.md and carry it out for one set, folder ${q}/_work/${s}. Open no other files. Judge every item yourself; no scripts except for writing and validating the JSON.`,
  { label: `judge:${s}`, phase: 'Judge' })))
