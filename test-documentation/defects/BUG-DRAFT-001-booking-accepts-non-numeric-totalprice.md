# BUG-DRAFT-001: POST /booking accepts a non-numeric totalprice

> **Status: DRAFT, reproduced twice, NOT logged in Jira.** No Jira issue exists for it.
> The service is a public demo; this is a finding about the demo, not about TestPilot.

| Field | Value |
|---|---|
| Component | RESTful Booker API, `POST /booking` |
| Environment | https://restful-booker.herokuapp.com, observed 2026-12-12 via REST Assured (TestPilot) |
| Severity | Medium (missing input validation; bad data stored) |
| Priority | Low (public demo service) |
| Found by | Automated test `BookingNegativeTest.nonNumericTotalPriceIsRejected` |

## Steps to reproduce
1. Send `POST /booking` with headers `Content-Type: application/json`, `Accept: application/json`.
2. Body: `{"firstname":"Jim","lastname":"Brown","totalprice":"abc","depositpaid":true,"bookingdates":{"checkin":"2027-01-01","checkout":"2027-01-05"}}`

## Expected behaviour
A 4xx response (for example 400) rejecting the non-numeric `totalprice`; no booking is created.

## Actual behaviour
HTTP 200 returned with a new booking id. The stored booking has `"totalprice": null`: the invalid value was silently dropped.
Reproduced twice on 2026-12-12: once by the automated test (REST Assured) and once manually with PowerShell
`Invoke-RestMethod` (booking id 3721 in that manual run), so the behaviour comes from the server, not from the test framework.

## Evidence
- Allure attachment for the failing test (request and response).
- Screenshot of the PowerShell reproduction output (shows `bookingid` 3721 and `totalprice: null`).
