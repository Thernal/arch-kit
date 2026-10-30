# arch-kit — rules for agents

arch-kit is a **kit**: reusable Compose Multiplatform code that applications copy — renamed into their own
package — with `skillctl.sh kit install arch-kit` (the skill-manager skill, `Thernal/knowledge`), and later
merge changes from with `kit update`. What they copy is listed in `kit.yml`: the modules `core/domain`, `core/event/api`, `core/event/impl`, `core/event/wiring` ….
Everything committed to `main` reaches every app that takes the next update, so this file's first rule is
about delivery.

## Delivering a change

- **Nothing reaches `main` without a green `./gradlew build`** — every target, the tests on the JVM host
  and the iOS simulator, Detekt. Check Gradle's own exit code (`./gradlew build && git commit …`), never
  through a pipe: `./gradlew … | tail && git commit` checks `tail`. A failing test is fixed, never skipped.
- Git conventions, attribution (off here) and branches: `.agents/workspace.md`. A breaking change to what
  apps use is `feat!:`/`refactor!:` with a `Migration:` paragraph — apps merge the kit's files, never their
  own call sites.
- Detekt fails the build on any finding. `./gradlew build -PdetektAutoCorrect=true` fixes formatting;
  the rest is fixed by hand (named arguments, braces on every branch, `is`-prefixed booleans, block bodies).
  A `@Suppress` names the rule and says why, on the narrowest element.

## Writing code here

- **No `api(...)`** (epic D24): a module declares everything it uses; nothing is re-exported.
- **Rename-safe.** An app's copy is renamed textually (`kit.yml`: package, module, alias). Write the
  package prefix whole, never split or as a regex fragment; `libs.plugins.<alias>.` literally; and keep the
  kit's name out of any string an install does not rename (resource names, authorities, cache paths).
- `api`/`impl` code lives in `data`, `domain` or `presentation` packages — a module named after its layer
  (`core/presentation/api`) holds its code directly, never in that layer's package again — and layers
  point inwards (the kit's own Detekt rules). `wiring` holds Metro binding containers only.
- Kotlin nests block comments: never write `/*` inside KDoc (`image/*`, `ios/*.swift`).
- Every module that changes what apps copy updates `kit.yml` in the same change: `code`, `surface`,
  `requires`.

## Documentation

| File | Holds | Update when |
|---|---|---|
| `README.md` | what the kit does, its layout, how it is built | anything a user of the kit sees changes |
| `core/README.md` | why each part has its shape | a decision or trade-off changes |
| `core/domain/README.md` | how to use it, task by task | the contract changes |
| `core/event/api/README.md` | how to use it, task by task | the contract changes |
| `core/presentation/api/README.md` | how to use it, task by task | the contract changes |
| `docs/todos/` | open questions, one file each | a question opens or is decided (then delete it) |
| `skills/arch-kit` | the same for an agent in an app that took the kit | the public surface changes — `kit status` flags a skill older than the surface (LAG) |
| `skills/arch-kit/references/mvi/` | the architecture — guide, cookbook, migrations, reference — inside the skill, so an agent in an app has the level rules | a rule, a level line or a case changes |
| `kit.yml` | what an app copies and what its build must provide | a module, file part or requirement changes |
| `evals/<skill>/` | one to three cases per skill, each failing without the skill and passing with it (knowledge `docs/SKILLS.md`) | the skill changes; a run on a new model appends a row |

The skill's frontmatter has to load in Claude Code and in Codex alike (knowledge `docs/SKILLS.md`): a
`description` of at most 1024 characters — 600–900 in practice, since an app's renamed package can
lengthen it and every installed skill shares one context budget — valid YAML (no `": "` or `" #"` in a
plain one-line description; write `—`), and only the keys `name` and `description`. skill-manager warns
in an app whose copy breaks this; the fix is made here.

Docs are read in place by apps (`knowledgectl.sh kit arch-kit read <path>`), never copied. When `kit.yml`
or `README.md` changes, the knowledge card `kits/arch-kit.md` in `Thernal/knowledge` needs its `card_sha`
bumped (`scripts/check-corpus.py --kits` says so).
