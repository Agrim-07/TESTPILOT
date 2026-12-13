# Exploratory Testing Sessions

> **Honesty note:** these are session CHARTERS. Sessions 1 and 3 have not been performed yet; fill in the
> "Observations" sections yourself while you test (30-45 minutes each). Session 2 lists evidence that
> already exists from automated runs; the manual part is still to be done.

## Session 1: SauceDemo cart and checkout robustness
- **Objective:** find problems in cart and checkout that scripted happy paths miss.
- **Areas to explore:** cart contents after logout/login, browser Back/Forward during checkout, refreshing mid-checkout, special characters and very long text in checkout fields, ordering with an empty cart, adding the same item repeatedly.
- **Approach:** time-boxed 45 minutes, note every surprise, test as a hurried and as a careless user.
- **Observations:** _to be filled in after the session_
- **Issues discovered:** _none recorded yet_
- **Recommendations:** _after the session_

## Session 2: RESTful Booker authentication and validation
- **Objective:** understand how the API handles bad input and credentials.
- **Areas to explore:** token handling (cookie vs Authorization header), bad credentials, date logic (checkout before checkin), negative or huge totalprice, wrong field types, empty body, extra unknown fields.
- **Approach:** Postman collection plus manual edits of requests, 45 minutes.
- **Evidence already observed by automated runs and a manual PowerShell call (2026-12-12/13):**
  - `POST /booking` with `totalprice: "abc"` returns 200 and stores `totalprice: null` (BUG-DRAFT-001).
  - A wrong login returns HTTP 200 with `reason: "Bad credentials"` instead of an error status.
  - `POST /booking` with REST Assured's default multi-value `Accept` header returns 418 "I'm a Teapot"; `Accept: application/json` works.
  - Deleting a missing id returns 405; missing fields returned 500; malformed JSON returned 400.
- **Manual observations still to add:** _after the session_
- **Recommendations:** report the validation gap; keep status-code expectations tied to observed, documented behaviour.

## Session 3: SauceDemo session and navigation behaviour
- **Objective:** check what happens when users move around unexpectedly.
- **Areas to explore:** opening protected URLs without login, Back button after logout, two tabs with different carts, direct URLs of checkout steps, the special users (problem_user, error_user, visual_user, performance_glitch_user).
- **Approach:** 30-45 minutes, screenshot anything odd.
- **Observations:** _to be filled in after the session_
- **Issues discovered:** _none recorded yet_
- **Recommendations:** _after the session_
