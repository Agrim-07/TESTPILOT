# TestPilot

A QA automation framework in Java that tests two public practice applications:
**SauceDemo** (web UI, Selenium) and **RESTful Booker** (REST API, REST Assured), with CI on GitHub Actions
and a public Allure report.

**Live test report:** https://agrim-07.github.io/TESTPILOT/ (rebuilt by CI on every change to `main`)

## Problem statement
Manual checks of a web shop and a booking API are slow and easy to skip. TestPilot automates them so every change
is verified in minutes, shows evidence (reports, screenshots, request/response logs), and is structured so new
tests are cheap to add without breaking existing ones.

## Features
- **UI tests** with Selenium WebDriver, TestNG and the Page Object Model (login, products, cart, checkout, confirmation).
- **API tests** with REST Assured: CRUD, authentication, negative cases, JSON schema validation, header checks.
- **Data-driven tests** (JSON test data and TestNG data providers).
- **Browser choice** by configuration (Edge default locally, Chrome headless in CI); thread-safe WebDriver for parallel runs.
- **Allure reports** with steps, screenshots on UI failure and request/response evidence for API calls.
- **GitHub Actions**: push, pull request, manual and weekly runs; separate UI and API jobs; report published to GitHub Pages.
- **Postman collection** (14 requests with test scripts) and **manual test documentation** (plan, 33 cases, exploratory charters, bug template).

## Tech stack
Java 21 · Maven · Selenium 4 · TestNG · REST Assured · Jackson · Allure · Log4j2 · GitHub Actions · Postman

## Architecture
```mermaid
flowchart TD
    T[Tests: ui / api<br/>what is verified] --> P[Page objects<br/>pages]
    T --> C[API clients<br/>clients]
    P --> U[UiActions<br/>explicit waits]
    U --> D[DriverManager<br/>ThreadLocal WebDriver]
    D --> F[DriverFactory<br/>Edge / Chrome / Firefox]
    C --> S[ApiSpecs<br/>base URI, headers, filters]
    C --> M[models<br/>Jackson records]
    T --> R[reporting<br/>Allure + screenshot listener]
    F --> CFG[TestConfig]
    S --> CFG
```
Dependencies point downward only. Tests depend on page objects and small client interfaces
(`HealthApi`, `AuthApi`, `BookingApi`), not on Selenium or HTTP details.

## Folder structure
```
TestPilot/
├── src/main/java/com/testpilot/   config, driver, core, pages, clients, api, models, utilities, reporting
├── src/test/java/com/testpilot/   ui/ and api/ tests
├── src/test/resources/            suites (TestNG XML), testdata, JSON schemas
├── postman/                       collection + environment
├── test-documentation/            test plan, test cases (MD + CSV), exploratory charters, defect reports
├── docs/                          architecture notes, ADRs, screenshots
├── .github/workflows/ci.yml       CI pipeline
├── pom.xml
└── PROJECT_STATUS.md              honest log of what was run and what is pending
```

## Getting started
Requirements: JDK 21, Maven 3.9+, Microsoft Edge (or Chrome/Firefox), internet access.

```powershell
git clone https://github.com/Agrim-07/TESTPILOT.git
cd TESTPILOT
mvn -U clean verify                  # smoke suite: UI + API
```

| Goal | Command |
|---|---|
| UI smoke | `mvn clean verify "-DsuiteXmlFile=src/test/resources/suites/ui-smoke.xml"` |
| UI regression | `mvn clean verify "-DsuiteXmlFile=src/test/resources/suites/ui-regression.xml"` |
| API tests | `mvn clean verify "-DsuiteXmlFile=src/test/resources/suites/api.xml"` |
| Everything | `mvn clean verify "-DsuiteXmlFile=src/test/resources/suites/regression.xml"` |
| Known defects (expected to fail) | `mvn clean verify "-DsuiteXmlFile=src/test/resources/suites/known-defects.xml"` |
| Other browser, headless | add `"-Dtestpilot.browser=chrome" "-Dtestpilot.headless=true"` |
| Open the Allure report | `mvn allure:serve` (after a test run) |

Configuration lives in `src/main/resources/config/default.properties`. Any key can be overridden with a `-D` option or an
environment variable (for example `TESTPILOT_BROWSER=chrome`). The demo logins in that file are published by the demo
sites; real secrets must never be committed (CI reads optional ones from GitHub secrets).

## Test coverage
| Area | Automated tests | Highlights |
|---|---|---|
| UI: Login | 8 | valid, wrong password, unknown/empty/locked-out user, logout, protected page |
| UI: Products | 5 | six products, name and price sorting (both directions) |
| UI: Cart | 3 | add, badge count, remove |
| UI: Checkout | 6 | full order, field validation, totals, empty cart afterwards |
| API: Health and auth | 5 | health check, token, bad credentials |
| API: Booking CRUD | 8 | create, read, list, filter, update, patch, delete, schema |
| API: Negative | 10 | unknown ids, missing/invalid token, bad payloads |
| **Total** | **45** | plus 1 known-defect test, and 33 manual test cases documented |

Results recorded so far (see `PROJECT_STATUS.md` for dates and details): 45 of 45 passed on a Windows machine with Edge
and 45 of 45 passed in GitHub Actions (headless Chrome), both on 2026-12-13.

## Reports and CI evidence
| | |
|---|---|
| ![Allure overview](docs/screenshots/allure-overview.png) | ![Allure features](docs/screenshots/allure-features.png) |
| ![Allure graphs](docs/screenshots/allure-graphs.png) | ![Allure timeline](docs/screenshots/allure-timeline.png) |

![CI run](docs/screenshots/ci-run-summary.png)

> **Jira board screenshot:** _not added yet. A Jira project has not been configured._ Replace this note with a real
> screenshot once a board exists.

## Defect found
`POST /booking` on RESTful Booker accepts a non-numeric `totalprice` and stores `null` (HTTP 200). Reproduced twice, by the
automated test and manually. A draft report is in `test-documentation/defects/`; it has not been filed in Jira.

## Known limitations
- The applications under test are public demos: they can be slow, down or changed without notice, and their data is shared.
- UI locators follow the demo site as observed; a site redesign would require updating the page objects only.
- Allure history (trend charts) is not retained between CI runs.
- Jira and Azure integration are documented, not configured.

## Future enhancements
Allure history across runs, more browsers in a CI matrix, Azure Key Vault for secrets, Jira issue creation from failing tests,
visual comparison tests, retry policy for known-flaky external calls.

## Learning outcomes
Page Object Model and composition over inheritance; thread-safe WebDriver management with `ThreadLocal`; explicit waits;
REST Assured specifications and typed models; negative and schema testing; separating real defects from test mistakes
(for example, the `Accept` header problem that returned HTTP 418); CI design with failure-proof reporting;
branch, pull request and merge workflow.
