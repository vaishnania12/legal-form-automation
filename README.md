# Legal Client Intake Form – UI Validation Automation

## Purpose
A demonstration project for a fictional corporate law firm. It automates a sample Client Intake Form using Java 17+, Selenium WebDriver, TestNG, Maven, Page Object Model (POM), CSV data and ExtentReports.

## Assumed validation rules
| Field | Assumed rule |
|---|---|
| Full name | Required, 2–60 characters |
| Email | Required, standard email format |
| Phone | Required, exactly 10 digits (illustrative) |
| Matter type | Required selection |
| Matter summary | Required, 10–1,000 characters |
| Consent | Required checkbox |

## Structure
- `demo-app/client-intake.html` – local fictional form
- `src/main/.../pages` – POM page classes
- `src/test/.../base` – reusable browser fixture
- `src/test/.../data` – CSV data provider
- `src/test/.../tests` – validation and accessibility tests
- `src/test/.../listeners` – ExtentReports listener
- `src/test/resources/test-data` – data sets
- `submission/` – test design and handover notes

## Setup
1. Install JDK 17+, IntelliJ IDEA, Maven and Google Chrome.
2. Extract this ZIP and open the folder as a Maven project in IntelliJ.
3. Allow Maven to download dependencies.
4. Run `src/test/resources/testng.xml` as a TestNG suite, or run `mvn clean test` from the project root.
5. The tests load `demo-app/client-intake.html` directly. Selenium Manager may need internet access on first run to obtain a compatible ChromeDriver.

## Reporting
After execution, ExtentReports creates `reports/ExtentReport.html`; failures may create screenshots under `screenshots/`. `submission/HTML_REPORT_STATUS.html` is a transparent not-executed status page, not a fabricated test report.

## Test techniques
- Equivalence partitioning: valid/invalid email, phone, required fields and consent.
- Boundary value analysis: name length and summary length.
- Error-message assertions: exact field-level message checks.
- Accessibility smoke checks: labels, keyboard focus order, `aria-invalid` and `aria-describedby`.
- POM: locators/actions stay in page objects; test classes contain scenarios/assertions.
- Reusable fixture: browser starts and closes for each test.


