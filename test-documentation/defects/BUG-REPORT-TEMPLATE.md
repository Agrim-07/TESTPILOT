# Bug Report Template (copy into a Jira "Bug" issue)

**Summary:** short, specific (what + where). Example: "POST /booking accepts non-numeric totalprice"

| Field | Value |
|---|---|
| Environment | App/URL, browser + version, OS, date/time, build or commit |
| Severity | Critical / Major / Medium / Minor (technical impact) |
| Priority | P1 / P2 / P3 / P4 (when to fix) |
| Found by | Test case ID, automated test name, or exploratory session |

**Steps to reproduce:** numbered, exact data, starting state.
**Expected behaviour:**
**Actual behaviour:**
**Evidence:** screenshot (UI), request + response (API), Allure report link, log lines. Never paste real passwords or tokens.

## Severity guide
| Level | Meaning | Example |
|---|---|---|
| Critical | Core function unusable, data loss, security breach | Users cannot log in at all |
| Major | Important function broken, no workaround | Checkout cannot be completed |
| Medium | Function wrong but workaround exists, bad data accepted | Invalid input stored silently |
| Minor | Cosmetic or very rare | Typo, small misalignment |

## Priority guide
| Level | Meaning |
|---|---|
| P1 | Fix immediately / blocks release |
| P2 | Fix in the current cycle |
| P3 | Fix when convenient |
| P4 | Backlog |

Severity is how bad the problem is; priority is how soon it is fixed. They can differ (a typo on the home page: minor severity, high priority).

## Rules
Only report problems you reproduced. Do not mark a bug as logged until a Jira issue actually exists. Example report: see `BUG-DRAFT-001-booking-accepts-non-numeric-totalprice.md` (a draft, not filed).
