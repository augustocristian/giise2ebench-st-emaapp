# CLAUDE.md — giise2ebench-st-emaapp

## Project overview

This repository packages **EmaApp** — a water infrastructure management app (citizens, employees and administrators of the
municipal water company of Gijón) — as a **System Under Test (SUT)** together with four independent, parallel E2E suites
written against it. They implement the **same scenarios** with different technologies; for now each one holds a single test,
the login of a citizen (`user1@mail.es`).

```
giise2ebench-st-emaapp/
├── sut/                 # The SUT (git-ignored for now, see below): emaapp-auth, emaapp-backend, emaapp-frontend, docker-compose.yml
├── testselenium-java/       # Java 17 + JUnit 5 + Selenium 4 + Selema (Maven)
├── testcypress-js/          # JavaScript + Cypress (npm)
├── testplaywright-csharp/   # C# (.NET 8) + NUnit + Microsoft.Playwright
├── testpuppeteer-python/    # Python 3.12 + pytest + Puppeteer through a Node bridge (bridge/)
├── docs/                # Functional requirements (ES/EN) — still a TO-DO
├── img/                 # README images: hero (SVG) and logos
├── deploy.sh / deploy.ps1   # Build and start the SUT with Docker Compose (down / -Down to stop)
└── .github/             # ci.yml, composite action start-sut, scripts/test_summary.py, dependabot.yml
```

All suites assume the SUT is already running; none of them starts it.

## The SUT

- `emaapp-frontend` (port 80): TypeScript + Bootstrap 5, hash router (`#/login`, `#/my-route`...), no framework. Served by a
  Node `server.mjs` that proxies `/emaapp/api/*` to the backend. Login and register go **directly** to `emaapp-auth` on
  `<same host>:9000`, so the browser must reach the stack as `localhost`.
- `emaapp-backend` (8080): Java 25 + Spring Boot, H2 in memory, reseeded on every start. Health: `/actuator/health`.
- `emaapp-auth` (9000): Rust (Axum). Owns credentials and JWTs; locks an account after three failed attempts (lifted by
  the next successful login).
- Seed users: `admin@mail.es`/`admin`, `emp1..emp6@mail.es`/`emp1..emp6`, `user1..user5@mail.es`/`user1..user5`.
- The JWT is kept in `localStorage` (`emaapp.jwt`), the language in `emaapp.language` (default `en`).
- `sut/` is listed in `.gitignore` because it has not been uploaded yet. **Remove that entry when it is committed**; until
  then the CI build jobs (which build `sut/`) cannot work.

## Conventions for the suites

- **No `data-testid` exists.** Elements are located by id: `#loginForm`, `#email`, `#password`, `#loginForm button[type=submit]`,
  `#alert .alert`, `#greeting` (menu greeting `Hello <name> (<ROLE>)`), `#logoutButton`, `#navLogin`.
- **Page Object Model everywhere**, with the same names: `LoginPage`, `HomePage` (+ `BasePage` where the language has one).
  Selenium, Playwright and Puppeteer have a `BaseLoggedClass` base test class; Cypress uses a `loginAs` command.
- **Viewport matters:** below 992 px Bootstrap collapses the menu and hides `#logoutButton`. Selenium headless uses a
  1366x900 window; Playwright (1280x720) and Puppeteer's defaults are wide enough.
- **Base URL** comes from `SUT_URL`, then the suite's own default (`http://localhost`).
- **A single instance is shared by the seeded users**: run one suite at a time, or give each its own instance (CI does).
- Keep the four suites equivalent: when a scenario is added to one, add it to the others with the same name and meaning.
- **Test case IDs live only in the coverage matrix.** Every test case gets an ID of the form `XX-NN` (two capital letters
  for the test class or feature, two digits for the order inside it, e.g. `LG-01`) as an internal reference in
  `docs/coverage-matrix.md`. The ID must **not** appear in the test code (not in method or function names, not in
  `@DisplayName`, `[Description]`, `it()` titles, docstrings or comments): the test is identified by its name, which is
  the same, or equivalent, in the four suites. Never reuse an ID; a new test case gets the next free number.
- **Every test case is in `docs/coverage-matrix.md`**, one row per ID with the columns `ID | Test name | requirements`:
  the ID is followed by one emoji link per suite (☕ Selenium, 🎭 Playwright, 🌲 Cypress, 🐍 Puppeteer) pointing to the test,
  the test name is the one of the Selenium suite, and each requirement (user story) the test checks is marked with ●. When
  a test case is added, removed, merged, renamed, skipped or un-skipped, update the four suites and the matrix
  in the same change.

## Commands

```bash
./deploy.sh            # or .\deploy.ps1   — build + start the SUT (http://localhost/)
./deploy.sh down       # or .\deploy.ps1 -Down

cd testselenium-java      && mvn test -Dheadless=true
cd testcypress-js         && npm ci && npx cypress run --browser chrome      # npm run lint
cd testplaywright-csharp  && dotnet build && dotnet test                      # dotnet format --verify-no-changes
cd testpuppeteer-python   && pip install . && python -m pytest                # python -m flake8
```

Cypress from a VS Code terminal needs `unset ELECTRON_RUN_AS_NODE` (PowerShell: `Remove-Item Env:ELECTRON_RUN_AS_NODE`).
If port 8080 is taken on the host (another benchmark stack), start the SUT with a compose override that remaps only the
backend port: the suites need just `:80` and `:9000`.

## CI/CD (`.github/workflows/ci.yml`)

Stages, each gated by `needs:`: (1) backend `mvn verify`, client type-check, auth build, suite lint → (2) Sonar (skipped
without `SONAR_TOKEN` and for Dependabot) → (3) images built once, one matrix leg per service (`emaapp-auth`,
`emaapp-backend`, `emaapp-frontend`), shared as `image-<service>` artifacts → (4) the four E2E jobs in parallel, each with
its own SUT started by `.github/actions/start-sut` (no rebuild) → (5) publish to GHCR on `main` and `v*` tags. A `gate` job
skips pushes to branches that already have an open PR. Every E2E job writes a summary with `scripts/test_summary.py`.

## Things worth knowing

- `img/hero-emaapp.svg` is generated from the running app with the TEW README capture scripts (Chrome to PDF to SVG). Do not
  hand-edit it; like the other demonstrators, the README shows only the hero, no screenshot gallery.
- `docs/systemrequirements_es.md` holds the business user stories (Novex format); `systemrequirements_en.md` is still a TO-DO placeholder.
- `CITATION.cff` and the citation sections of the README contain TODO fields to complete.
- Keep this file accurate: update it when the layout, commands or conventions change, and do not describe what cannot be
  verified in the repository.
