# DemoQA UI Test Automation (Selenium WebDriver + Java)

End-to-end UI test automation suite for [DemoQA](https://demoqa.com) built with **Selenium WebDriver 4**, **Java 17**, **JUnit 5**, and **Maven**, structured using the **Page Object Model (POM)** pattern and externalized test data.

## Automated Test Scenarios

1. **Elements — Web Tables (`tests/WebTablesTest.java`)**
   - Verifies page headings, default employee rows, Edit/Delete icons, and pagination controls on load.
   - Modifies existing employee records via the modal form using externalized data sets and verifies persisted changes in the table.
2. **Forms — Practice Form (`tests/PracticeFormTest.java`)**
   - Validates page headings and all form controls on initial load.
   - Runs parameterized JUnit 5 tests (`@ParameterizedTest`) across multiple student profiles (handling date inputs, subject autocomplete, file uploads, and dependent State/City dropdowns) and asserts confirmation modal output.
3. **Widgets — Select Menu (`tests/SelectMenuTest.java`)**
   - Verifies all five dropdown components render on load.
   - Selects and validates options across Grouped Select, Single Select, Old Style HTML Select, MultiSelect tags, and Standard HTML Multi-Select.

## Project Structure

```text
demoqa-java/
├── pom.xml
└── src/
    └── test/
        ├── java/
        │   ├── data/
        │   │   ├── WebTablesData.java      # Default and updated employee payloads
        │   │   ├── StudentData.java        # Parameterized student profiles
        │   │   └── SelectMenuData.java     # Dropdown test values
        │   ├── pages/
        │   │   ├── CommonActions.java      # Shared explicit waits, URL, and heading assertions
        │   │   ├── WebTablesPage.java      # Page Object for Web Tables
        │   │   ├── PracticeFormPage.java   # Page Object for Student Registration Form
        │   │   └── SelectMenuPage.java     # Page Object for Select Menu dropdowns
        │   └── tests/
        │       ├── WebTablesTest.java
        │       ├── PracticeFormTest.java
        │       └── SelectMenuTest.java
        └── resources/
            └── student-avatar.png          # Sample image asset for file upload tests
```

## Prerequisites

- **Java JDK 17** or higher
- **Apache Maven 3.8+** (or use the included Maven Wrapper `./mvnw` / `mvnw.cmd`)

## Running the Tests

- **Run all tests (headless mode):**
  ```bash
  mvn test
  ```

- **Run all tests in headed mode (visible browser):**
  ```bash
  mvn test -Dheadless=false
  ```

- **Run a specific test class:**
  ```bash
  mvn test -Dtest=WebTablesTest
  mvn test -Dtest=PracticeFormTest
  mvn test -Dtest=SelectMenuTest
  ```
