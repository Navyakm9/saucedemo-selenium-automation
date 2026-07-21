# SauceDemo Selenium Automation Framework

An end-to-end test automation framework for the [SauceDemo](https://www.saucedemo.com/) e-commerce demo application, built using Selenium WebDriver, Java, and TestNG following the Page Object Model design pattern.

## Tech Stack
- **Language:** Java
- **Automation Tool:** Selenium WebDriver 4
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Driver Management:** WebDriverManager (automatic driver setup, zero manual installation)
- **Design Pattern:** Page Object Model (POM)

## What's Covered
**28 test cases across 6 test classes**, covering the complete user journey from login through order confirmation:

- **Login** — valid login, invalid password, locked-out user, and data-driven testing across all 4 SauceDemo user types
- **Inventory** — add/remove items from cart, price and name sorting (verified programmatically against a sorted copy, not just visually)
- **Cart** — verifying correct items appear in cart, item removal, navigation
- **Checkout (Step One)** — full form validation, including negative testing for each required field and empty-form submission
- **Checkout (Step Two)** — order overview verification, including **independent price math validation**: confirming the displayed item total matches the sum of individual item prices, and the total matches subtotal + tax
- **Order Completion** — confirmation message and "Back Home" navigation

## Framework Design
- **Page Object Model** with a shared `BasePage` class providing reusable, wait-safe interaction methods (`click`, `type`, `getText`) — avoids duplicating explicit wait logic across every page
- **Config-driven test data** via `config.properties` — no hardcoded credentials or URLs in test code
- **Data-driven testing** using TestNG `@DataProvider` for login scenarios across multiple user types
- **Explicit waits only**, avoiding the known implicit/explicit wait mixing anti-pattern
- Locators prioritize `data-test` attributes over class names or XPath where possible, for stability


## How to Run
```bash
mvn clean install
```
Then run `testng.xml` as a TestNG Suite (right-click → Run As → TestNG Suite in Eclipse) to execute all 28 tests.

## Notes on Debugging
Resolved real-world issues including a Chrome password-breach-detection popup intermittently interfering with test execution, and load-related timing flakiness observed during full-suite runs.

## Development Notes
Built with guidance from AI-assisted pair programming (Claude) for code review, debugging support, and Selenium/Java best practices — all code was written, tested, and debugged hands-on.
