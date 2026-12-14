# TestPilot — Project Status
_Last updated: 2026-12-12_

## Environment facts
- Authoring sandbox: JDK 21 (compiler reachable via `java -m jdk.compiler/com.sun.tools.javac.Main`), **no Maven, no network**.
- User machine: Windows (primary), WSL Debian/Kali. JDK/Maven presence unknown. Default browser: **Edge**.

## Verified so far (actually executed)
- `com.testpilot.config` (Browser, TestConfig, ConfigurationException) compiled with javac and run:
  defaults load, env-var override (TESTPILOT_BROWSER), system-property override, invalid-browser error. PASS.
- `login-invalid.json` parses as valid JSON.

## Written but NOT compiled (needs Selenium/TestNG/Allure/Log4j jars from Maven Central)
- driver/, core/UiActions, pages/ (6 page objects + SortOption), models/, utilities/TestDataLoader,
  reporting/ScreenshotOnFailureListener, tests in src/test/java/com/testpilot/ui (Login, Products, Cart, Checkout).
- **No UI test has been run. No pass/fail claim exists.**
- SauceDemo locators and messages are from knowledge of the site and unverified against the live page.

## Phases
- [x] 1 Architecture skeleton (ADRs still stubs)
- [x] 2 Foundation: config, logging (log4j2.xml), exceptions
- [~] 3 UI automation: code written, unverified
- [ ] 4 API (REST Assured clients, models, tests, Postman)
- [ ] 5 Manual QA docs  [ ] 6 Allure + GitHub Actions  [ ] 7 five PDFs  [ ] 8 final verification

## Decisions
- Java 21; Selenium Manager (no WebDriverManager); composition-based POM (UiActions, no BasePage inheritance).
- ThreadLocal driver inside DriverManager *instance*; BaseUiTest has no mutable per-test fields (safe for parallel="methods").
- Smoke/regression via TestNG groups, so `src/test/java/.../smoke|regression` packages were dropped.
- Allure @Step on page actions; passwords masked with @Param(MASKED).
- Demo credentials live in default.properties (published by the sites), overridable by env/sysprops.

## Next
- User runs `mvn -U clean verify` (smoke suite is the default) and reports output.

## First user run (Windows, Maven 3.10.3, JDK 21.0.12, 2026-12-12)
- `mvn -U clean verify` (smoke): project COMPILED and TestNG started 6 tests. All blocked: Selenium Manager in
  Selenium 4.27.0 queried retired `msedgedriver.azureedge.net` -> NoSuchDriverException (3 failed, 3 skipped).
  Not a test-logic failure; no UI assertion has executed yet.
- Fix: selenium.version 4.27.0 -> 4.52.0 (latest per package registry, Oct 2026). Re-run pending.

## UI smoke — FIRST REAL RESULT (user's Windows machine, Edge, Selenium 4.52.0)
- `mvn -U clean verify`: BUILD SUCCESS; surefire report: Tests run: 3, Failures: 0, Errors: 0, Skipped: 0 (28.54 s).
  These are the 3 UI smoke tests (valid login, add to cart, complete order). Source: user's screenshot.
- Regression UI suite: NOT yet run.

## Phase 4 — API (written, NOT compiled, NOT run)
- models (records), clients (HealthApi/AuthApi/BookingApi + RestfulBookerClient), ApiSpecs, CallLoggingFilter,
  3 JSON test classes (AuthApiTest, BookingCrudTest, BookingNegativeTest), 2 JSON schemas, Postman collection+environment.
- Postman JSON validated as JSON only; never imported into Postman or executed.
- Error codes for bad payloads / deleting a missing id are asserted as "error class" and the observed code is logged to Allure.
- smoke.xml / regression.xml now run UI + API; api.xml runs API only.

## API suite — FIRST REAL RESULT (user's machine, api.xml)
- Tests run: 24, Failures: 11, Errors: 0. All 11 = POST /booking answered HTTP 418 "I'm a Teapot".
- Root cause: setAccept(ContentType.JSON) sends a multi-value Accept header; RESTful Booker requires exactly application/json.
- Fix: setAccept("application/json"). Negative payload/delete tests tightened to documented codes (400/500, 404/405)
  because 418 had let them pass for the wrong reason. Re-run pending.

## API suite — SECOND REAL RESULT (user's machine, api.xml, after Accept-header fix)
- Tests run: 24, Failures: 1. 23 passed.
- Failure: "wrong type for totalprice" -> server returned 200 (expected 400/500). Server-side missing validation,
  NOT a framework bug. Needs manual reproduction by the user before it is called a defect.
- Action: case moved to group `known-defect` (suites/known-defects.xml); draft report in
  test-documentation/defects/BUG-DRAFT-001-... (NOT filed in Jira). Tests now clean up unexpectedly created bookings.
- Re-run pending (expected: api.xml 24 -> 23 tests, all passing).

## API suite — THIRD REAL RESULT (user's machine, api.xml)
- Tests run: 23, Failures: 0, Errors: 0, Skipped: 0 (63.66 s). BUILD SUCCESS.
- Defect candidate BUG-DRAFT-001 CONFIRMED by independent manual reproduction (PowerShell): POST /booking with
  totalprice "abc" -> 200, stored totalprice null. Still NOT filed in Jira (needs user's Jira project).
- Known-defects suite (known-defects.xml) not yet run by user.
- UI regression suite not yet run.

## Full regression — REAL RESULT (user's machine, regression.xml, 2026-12-13)
- Tests run: 45 (22 UI on Edge + 23 API), Failures: 0, Errors: 0, Skipped: 0. BUILD SUCCESS (user screenshot).
- Observed server codes in log: 404 unknown id, 403 no token, 405 delete missing, 500 and 400 for bad payloads.

## Phase 6 — Allure + CI (written, NOT executed)
- pom: allure-maven plugin 2.12.0 (reportVersion = allure.version). Local: `mvn allure:serve` after a test run.
- .github/workflows/ci.yml: push/PR/manual/weekly; api-tests + ui-tests (headless Chrome) + report + Pages publish.
  YAML parses; actions have NEVER run (no GitHub repository exists yet; user authorization needed to create one).
- Action versions and plugin versions come from knowledge, unverified.

## Phase 5 — Manual QA documents (written 2026-12-13)
- test-documentation/: TestPlan.md, TestCases.md + test-cases.csv (33 cases, ALL "Not executed" manually; each maps to an automated test),
  ExploratoryTesting.md (3 charters; observations NOT invented, user must perform sessions 1 and 3), defects/BUG-REPORT-TEMPLATE.md.
- Allure local report (user, 2026-12-13): `mvn allure:serve` worked; smoke run = 9 cases, 100% passed.

## CI — FIRST REAL RUN on GitHub (2026-12-13, user's repo https://github.com/Agrim-07/TESTPILOT)
- Workflow "TestPilot CI" run #1 on push to main: api-tests, ui-tests (headless Chrome), report: PASSED. Total 1m40s. 4 artifacts.
- publish-report failed first (GitHub Pages not enabled), user set Pages source = GitHub Actions, re-ran: PASSED.
- Public Allure report live: https://agrim-07.github.io/TESTPILOT/ (26 unique test cases, 100% passed: 23 API + 3 UI smoke).
- Change in progress: UI job now uses ui-smoke.xml / ui-regression.xml so API smoke tests are not run twice (done on a branch + pull request).
- Full UI regression on CI not yet run.

## CI full regression — REAL RESULT (GitHub Actions run #4, workflow_dispatch regression, 2026-12-13)
- api-tests, ui-tests, report, publish-report all green; 1m41s; public Allure report shows 45 test cases, 100% passed (23 API + 22 UI).
- Local (Windows, Edge) full regression also 45/45 earlier the same day. Branch + pull request + merge workflow completed (PR #1).
- README written; screenshots are the user's real Allure/CI screenshots. Jira board screenshot intentionally NOT included (no Jira yet).
- ci.yml: actions/setup-java bumped v4 -> v5 (deprecation warning); UNTESTED until the next run.
