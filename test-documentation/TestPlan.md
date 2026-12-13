# TestPilot Test Plan

## 1. Scope and objectives
TestPilot verifies two public practice applications and demonstrates a maintainable automation framework.
- **UI:** SauceDemo (https://www.saucedemo.com), an online-shop demo.
- **API:** RESTful Booker (https://restful-booker.herokuapp.com), a hotel booking API.

Objectives: (1) confirm core user journeys work, (2) find defects in input validation, authentication and error handling,
(3) keep a fast smoke suite for every change and a broader regression suite for scheduled runs, (4) produce evidence
(Allure reports, logs, screenshots) a reviewer can inspect.

## 2. Test strategy
- **Risk-based:** login, cart, checkout and booking create/update/delete come first (smoke, P1).
- **Layered:** UI tests drive the browser with Selenium and the Page Object Model; API tests call endpoints directly with REST Assured, because API tests are faster and less flaky than UI tests.
- **Automation + manual:** all cases in `TestCases.md` are written manually first; most are automated. Exploratory sessions (`ExploratoryTesting.md`) look for problems scripted tests do not.
- **Negative testing:** invalid credentials, missing fields, bad ids and missing tokens.
- **Data:** demo credentials are published by the sites; test bookings are created per test and deleted afterwards.

## 3. In scope
UI: login (valid, invalid, locked-out, logout), product list and sorting, add/remove from cart, cart validation, checkout information and overview, order completion.
API: health check, authentication, booking create/read/list/filter/update/partial update/delete, status codes, response bodies, headers, schema, invalid ids and payloads, missing token.

## 4. Out of scope
Performance and load testing, security penetration testing, accessibility audits, mobile browsers, the SauceDemo special users (problem, error, visual, performance_glitch) beyond exploratory sessions, payment processing (SauceDemo has none).

## 5. Test environment
| Item | Value |
|---|---|
| Local machine | Windows 11, JDK 21 (Temurin), Maven 3.10.3 |
| Local browser | Microsoft Edge (default) |
| Framework | Selenium 4.52.0, TestNG, REST Assured, Allure 2.29.0 |
| CI (planned) | GitHub Actions, Ubuntu, headless Chrome |
| Systems under test | Public demo services; availability and data are outside our control |

## 6. Entry criteria
Project builds (`mvn clean verify` compiles); the demo sites respond; Maven dependencies resolve.

## 7. Exit criteria
Smoke suite passes; regression suite passes except documented known defects; no open P1 defect against our own framework; reports archived.

## 8. Risks and mitigations
| Risk | Mitigation |
|---|---|
| Demo sites down or slow | Rerun; failures are inspected before being called defects; suite timeouts |
| Shared public data | Each test creates and removes its own booking; unique names |
| Site or locator changes | Locators live only in page objects |
| Server quirks differ from documentation | Negative tests accept only documented codes and log the observed one |
| Rate limits / politeness | Small suites, 2 parallel threads, weekly schedule |

## 9. Assumptions
Demo credentials remain published; services stay publicly reachable; behaviour matches the recorded observations below.

## 10. Deliverables
Source code, TestNG suites, Postman collection, this plan, test cases (MD + CSV), exploratory charters, bug report template, Allure reports, CI workflow, PDF documentation.

## 11. Results recorded to date (real runs, user's Windows machine)
| Date | Suite | Result |
|---|---|---|
| 2026-12-12 | UI smoke (Edge) | 3 run, 0 failed |
| 2026-12-12 | API | 24 run, 11 failed (our Accept header, fixed), then 23 run, 0 failed after one case moved to known-defect |
| 2026-12-13 | Full regression (UI + API) | 45 run, 0 failed |
| 2026-12-13 | Smoke + Allure report | 9 test cases, 100% passed |

One server defect is confirmed: BUG-DRAFT-001 (`POST /booking` accepts a non-numeric `totalprice`). It is a draft; no Jira issue has been created.
