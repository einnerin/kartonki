export const meta = {
  name: 'batch-options',
  description: 'New fill-in-the-blank options of comparable difficulty, one author per set',
  phases: [{ title: 'Write' }],
}
// args: {root, sets: [...]}; перед запуском options.py make, после — options.py apply
const v = `${args.root}/scripts/validate`
return await parallel(args.sets.map(s => () => agent(
  `Read ${v}/batch/prompts/options.md and do that task for set ${s}. Repository root: ${args.root}. The set's folder: ${v}/quiz_review/_work/${s}.`,
  { label: `options:${s}`, phase: 'Write' })))
