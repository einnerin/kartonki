export const meta = {
  name: 'batch-rate',
  description: 'Three independent blind raters score the difficulty of new words',
  phases: [{ title: 'Rate' }],
}
// args: {root, batch}
const d = `${args.root}/scripts/validate/rarity`
return await parallel(['A', 'B', 'C'].map(m => () => agent(
  `Read ${d}/rating_rules.md and ${d}/_work/${args.batch}/in.tsv (UTF-8). Rate every item with Method ${m}. Write ${d}/_work/${args.batch}/${m.toLowerCase()}.txt. Open no other files. The rules are strict: judge each item yourself, no heuristics, no lookups. Before finishing check that every id is present exactly once. Final message: the distribution of values and the items with flags N or X.`,
  { label: `rate:${m}`, phase: 'Rate' })))
