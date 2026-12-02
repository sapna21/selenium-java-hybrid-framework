
# Selenium Java Hybrid Automation Framework

## Project Overview

This project is a Selenium-based test automation framework developed using Java, Selenium WebDriver, and TestNG.

The framework follows the Page Object Model (POM) design pattern and supports data-driven testing using external CSV files.

It includes reusable components for browser management, configuration management, parallel test execution, screenshot capture, and HTML test reporting.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | UI automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Page Object Model | Framework design pattern |
| ThreadLocal | Parallel WebDriver management |
| CSV | External test data |
| Extent Reports | HTML test reporting |
| Git & GitHub | Version control |

## Framework Features

- Page Object Model (POM)
- Reusable BasePage methods
- Chrome and Firefox browser support
- ThreadLocal WebDriver management
- Parallel test execution using TestNG
- Data-driven testing using TestNG DataProvider
- External test data stored in CSV files
- CSV data validation
- Configuration management using properties files
- Automatic screenshot capture on test failure
- Extent HTML reporting
- Maven-based project management

## Project Structure

```text
selenium-java-hybrid-framework
│
├── .mvn
├── src
│   ├── main
│   │   └── java
│   │       └── com.sdet
│   │           ├── base
│   │           ├── config
│   │           ├── driver
│   │           ├── pages
│   │           └── utilities
│   │
│   └── test
│       ├── java
│       │   └── com.sdet.tests
│       └── resources
│           ├── config.properties
│           └── testdata.csv
│
├── .gitignore
├── pom.xml
└── testng.xml
```

## Test Scenarios

The framework currently covers:

| Test Scenario | Expected Result |
|---|---|
| Valid Login | User successfully logs in |
| Invalid Login | Appropriate validation message displayed |
| Logout | User redirected to login page |

## Data-Driven Testing

Test data is maintained externally in `testdata.csv`.

Example:

```csv
username,password,scenario
tomsmith,SuperSecretPassword!,validLogin
invaliduser,wrongpassword,invalidLogin
```

TestNG DataProvider reads the CSV data and executes the same test method with multiple data sets.

## Execution Results

Latest verified TestNG suite execution:

- Total tests: 3
- Passed: 3
- Failed: 0
- Skipped: 0

## How to Run the Project

### Prerequisites

- Java 17 or higher
- Maven
- Eclipse IDE (optional)
- Chrome or Firefox browser

### Steps

1. Clone the repository.
2. Import the project as an existing Maven project.
3. Update Maven dependencies.
4. Configure browser and application URL in `config.properties`.
5. Run `testng.xml` as a TestNG Suite.

## Future Enhancements

- REST Assured API automation
- JDBC database validation
- Cucumber BDD integration
- Allure reporting
- Jenkins CI/CD integration
- GitHub Actions integration

## Author

SDET Automation Portfolio Project
