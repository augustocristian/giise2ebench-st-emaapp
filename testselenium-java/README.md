# EmaApp test suite (Selenium + Java)

End-to-end suite for **EmaApp** with Java 17, JUnit 5 and Selenium 4 (Selenium Manager fetches the driver; the
browser lifecycle is handled by [Selema](https://github.com/javiertuya/selema)). It currently holds the login test
([`TestLogin`](src/test/java/es/uniovi/emaapp/e2e/functional/tests/e2e/TestLogin.java)), the same scenario as in the other
three suites.

## Requirements

Java JDK 17+, Maven 3.x, Google Chrome and a running SUT (client on `http://localhost`): `deploy.sh` / `deploy.ps1`
from the repository root.

## Run

```bash
cd testselenium-java
mvn test                       # visible browser
mvn test -Dheadless=true       # headless
SUT_URL=http://host mvn test   # other URL (env var or -DSUT_URL > test.properties > default)
```

Reports: `target/local/surefire-reports/` (or `target/<TJOB_NAME>/...` when `-DTJOB_NAME` is given); logs in
`target/testlogs/`.

## Layout

| Path | Contents |
|---|---|
| `common/` | `BaseLoggedClass` (browser lifecycle and base URL), `Accounts` (seed accounts), `ElementNotFoundException` |
| `pages/` | Page Object Model: `BasePage`, `LoginPage`, `HomePage` |
| `utils/` | `Waiter` (explicit waits), `Click` (resilient click) |
| `tests/e2e/TestLogin` | The E2E test |
| `src/test/resources/test.properties` | `FRONTEND_URL`, `HEADLESS_BROWSER` |

EmaApp has no `data-testid`: the page objects locate the elements by their ids.
