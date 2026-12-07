# EmaApp test suite (Puppeteer + Python)

End-to-end suite for **EmaApp** with Python 3.12+, pytest and Puppeteer. Puppeteer runs in a small Node bridge
([`bridge/`](bridge)) driven by the Python client in [`src/browser/`](src/browser); the system Chrome is used, no
browser is downloaded.

## Requirements

| Tool | Purpose |
|---|---|
| Python 3.12+ | Test runner (pytest) |
| Node.js 22.12+ | Puppeteer bridge |
| Google Chrome | Browser (or `PUPPETEER_EXECUTABLE_PATH`) |
| The SUT running | `./deploy.sh` / `.\deploy.ps1` at the repository root (client on `http://localhost`) |

## Run

```bash
cd testpuppeteer-python
(cd bridge && PUPPETEER_SKIP_DOWNLOAD=true npm ci)
pip install .
python -m pytest -m bridge        # smoke tests of the bridge (need the SUT: they open the login view)
python -m pytest -m e2e           # the E2E tests
python -m pytest                  # everything
HEADED=1 python -m pytest         # watch the browser
```

| Variable | Meaning |
|---|---|
| `SUT_URL` | Base URL of the client (default `http://localhost`, see `resources/test.properties`) |
| `HEADED` | `1` shows the browser |
| `PUPPETEER_EXECUTABLE_PATH` | Chrome binary to use |
| `BROWSER_ARGS` | Extra Chrome flags (e.g. `--no-sandbox` on CI) |

Output: JUnit XML in `results/puppeteer.xml`, coverage in `coverage.xml`, logs in `logs/pytest.log`, and a screenshot
plus the browser console errors of every failed test in `reports/screenshots/`.

## Layout

| Path | Contents |
|---|---|
| `src/browser/` | Python client of the bridge (`Browser`, `Page`, `Locator`) |
| `src/common/` | Configuration, base test class and the seed accounts |
| `src/pages/` | Page objects (`BasePage`, `LoginPage`, `HomePage`) |
| `tests/e2e/test_login.py` | The E2E test: `TestLogin.test_user_login` |
| `tests/bridge/` | Smoke tests of the Python-Node bridge |

EmaApp has no `data-testid`: the page objects locate the elements by their ids (`#loginForm`, `#email`, `#password`,
`#greeting`, `#logoutButton`).
