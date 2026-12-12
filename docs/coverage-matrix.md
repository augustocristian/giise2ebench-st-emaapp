# Coverage matrix

Test suites: ☕ Selenium (Java), 🎭 Playwright (C#), 🌲 Cypress (JavaScript), 🐍 Puppeteer (Python). Each emoji next to a test case opens that test in the corresponding suite.

Which test case covers which user story (the columns are the 16 stories of [`systemrequirements_es.md`](systemrequirements_es.md), numbered in document order). ● = the test case checks the story. The ID is only a reference used in this matrix (it does not appear in the test code); the test is identified by its name, which is the one of the Selenium + Java suite, and the other suites implement the same test case.

Stories: **US01** Query the nearby water points, **US02** Register, **US03** Log in and log out, **US04** Manage favourite water points, **US05** Consult the assigned route, **US06** Open an incident, **US07** List assigned incidents, **US08** Manage the status of incidents, **US09** Comment on an incident, **US10** Add a measurement to a water point, **US11** Request leave and holidays, **US12** View requested leave, **US13** Consult the water points (administrator), **US14** Create/delete routes, **US15** Create/delete teams, **US16** Assign an incident.

| ID | Test name | US01 | US02 | US03 | US04 | US05 | US06 | US07 | US08 | US09 | US10 | US11 | US12 | US13 | US14 | US15 | US16 |
|---|---|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|
| LG-01&nbsp;[☕](../testselenium-java/src/test/java/es/uniovi/emaapp/e2e/functional/tests/e2e/TestLogin.java#L14)&nbsp;[🎭](../testplaywright-csharp/Tests/E2E/TestLogin.cs#L11)&nbsp;[🌲](../testcypress-js/cypress/e2e/login.cy.js#L9)&nbsp;[🐍](../testpuppeteer-python/tests/e2e/test_login.py#L7) | A user logs in and the menu reflects the session |  |  | ● |  |  |  |  |  |  |  |  |  |  |  |  |  |

LG-01 covers only the login half of US03 (logging out is not checked yet). Stories without any test: every story except US03.

> Keep this matrix in step with the tests: any change to the test cases (add, remove, merge, rename, skip or un-skip) must be reflected here.
