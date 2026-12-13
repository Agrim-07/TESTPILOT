# TestPilot Architecture (Phase 1 draft)

Layers (dependencies point downward only; no cycles):

    tests (ui / api / smoke / regression)      <- WHAT is verified
        |                 |
    pages (POM)       clients (BookingClient, AuthClient)   <- HOW the app is driven
        |                 |
    driver (DriverFactory, DriverManager)   models (POJOs)  api (specs)
        \                 /
         config (TestConfig)   reporting (Allure/screenshot listener)   utilities

Key decisions (to become ADRs): Java over C++; Selenium + TestNG + Maven; POM with composition
(no deep BasePage hierarchy); ThreadLocal<WebDriver> held in DriverManager for parallel safety;
interfaces for BookingApi / BrowserFactory so tests depend on abstractions (DIP);
immutable config loaded once; explicit waits only; Allure via listener + allure-rest-assured filter.
