export const meta = {
  name: 'batch-plan',
  description: 'Recompose word sets: one planner per topic group, then an independent critic',
  phases: [{ title: 'Plan' }, { title: 'Critique' }],
}
// args: {root, batch, groups: [...]}
const { root, batch, groups } = args
const dir = `${root}/scripts/validate/batch`
const ctx = g => `Repository root: ${root}. Batch name: ${batch}; batch folder: ${dir}/_work/${batch}. Group: ${g}.`
return await pipeline(groups,
  g => agent(`Read ${dir}/prompts/planner.md and do that task. ${ctx(g)}`, { label: `plan:${g}`, phase: 'Plan' }),
  (r, g) => agent(`Read ${dir}/prompts/planner.md. ${ctx(g)} Another expert wrote plan_${g}.json by those rules. You are an independent critic: an experienced American teacher of Russian speakers. Go set by set, reading the actual words (ids are resolved in in_${g}.tsv). Look for: words that do not fit the theme or topic; words not worth learning, names, trivia; dropped words that were useful; a general word among its own particulars; confusable or same-root words in one set; new words with a wrong expected rarity, wrong Russian translation, or a British form; missing everyday words of the topic (missing_words.txt); wrong or vague descriptions. FIX what is really wrong in the plan file, keep everything that is fine, and run the plan check until 0 errors. Final message: what you changed and why, and the list of sets (id, topic, level, description).\n\nPlanner's report:\n${r}`, { label: `critic:${g}`, phase: 'Critique' }))
