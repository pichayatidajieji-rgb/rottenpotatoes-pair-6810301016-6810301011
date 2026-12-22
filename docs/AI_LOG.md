# AI_LOG

# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-14 | pichayatidajieji-rgb and SuppanartP | Instructor sample draft (1.2_sample_draft_reply.md) and Gemini | Draft implementation of `findByRating(Rating)`, 2 JUnit tests, Javadoc rewrite, `@see` cross-reference suggestion, and step-by-step review/verification guidance | 4 tests from the Javadoc, 3 red on the draft; mutant caught; `./mvnw -B verify` green | rejected the body and null test; kept 1 test and the `@see` idea |
| 2026-12-22 | SuppanartP (with pichayatidajieji-rgb) | Claude Code (Claude Sonnet 5.5) — `l5-draft_sample.md` | Draft `MoviesController` (`index`, `newForm`, `create`) | 3 slice tests red -> green; live check found `404` on `/movies/1` and only `-- choose --` on `/movies/new`; added 2 red tests then fixed | kept `index`, `newForm`, `create` after review; added `show` and `@ModelAttribute("ratings")` |