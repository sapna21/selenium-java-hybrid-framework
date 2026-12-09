# Selenium Java Hybrid Automation Framework

## Project Overview

This is a Java-based test automation framework designed to automate both Web UI and REST API testing.

The framework uses Selenium WebDriver for UI automation and REST Assured for API testing. It follows the Page Object Model (POM) design pattern and uses reusable components to improve maintainability, scalability, and test execution.

The project includes data-driven testing, parallel execution, API authentication testing, JSON Schema validation, HTML reporting, and CI/CD integration using GitHub Actions.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | UI automation |
| REST Assured | API automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Page Object Model | Framework design pattern |
| ThreadLocal | Parallel WebDriver management |
| CSV | External test data |
| Properties files | Configuration management |
| WireMock | Mock API authentication scenarios |
| JSON Schema Validator | API response schema validation |
| Extent Reports | HTML test reporting |
| Git & GitHub | Version control |
| GitHub Actions | CI/CD automation |

## Framework Features

### UI Automation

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

### API Automation

- REST Assured API automation
- GET, POST, PATCH, and DELETE request testing
- Positive and negative API testing
- Reusable API request specification
- Centralized API endpoints
- Environment-based configuration (QA and Staging)
- Response-time validation
- JSON Schema validation
- API authentication testing
- Reusable authentication utilities
- Extent HTML API reporting

### Authentication Testing

The framework includes practice scenarios for:

- Basic Authentication
- Bearer Token Authentication
- OAuth 2.0 Client Credentials
- JWT Authentication
- API Key Authentication

WireMock is used to simulate authentication responses, including successful and unsuccessful authentication scenarios. These tests demonstrate client-side request handling and mocked server responses rather than verification against real authentication providers.

## API Framework Design

The API framework uses reusable utility classes:

| Class | Responsibility |
|---|---|
| APIConfig | Loads environment-specific configuration |
| APIBase | Creates reusable request specifications |
| APIEndpoints | Centralizes API endpoint paths |
| AuthUtils | Provides reusable authentication methods |
| APIExtentReport | Manages API HTML reporting |
| APIReportListener | Integrates reporting with TestNG |

## Project Structure

```text
selenium-java-hybrid-framework
│
├── .github
│   └── workflows
│       └── selenium-tests.yml
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.sdet
│   │           ├── config
│   │           ├── driver
│   │           ├── pages
│   │           └── utilities
│   │
│   └── test
│       ├── java
│       │   └── com.sdet
│       │       ├── base
│       │       ├── tests
│       │       ├── api
│       │       └── apiUtils
│       │
│       └── resources
│           ├── config.properties
│           ├── api.properties
│           ├── testdata.csv
│           └── user-schema.json
│
├── .gitignore
├── pom.xml
├── testng.xml
└── api-testng.xml
```

## Test Scenarios

### UI Test Scenarios

| Test Scenario | Expected Result |
|---|---|
| Valid Login | User successfully logs in |
| Invalid Login | Appropriate validation message displayed |
| Logout | User redirected to login page |

### API Test Scenarios

| Test Scenario | Expected Result |
|---|---|
| GET User | Verify user details |
| GET Invalid User | Verify unsuccessful response |
| Create User | Verify resource creation response |
| Update User | Verify updated response data |
| Delete User | Verify deletion response |
| Authentication Tests | Verify valid and invalid authentication scenarios |

## Data-Driven Testing

UI test data is maintained externally in `testdata.csv`.

Example:

```csv
username,password,scenario
tomsmith,SuperSecretPassword!,validLogin
invaliduser,wrongpassword,invalidLogin
```

TestNG DataProvider reads the CSV data and executes the same test method with multiple data sets.

## Execution Results

Latest locally verified results:

**UI Automation**
- Total tests: 3
- Passed: 3
- Failed: 0
- Skipped: 0

**API Automation**
- Total tests: 18
- Passed: 18
- Failed: 0
- Skipped: 0

## CI/CD Integration

GitHub Actions is configured to automate UI and API test execution.

The workflow:
- Triggers on pushes and pull requests to the main branch.
- Supports manual execution.
- Sets up Java 17.
- Executes the Selenium TestNG suite.
- Executes the REST Assured API TestNG suite.
- Uploads test reports and screenshots as workflow artifacts.

The latest verified GitHub Actions workflow completed successfully.

## How to Run the Project

### Prerequisites

- Java 17 or higher
- Maven
- Eclipse IDE (optional)
- Chrome or Firefox browser

### Run UI Tests

```bash
mvn clean test -Dheadless=true -Dsurefire.suiteXmlFiles=testng.xml
```

### Run API Tests

```bash
mvn test -Dsurefire.suiteXmlFiles=api-testng.xml -Denvironment=qa
```

To run against the staging configuration:

```bash
mvn test -Dsurefire.suiteXmlFiles=api-testng.xml -Denvironment=staging
```

### Execution Steps

1. Clone the repository.
2. Import the project as an existing Maven project.
3. Update Maven dependencies.
4. Configure browser and application settings in `config.properties`.
5. Configure API environments in `api.properties`.
6. Run the required TestNG suite.

## Future Enhancements

- JDBC database validation
- Cucumber BDD integration
- Allure reporting
- Additional API integration and test scenarios

## GitHub Repository

[selenium-java-hybrid-framework](https://github.com/sapna21/selenium-java-hybrid-framework)

## Author

SDET Automation Portfolio Project