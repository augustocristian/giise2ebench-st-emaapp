# EmaApp test suite (Cypress + JavaScript)

End-to-end suite for **EmaApp** written with Cypress and JavaScript. It currently holds the login test
([`cypress/e2e/login.cy.js`](cypress/e2e/login.cy.js)), the same scenario as in the other three suites.

## Prerequisites

- Node.js 22 or newer (`.nvmrc` pins `22`).
- Google Chrome (the tests run with `--browser chrome`).
- A running SUT (client on `http://localhost`, auth on `:9000`, backend on `:8080`). The suite does not start it; use
  `deploy.sh` / `deploy.ps1` from the repository root.

## Install and run

```bash
cd testcypress-js
npm ci
npx cypress run --browser chrome      # headless
npx cypress open                      # interactive mode
npm run lint
```

If Cypress fails to start with `bad option` from a VS Code terminal, run `unset ELECTRON_RUN_AS_NODE` first (PowerShell:
`Remove-Item Env:ELECTRON_RUN_AS_NODE`).

## Configuration

| Setting | Default | Purpose |
|---|---|---|
| `SUT_URL` | `http://localhost` | Base URL of the client (`baseUrl`) |
| `CI` | unset | When set, one JUnit XML per spec is written to `results/` (gitignored) |

## Layout

| Path | Contents |
|---|---|
| `cypress/e2e/login.cy.js` | The E2E spec |
| `cypress/support/pages/` | Page objects (`LoginPage`, `HomePage`) |
| `cypress/support/commands.js` | Custom commands (`cy.loginAs`) |
| `cypress/fixtures/users.json` | Seed accounts (`user1`, `emp1`, `admin`) |

EmaApp has no `data-testid`: the elements are located by their ids (`#loginForm`, `#email`, `#password`, `#greeting`,
`#logoutButton`).
