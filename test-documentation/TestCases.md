# TestPilot Manual Test Cases

33 cases. UI target: SauceDemo (https://www.saucedemo.com). API target: RESTful Booker (https://restful-booker.herokuapp.com).

**Execution status:** every case below is **Not executed manually**. The 'Automated by' column names the automated test that covers the case; 
on 2026-12-13 the full automated regression run (45 tests) passed, and TC-API-15's automated test is deliberately excluded from that run because it documents a confirmed server defect.

Priority: P1 critical path, P2 important, P3 minor. Classification: Smoke = run on every change; Regression = full suite.

A CSV version (`test-cases.csv`) can be imported into Excel, Jira or Xray.

## TC-UI-01 - Valid user logs in

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P1 | Smoke | Not executed |

**Preconditions:** Browser open on the SauceDemo login page

**Steps:**

1. Enter username
2. Enter password
3. Click Login

**Test data:** standard_user / secret_sauce (published on the login page)

**Expected result:** Products page opens with title 'Products'

**Actual result:** Not executed

**Automated by:** `LoginTest#validUserCanLogIn`

---

## TC-UI-02 - Wrong password is rejected

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P1 | Regression | Not executed |

**Preconditions:** Browser open on the SauceDemo login page

**Steps:**

1. Enter valid username
2. Enter wrong password
3. Click Login

**Test data:** standard_user / not_the_password

**Expected result:** Error says username and password do not match any user; stays on login page

**Actual result:** Not executed

**Automated by:** `LoginTest#invalidLoginShowsError`

---

## TC-UI-03 - Unknown user is rejected

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P2 | Regression | Not executed |

**Preconditions:** Browser open on the SauceDemo login page

**Steps:**

1. Enter unknown username
2. Enter any password
3. Click Login

**Test data:** no_such_user / secret_sauce

**Expected result:** Same 'do not match' error; no login

**Actual result:** Not executed

**Automated by:** `LoginTest#invalidLoginShowsError`

---

## TC-UI-04 - Empty username is rejected

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P2 | Regression | Not executed |

**Preconditions:** Browser open on the SauceDemo login page

**Steps:**

1. Leave username empty
2. Enter password
3. Click Login

**Test data:** '' / secret_sauce

**Expected result:** Error 'Username is required'

**Actual result:** Not executed

**Automated by:** `LoginTest#invalidLoginShowsError`

---

## TC-UI-05 - Empty password is rejected

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P2 | Regression | Not executed |

**Preconditions:** Browser open on the SauceDemo login page

**Steps:**

1. Enter username
2. Leave password empty
3. Click Login

**Test data:** standard_user / ''

**Expected result:** Error 'Password is required'

**Actual result:** Not executed

**Automated by:** `LoginTest#invalidLoginShowsError`

---

## TC-UI-06 - Locked-out user cannot log in

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P1 | Regression | Not executed |

**Preconditions:** Browser open on the SauceDemo login page

**Steps:**

1. Enter locked-out username
2. Enter password
3. Click Login

**Test data:** locked_out_user / secret_sauce

**Expected result:** Error says the user has been locked out; no login

**Actual result:** Not executed

**Automated by:** `LoginTest#invalidLoginShowsError`

---

## TC-UI-07 - Logout returns to login page

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P2 | Regression | Not executed |

**Preconditions:** Logged in as standard_user

**Steps:**

1. Open the side menu
2. Click Logout

**Test data:** -

**Expected result:** Login form is shown

**Actual result:** Not executed

**Automated by:** `LoginTest#logoutReturnsToLoginPage`

---

## TC-UI-08 - Inventory page is protected when logged out

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Login | P1 | Regression | Not executed |

**Preconditions:** No active session

**Steps:**

1. Open /inventory.html directly

**Test data:** -

**Expected result:** Redirected to login with an error saying login is required

**Actual result:** Not executed

**Automated by:** `LoginTest#inventoryIsProtectedWhenLoggedOut`

---

## TC-UI-09 - Inventory lists six products

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Products | P2 | Regression | Not executed |

**Preconditions:** Logged in

**Steps:**

1. Count products on the Products page

**Test data:** -

**Expected result:** Six products are shown

**Actual result:** Not executed

**Automated by:** `ProductsTest#inventoryShowsSixProducts`

---

## TC-UI-10 - Sort by name A-Z and Z-A

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Products | P2 | Regression | Not executed |

**Preconditions:** Logged in

**Steps:**

1. Choose 'Name (A to Z)'
2. Check order
3. Choose 'Name (Z to A)'
4. Check order

**Test data:** -

**Expected result:** Names are in ascending, then descending, alphabetical order

**Actual result:** Not executed

**Automated by:** `ProductsTest#productsCanBeSortedByName`

---

## TC-UI-11 - Sort by price low-high and high-low

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Products | P2 | Regression | Not executed |

**Preconditions:** Logged in

**Steps:**

1. Choose 'Price (low to high)'
2. Check prices
3. Choose 'Price (high to low)'
4. Check prices

**Test data:** -

**Expected result:** Prices are in ascending, then descending, order

**Actual result:** Not executed

**Automated by:** `ProductsTest#productsCanBeSortedByPrice`

---

## TC-UI-12 - Add a product to the cart

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Cart | P1 | Smoke | Not executed |

**Preconditions:** Logged in; cart empty

**Steps:**

1. Click Add to cart on Sauce Labs Backpack
2. Note the cart badge
3. Open the cart

**Test data:** Sauce Labs Backpack

**Expected result:** Badge shows 1; cart lists the backpack; button changed to Remove

**Actual result:** Not executed

**Automated by:** `CartTest#addedProductAppearsInCart`

---

## TC-UI-13 - Cart badge tracks add and remove

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Cart | P2 | Regression | Not executed |

**Preconditions:** Logged in; cart empty

**Steps:**

1. Add Backpack
2. Add Bike Light
3. Check badge
4. Remove Backpack
5. Check badge

**Test data:** Backpack, Bike Light

**Expected result:** Badge shows 2, then 1

**Actual result:** Not executed

**Automated by:** `CartTest#badgeTracksAddAndRemove`

---

## TC-UI-14 - Remove an item on the cart page

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Cart | P2 | Regression | Not executed |

**Preconditions:** Cart contains Backpack

**Steps:**

1. Open the cart
2. Click Remove

**Test data:** Backpack

**Expected result:** Item disappears; cart is empty

**Actual result:** Not executed

**Automated by:** `CartTest#removingItemInCartEmptiesCart`

---

## TC-UI-15 - Complete an order end to end

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Checkout | P1 | Smoke | Not executed |

**Preconditions:** Logged in; Backpack in cart

**Steps:**

1. Open cart, click Checkout
2. Enter first name, last name, postal code
3. Click Continue
4. Click Finish

**Test data:** Test / User / 12345

**Expected result:** Confirmation 'Thank you for your order!'

**Actual result:** Not executed

**Automated by:** `CheckoutTest#userCanCompleteAnOrder`

---

## TC-UI-16 - Required checkout fields are validated

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Checkout | P2 | Regression | Not executed |

**Preconditions:** Logged in; item in cart; on checkout step one

**Steps:**

1. Leave one required field empty (first name, then last name, then postal code)
2. Click Continue

**Test data:** Each field blank in turn

**Expected result:** Matching 'is required' error is shown; flow does not continue

**Actual result:** Not executed

**Automated by:** `CheckoutTest#missingCheckoutFieldShowsError`

---

## TC-UI-17 - Overview total equals item total plus tax

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Checkout | P2 | Regression | Not executed |

**Preconditions:** Two items in cart; on checkout overview

**Steps:**

1. Read item total, tax and total

**Test data:** Backpack + Bike Light

**Expected result:** Total = item total + tax

**Actual result:** Not executed

**Automated by:** `CheckoutTest#overviewTotalIsItemTotalPlusTax`

---

## TC-UI-18 - Cart is empty after an order

| Module | Priority | Classification | Status |
|---|---|---|---|
| UI / Checkout | P3 | Regression | Not executed |

**Preconditions:** Order just completed

**Steps:**

1. Click Back Home
2. Look at the cart badge

**Test data:** -

**Expected result:** No cart badge is shown

**Actual result:** Not executed

**Automated by:** `CheckoutTest#cartIsEmptyAfterOrder`

---

## TC-API-01 - Health check

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Health | P1 | Smoke | Not executed |

**Preconditions:** None

**Steps:**

1. GET /ping

**Test data:** -

**Expected result:** 201; body 'Created'

**Actual result:** Not executed

**Automated by:** `AuthApiTest#pingReturnsCreated`

---

## TC-API-02 - Token with valid credentials

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Auth | P1 | Smoke | Not executed |

**Preconditions:** None

**Steps:**

1. POST /auth with valid credentials

**Test data:** admin / password123 (published in the service docs)

**Expected result:** 200; JSON with non-empty token

**Actual result:** Not executed

**Automated by:** `AuthApiTest#validCredentialsReturnToken`

---

## TC-API-03 - No token with invalid credentials

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Auth | P1 | Regression | Not executed |

**Preconditions:** None

**Steps:**

1. POST /auth with bad credentials

**Test data:** admin/wrong; nobody/password123; empty/empty

**Expected result:** No token in response; reason 'Bad credentials' (service reports failure in the body)

**Actual result:** Not executed

**Automated by:** `AuthApiTest#invalidCredentialsDoNotReturnToken`

---

## TC-API-04 - Create a booking

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P1 | Smoke | Not executed |

**Preconditions:** None

**Steps:**

1. POST /booking with a full booking

**Test data:** Jim Brown, 111, deposit true, 2027-01-01 to 2027-01-05, Breakfast

**Expected result:** 200; booking id returned; stored booking equals the one sent

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#createBookingEchoesPayload`

---

## TC-API-05 - Get a booking by id

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P1 | Smoke | Not executed |

**Preconditions:** A booking exists

**Steps:**

1. GET /booking/{id}

**Test data:** id from TC-API-04

**Expected result:** 200; JSON; matches booking schema and the data created

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#getBookingReturnsStoredBooking`

---

## TC-API-06 - List booking ids

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P2 | Regression | Not executed |

**Preconditions:** At least one booking exists

**Steps:**

1. GET /booking

**Test data:** -

**Expected result:** 200; non-empty list of objects with bookingid

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#bookingListIsNotEmpty`

---

## TC-API-07 - Filter bookings by first name

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P2 | Regression | Not executed |

**Preconditions:** Booking with a unique first name exists

**Steps:**

1. GET /booking?firstname=<unique>

**Test data:** unique first name

**Expected result:** 200; list contains the booking id (and none for an unknown name)

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#bookingCanBeFoundByFirstname; unknownFirstnameFilterReturnsEmptyList`

---

## TC-API-08 - Full update (PUT)

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P1 | Smoke | Not executed |

**Preconditions:** Booking exists; valid token

**Steps:**

1. PUT /booking/{id} with token cookie and a different full booking

**Test data:** Anna Smith, 222, deposit false, new dates

**Expected result:** 200; response and a later GET show the new data

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#updateReplacesBooking`

---

## TC-API-09 - Partial update (PATCH)

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P2 | Regression | Not executed |

**Preconditions:** Booking exists; valid token

**Steps:**

1. PATCH /booking/{id} with only firstname and totalprice

**Test data:** firstname=Patched, totalprice=999

**Expected result:** 200; those fields change; all others unchanged

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#partialUpdateKeepsOtherFields`

---

## TC-API-10 - Delete a booking

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Booking | P1 | Smoke | Not executed |

**Preconditions:** Booking exists; valid token

**Steps:**

1. DELETE /booking/{id}
2. GET /booking/{id}

**Test data:** -

**Expected result:** DELETE answers 201 (service quirk); GET then answers 404

**Actual result:** Not executed

**Automated by:** `BookingCrudTest#deletedBookingIsGone`

---

## TC-API-11 - Unknown or invalid ids

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Negative | P2 | Regression | Not executed |

**Preconditions:** None

**Steps:**

1. GET /booking/{id} for each id

**Test data:** 999999999; abc; -1

**Expected result:** 404 for each

**Actual result:** Not executed

**Automated by:** `BookingNegativeTest#getUnknownIdReturnsNotFound`

---

## TC-API-12 - Changes without a valid token are forbidden

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Security | P1 | Regression | Not executed |

**Preconditions:** Booking exists

**Steps:**

1. PUT, PATCH and DELETE without a token
2. PUT with a bogus token
3. GET the booking

**Test data:** no token; 'not-a-real-token'

**Expected result:** 403 each time; booking still exists

**Actual result:** Not executed

**Automated by:** `BookingNegativeTest#updateWithoutTokenIsForbidden; updateWithInvalidTokenIsForbidden; partialUpdateWithoutTokenIsForbidden; deleteWithoutTokenIsForbidden`

---

## TC-API-13 - Delete a missing booking

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Negative | P3 | Regression | Not executed |

**Preconditions:** Valid token

**Steps:**

1. DELETE /booking/999999999

**Test data:** -

**Expected result:** Rejected with 404 or 405 (405 observed)

**Actual result:** Not executed

**Automated by:** `BookingNegativeTest#deleteUnknownIdIsRejected`

---

## TC-API-14 - Invalid payloads are rejected

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Negative | P2 | Regression | Not executed |

**Preconditions:** None

**Steps:**

1. POST /booking with missing fields
2. POST malformed JSON

**Test data:** {firstname only}; '{not json'

**Expected result:** 400 or 500; no booking created

**Actual result:** Not executed

**Automated by:** `BookingNegativeTest#invalidPayloadIsRejected`

---

## TC-API-15 - Non-numeric totalprice is rejected (KNOWN DEFECT)

| Module | Priority | Classification | Status |
|---|---|---|---|
| API / Negative | P2 | Regression | Not executed |

**Preconditions:** None

**Steps:**

1. POST /booking with totalprice "abc"

**Test data:** totalprice = "abc"

**Expected result:** EXPECTED: 4xx rejection. OBSERVED by automation and by a manual PowerShell call on 2026-12-13: 200, stored totalprice null (see BUG-DRAFT-001)

**Actual result:** Not executed

**Automated by:** `BookingNegativeTest#nonNumericTotalPriceIsRejected (group known-defect)`

---
