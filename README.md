# Selenium Java Automation Framework

## Project Overview

A reusable Selenium WebDriver automation framework developed using Java, TestNG and Maven to automate end-to-end e-commerce workflows.

## Application Under Test

https://www.saucedemo.com/

## Technology Stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- Page Object Model
- Extent Reports
- Log4j2
- Jackson JSON
- Git and GitHub
- GitHub Actions

## Framework Features

- Page Object Model architecture
- Reusable browser management
- ThreadLocal WebDriver
- Cross-browser support
- External configuration management
- Explicit waits
- JSON-driven test execution
- TestNG DataProvider
- TestNG listeners
- Automatic failure screenshots
- Extent HTML reporting
- Logging
- Parallel test execution
- CI/CD integration

## Test Scenarios

### Login
- Valid login
- Invalid password
- Locked user
- Empty credentials

### Products
- Product visibility
- Product sorting
- Add product to cart

### Cart
- Add product
- Remove product
- Verify cart items

### Checkout
- Enter customer information
- Review order
- Complete checkout
- Verify order confirmation

## Prerequisites

- JDK 17+
- Maven 3.8+
- Chrome browser

## Execution

Run all test cases:

```bash
mvn clean test
```

Run in headless mode:

```bash
mvn clean test -Dheadless=true
```

Run with Firefox:

```bash
mvn clean test -Dbrowser=firefox
```

## Reports

Extent HTML report:

`test-output/ExtentReport.html`

Screenshots:

`test-output/screenshots/`

## Framework Architecture

The framework follows Page Object Model, with reusable utilities, centralized configuration, TestNG test execution and reporting.

## Author

Sanjeevini
