[![CI/CD Pipeline](https://github.com/augustocristian/giise2ebench-st-emaapp/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/augustocristian/giise2ebench-st-emaapp/actions/workflows/ci.yml?query=branch%3Amain) [![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=augustocristian_giise2ebench-st-emaapp&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=augustocristian_giise2ebench-st-emaapp)

# giise2ebench-st-emaapp

<p align="center"><img src="img/hero-emaapp.svg" alt="emaapp water points map on a desktop browser and a phone" width="900"/></p>

EmaApp is a water infrastructure management platform that enables to monitor and maintain the water supply network of
Gijón: citizens consult the fountains and keep their favourites, employees inspect their route, open incidents, take
measurements and request leave, and administrators manage routes, teams and incident assignment. This repository is its
test benchmark: the same end-to-end scenario, written with four tools and run against the same system.

## Structure

| Folder | Contents |
|---|---|
| [`sut/`](sut) | The EmaApp application: Rust authentication service (`emaapp-auth`), Spring Boot backend (`emaapp-backend`) and TypeScript + Bootstrap client (`emaapp-frontend`), with its `docker-compose.yml`. **Not uploaded yet (git-ignored)** |
| [`selenium-java/`](selenium-java) | E2E suite with Java + JUnit 5 + Selenium |
| [`cypress-js/`](cypress-js) | The same suite with JavaScript + Cypress |
| [`playwright-csharp/`](playwright-csharp) | The same suite with C# + NUnit + Playwright |
| [`puppeteer-python/`](puppeteer-python) | The same suite with Python + pytest + Puppeteer (through a Node bridge) |
| [`docs/`](docs) | The functional requirements of EmaApp, in [English](docs/userrequirements_en.txt) and [Spanish](docs/userrequirements_es.txt) (TO-DO: pending) |
| [`img/`](img) | Hero image and screenshots of this README |
| [`.github/`](.github) | CI/CD workflow, the composite action that starts the SUT, the test-summary script and Dependabot |

At the root, [`deploy.sh`](deploy.sh) / [`deploy.ps1`](deploy.ps1) build and start the SUT.

For now every suite holds **one test**, the login of a citizen (`user1@mail.es`): it opens `#/login`, signs in and checks
that the menu greets the user with the name and the role, shows the logout button and no longer shows the login link.
The scenarios will grow from here; each suite README documents its own layout.

---

## Deployment

The SUT is three services started with Docker Compose from [`sut/docker-compose.yml`](sut/docker-compose.yml) (project
`emaapp`). Requirements: Docker with Compose.

| Service | Stack | Port |
|---|---|---|
| `frontend` | TypeScript + Bootstrap 5 + Leaflet, served by a Node server that proxies `/emaapp/api/*` to the backend | `80` |
| `backend` | Java 25 + Spring Boot 4, H2 in memory (reseeded on every start) | `8080` |
| `auth` | Rust (Axum): credentials, JWT, lockout after three failed attempts | `9000` |

From the repository root:

```bash
./deploy.sh             # Windows: .\deploy.ps1   builds, starts and waits until the SUT answers
./deploy.sh down        # Windows: .\deploy.ps1 -Down   stops and removes the containers
```

The client is then at <http://localhost/>. The client calls the authentication service on `<its own host>:9000`, so the
browser must reach the stack as the same host (`localhost`). Without Docker, `sut/deploy-local.ps1` builds and runs the
three services as local processes (see [`sut/README.md`](sut/README.md)).

**Test users.** The backend seeds its sample data on every start (nothing is persisted):

| Role | E-mail / password |
|---|---|
| `ADMIN` | `admin@mail.es` / `admin` |
| `EMPLEADO` | `emp1@mail.es` … `emp6@mail.es` / `emp1` … `emp6` |
| `USUARIO` | `user1@mail.es` … `user5@mail.es` / `user1` … `user5` |

> The authentication service locks an account after three failed attempts, and the lock is lifted by the next
> successful login. The suites share the seeded users, so run one suite at a time against the same instance (CI gives
> each suite its own instance).

### Screenshots

| | Desktop | Mobile |
|---|---|---|
| Login | <img src="img/captura-login-escritorio.svg" alt="Login form" width="520"/> | <img src="img/captura-login-movil.svg" alt="Login form on mobile" width="150"/> |
| Water points map (citizen) | <img src="img/captura-mapa-usuario-escritorio.svg" alt="Water points map of a citizen" width="520"/> | <img src="img/captura-mapa-usuario-movil.svg" alt="Water points map on mobile" width="150"/> |
| My route (employee) | <img src="img/captura-mi-ruta-escritorio.svg" alt="My route of an employee" width="520"/> | <img src="img/captura-mi-ruta-movil.svg" alt="My route on mobile" width="150"/> |
| Incidents (administrator) | <img src="img/captura-incidencias-admin-escritorio.svg" alt="Incidents of the administrator" width="520"/> | <img src="img/captura-incidencias-admin-movil.svg" alt="Incidents on mobile" width="150"/> |
| Routes (administrator) | <img src="img/captura-rutas-admin-escritorio.svg" alt="Route administration" width="520"/> | <img src="img/captura-rutas-admin-movil.svg" alt="Route administration on mobile" width="150"/> |

The screenshots are vector SVGs generated from the running application with the README capture scripts of the TEW course
(Chrome through Playwright, to PDF, to SVG with `pdftocairo`).

---

## Running the Tests

The suites run against the running SUT (see [Deployment](#deployment)). All of them read the application URL from
`SUT_URL` (default `http://localhost`).

### Selenium + Java

Requirements: JDK 17+, Maven and Chrome.

```bash
cd selenium-java
mvn test -Dheadless=true
```

Details in [`selenium-java/README.md`](selenium-java/README.md).

### Cypress + JavaScript

Requirements: Node.js 22 and Google Chrome.

```bash
cd cypress-js
npm ci
npx cypress run --browser chrome
npx cypress open                      # interactive mode
npm run lint
```

JUnit files (one per spec) are written to `cypress-js/results/` when `CI` is set. If Cypress fails to start with
`bad option` from a VS Code terminal, run `unset ELECTRON_RUN_AS_NODE` first (PowerShell:
`Remove-Item Env:ELECTRON_RUN_AS_NODE`). More details in [`cypress-js/README.md`](cypress-js/README.md).

### Playwright + C#

Requirements: .NET SDK 8 and PowerShell 7 (`pwsh`).

```bash
cd playwright-csharp
dotnet build
pwsh bin/Debug/net8.0/playwright.ps1 install --with-deps chromium    # once: downloads the browser
dotnet test
HEADED=1 dotnet test                                                  # watch the browser
dotnet format --verify-no-changes                                     # style check, also run by CI
```

More details in [`playwright-csharp/README.md`](playwright-csharp/README.md).

### Puppeteer + Python

Requirements: Python 3.12+, Node.js 22.12+ and Google Chrome. Puppeteer runs in a small Node bridge driven by the Python
client; the system Chrome is used, no browser is downloaded.

```bash
cd puppeteer-python
(cd bridge && PUPPETEER_SKIP_DOWNLOAD=true npm ci)
pip install .
python -m pytest -m bridge        # smoke tests of the bridge (they open the login view of the SUT)
python -m pytest -m e2e           # the E2E test
python -m pytest                  # everything
HEADED=1 python -m pytest         # watch the browser
```

Output: JUnit XML in `results/puppeteer.xml`, coverage in `coverage.xml`, logs in `logs/pytest.log`, and a screenshot plus
the browser console errors of every failed test. More details in [`puppeteer-python/README.md`](puppeteer-python/README.md).

### Continuous Integration and Delivery

The pipeline ([`.github/workflows/ci.yml`](.github/workflows/ci.yml)) runs on every pull request, on pushes to branches
without an open pull request (so a change is built once), on `main` and on `v*` tags. Each stage starts when the previous
one is green:

1. **SUT tests and lint of the suites, in parallel.** Backend `mvn verify` with JaCoCo, client type-check and auth build;
   Cypress (ESLint), Playwright C# (build and `dotnet format`) and Puppeteer Python (flake8 and a syntax check of the bridge).
2. **Static analysis.** SonarCloud, with the backend coverage (skipped with a warning when `SONAR_TOKEN` is not
   configured, and for Dependabot).
3. **Build, once.** One matrix leg per service (`auth`, `backend`, `frontend`) builds its image with `sut/docker-compose.yml`
   and shares it as an artifact.
4. **System tests, in parallel.** Selenium, Cypress, Playwright and Puppeteer, each on its own runner with **its own
   instance** of the SUT, started by the composite action [`.github/actions/start-sut`](.github/actions/start-sut/action.yml)
   from the shared images (no rebuild).
5. **Publish** (`main` and tags only). The images are pushed to `ghcr.io/<owner>/<repository>/{auth,backend,frontend}` tagged
   `<sha>`, `latest` and the version, only once every suite has passed.

Each system-test job writes a **test summary** (totals, per-class table and failing tests) to the *Summary* tab of the
run, built by [`.github/scripts/test_summary.py`](.github/scripts/test_summary.py) from the JUnit/TRX reports, and uploads
its reports; the SUT logs are uploaded when a job fails.
[Dependabot](.github/dependabot.yml) updates the dependencies of the four suites and the GitHub Actions weekly.

> The workflow builds `sut/`, which is git-ignored for now: until it is committed, the build jobs fail on CI.

## Cite us

### E2E benchmark

If you use this benchmark, please cite it as below (the same metadata is in [`CITATION.cff`](CITATION.cff)):

> Augusto, C., et al. (TODO: year). *TODO: article title*. TODO: journal, TODO: volume(TODO: issue), TODO: pages. https://doi.org/TODO

```bibtex
@article{TODO_AugustoE2EBenchmark,
  author  = {Augusto, Cristian and TODO},
  title   = {TODO},
  journal = {TODO},
  year    = {TODO},
  volume  = {TODO},
  number  = {TODO},
  pages   = {TODO},
  doi     = {TODO}
}
```

> TODO: placeholder until the article is published; replace every `TODO` field (authors, title, venue, year, DOI).

### System under test (EmaApp)

The SUT does not ship a `CITATION.cff`, so please cite the EmaApp repository (TO-DO: confirm the final URL once the SUT is published):

> TO-DO. *emaapp* [Computer software]. https://github.com/giis-uniovi/retorch-st-emaapp

```bibtex
@software{emaapp,
  author  = {TO-DO},
  title   = {{EmaApp: a platform for the water infrastructure management}},
  url     = {https://github.com/giis-uniovi/retorch-st-emaapp}
}
```

> TODO: placeholder entry, not confirmed with the authors of the SUT. Complete it (full author list, year, version, repository URL and license).

---

<p align="center">
  <a href="https://giis.uniovi.es/"><img src="img/giis-footer.svg" alt="GIIS - Software Engineering Research Group, University of Oviedo" height="28"/></a>
</p>
