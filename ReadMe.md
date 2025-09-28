# NinjaDemo - E2E Test Automation Framework

A comprehensive end-to-end test automation framework built with Java, Selenium, and Cucumber for testing web applications. This framework demonstrates best practices in test automation with a focus on maintainability, readability, and scalability.

## Framework Architecture
src/ ├── test/ │ ├── java/ │ │ ├── drivermanager/ # WebDriver management │ │ ├── pages/ # Page Object Model classes │ │ ├── runner/ # Test runner configuration │ │ ├── stepdefinitions/ # Cucumber step definitions │ │ └── utility/ # Utility classes and helpers │ └── resources/ │ └── features/ # Gherkin feature files


## 🛠 Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming language |
| Selenium WebDriver | 4.35.0 | Browser automation |
| Cucumber | 7.29.0 | BDD framework |
| JUnit | 5.13.4 | Test framework |
| Allure | 2.30.0 | Test reporting |
| Gradle | Latest | Build automation |
| SLF4J | 2.0.17 | Logging |

## Key Features

- **Page Object Model (POM)**: Clean separation of test logic and page elements
- **Behavior Driven Development**: Gherkin-based readable test scenarios
- **Cross-Browser Support**: Chrome, Firefox, Edge, Safari
- **Headless Execution**: Support for CI/CD pipelines
- **Rich Reporting**: Allure and HTML reports with screenshots
- **Thread-Safe**: ThreadLocal WebDriver management
- **Utility Classes**: Reusable SeleniumUtils for common operations
- **Tag-Based Execution**: Run specific test suites using tags
- **Comprehensive Logging**: Detailed test execution logs

## Getting Started

### Prerequisites

- **Java 17** or higher
- **Gradle** (wrapper included)
- **Chrome/Firefox/Edge** browser installed
- **Git** for version control

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd NinjaDemo
   ```

2. **Verify Java installation**
   ```bash
   java -version
   ```

3. **Build the project**
   ```bash
   ./gradlew clean build
   ```

## Running Tests

### Run All Tests
```bash
./gradlew cucumberTests  
```

### Run Specific Tags

# Run only login tests
```bash
./gradlew cucumberTests -Dcucumber.filter.tags="@login"
```

# Run only registration tests
```bash
./gradlew cucumberTests -Dcucumber.filter.tags="@registration"
```
# Run smoke tests
```bash
./gradlew cucumberTests -Dcucumber.filter.tags="@smoke"
```
# Run regression tests (login and registration)
```bash
./gradlew cucumberTests -Dcucumber.filter.tags="@login or @registration"
```
