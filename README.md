# SauceDemo E-Commerce Automation Framework

A Web UI Test Automation Framework built using **Java, Selenium WebDriver, Maven, JUnit 6, and Allure Reports** to automate key e-commerce user workflows on [SauceDemo](https://www.saucedemo.com/).

## Project Overview

This project aims to automate essential e-commerce functionalities, following industry-standard automation practices and a maintainable project structure.

The framework uses the Page Object Model (POM) design pattern to separate test logic from page interactions, making the code reusable, organized, and easier to maintain.

## Technologies & Tools

- **Java 17** – Programming Language
- **Selenium WebDriver 4.54.0** – Browser Automation
- **JUnit 6** – Test Execution and Assertions
- **Maven** – Dependency and Build Management
- **Allure Reports** – Test Reporting
- **IntelliJ IDEA** – Development Environment
- **ChromeDriver** – Browser Automation

## Framework Features

- Page Object Model (POM).
- Reusable BasePage and BaseTest classes.
- Explicit Waits for reliable element interactions.
- Centralized Configuration Management.
- Test Data Management.
- Parameterized Tests.
- JUnit Test Suites for grouped test execution.
- Allure Reports with detailed test steps.
- Automatic Screenshots on Test Failure.
- Reusable page actions and test methods.

## Project Structure

```text
project_selenium/
│
├── src/
│   ├── main/
│   │
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   │
│       │   ├── config/
│       │   │   └── Config.java
│       │   │
│       │   ├── pages/
│       │   │   ├── BasePage.java
│       │   │   ├── LoginPage.java
│       │   │   ├── ProductsPage.java
│       │   │   ├── CartPage.java
│       │   │   ├── CheckoutPage.java
│       │   │   ├── CheckoutOverviewPage.java
│       │   │   └── CheckoutCompletePage.java
│       │   │
│       │   └── tests/
│       │       ├── BrowserTest.java
│       │       ├── LoginTest.java
│       │       ├── CartTest.java
│       │       ├── CheckoutTest.java
│       │       ├── CheckoutOverviewTest.java
│       │       ├── CheckoutCompleteTest.java
│       │       └── TestSuite.java
│       │
│       └── resources/
│           └── allure.properties
│
├── pom.xml
├── .gitignore
└── README.md
```

## Automated Test Coverage

The framework covers the following application areas:

- **Login:** User authentication scenarios.
- **Products:** Product page interactions.
- **Cart:** Shopping cart functionality.
- **Checkout:** Checkout process and information submission.
- **Checkout Overview:** Order summary.
- **Checkout Complete:** Order completion confirmation.

## Prerequisites

Before running the project, make sure you have:

- Java JDK 17 or later.
- Maven installed.
- Google Chrome browser.
- IntelliJ IDEA (recommended).

## How to Run

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project directory:

```bash
cd project_selenium
```

Run all tests through the JUnit Test Suite:

```bash
mvn -Dtest=TestSuite test
```

## Test Reports

This project uses Allure Reports to provide detailed test execution results, including:

- Test execution status.
- Detailed test steps.
- Test descriptions and severity.
- Screenshots attached when tests fail.

To generate and open the Allure report:

```bash
mvn allure:serve
```

## Application Under Test

[SauceDemo](https://www.saucedemo.com/)

---

**Project Type:** UI Test Automation

**Design Pattern:** Page Object Model (POM)

**Status:** Completed