# End-to-End Test Automation Framework

## Project Information

**Creator:** Davit Tevzadze

**Project Description:** This is a comprehensive test automation framework for the Automation Exercise website, implementing both UI and API test cases using Java, Selenium WebDriver, TestNG, and RestAssured.

## Technology Stack

- **Java** 11
- **Selenium WebDriver** 4.15.0
- **TestNG** 7.8.0
- **RestAssured** 5.3.2
- **Maven** (Build Tool)
- **Allure Reporting** 2.24.0
- **Page Object Model (POM)** Design Pattern

## Project Structure

```
test-automation-framework/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── automationexercise/
│   │               ├── base/
│   │               │   ├── BasePage.java
│   │               │   ├── BaseUITest.java
│   │               │   └── BaseAPITest.java
│   │               ├── pages/
│   │               │   ├── HomePage.java
│   │               │   ├── LoginPage.java
│   │               │   ├── SignupPage.java
│   │               │   ├── ProductsPage.java
│   │               │   └── ... (other page objects)
│   │               └── utils/
│   │                   ├── WebDriverManager.java
│   │                   ├── TestDataGenerator.java
│   │                   └── AllureAttachment.java
│   └── test/
│       └── java/
│           └── com/
│               └── automationexercise/
│                   ├── ui/
│                   │   ├── TestCase01_RegisterUser.java
│                   │   ├── TestCase02_LoginUserCorrect.java
│                   │   └── ... (10 UI test cases)
│                   └── api/
│                       ├── API01_GetAllProductsList.java
│                       ├── API02_PostToAllProductsList.java
│                       └── ... (10 API test cases)
├── pom.xml
├── testng.xml
├── allure.properties
└── README.md
```

## Test Cases Mapping

All test cases have been automated by **Davit Tevzadze**.

### UI Test Cases (10 Test Cases)

| Test Case ID | Test Case Name | Test Class | Status |
|-------------|----------------|------------|--------|
| Test Case 1 | Register User | `TestCase01_RegisterUser.java` | ✅ Automated |
| Test Case 2 | Login User with correct email and password | `TestCase02_LoginUserCorrect.java` | ✅ Automated |
| Test Case 3 | Login User with incorrect email and password | `TestCase03_LoginUserIncorrect.java` | ✅ Automated |
| Test Case 4 | Logout User | `TestCase04_LogoutUser.java` | ✅ Automated |
| Test Case 5 | Register User with existing email | `TestCase05_RegisterUserExistingEmail.java` | ✅ Automated |
| Test Case 6 | Contact Us Form | `TestCase06_ContactUsForm.java` | ✅ Automated |
| Test Case 7 | Verify Test Cases Page | `TestCase07_VerifyTestCasesPage.java` | ✅ Automated |
| Test Case 8 | Verify All Products and product detail page | `TestCase08_VerifyAllProductsAndDetail.java` | ✅ Automated |
| Test Case 9 | Search Product | `TestCase09_SearchProduct.java` | ✅ Automated |
| Test Case 10 | Verify Subscription in home page | `TestCase10_VerifySubscriptionHomePage.java` | ✅ Automated |

**Reference:** [UI Test Cases](https://automationexercise.com/test_cases)

### API Test Cases (10 Test Cases)

| API ID | API Name | Test Class | Status |
|--------|----------|------------|--------|
| API 1 | Get All Products List | `API01_GetAllProductsList.java` | ✅ Automated |
| API 2 | POST To All Products List | `API02_PostToAllProductsList.java` | ✅ Automated |
| API 3 | Get All Brands List | `API03_GetAllBrandsList.java` | ✅ Automated |
| API 4 | PUT To All Brands List | `API04_PutToAllBrandsList.java` | ✅ Automated |
| API 5 | POST To Search Product | `API05_PostToSearchProduct.java` | ✅ Automated |
| API 6 | POST To Search Product without search_product parameter | `API06_PostToSearchProductWithoutParameter.java` | ✅ Automated |
| API 7 | POST To Verify Login with valid details | `API07_PostToVerifyLoginValidDetails.java` | ✅ Automated |
| API 8 | POST To Verify Login without email parameter | `API08_PostToVerifyLoginWithoutEmail.java` | ✅ Automated |
| API 9 | DELETE To Verify Login | `API09_DeleteToVerifyLogin.java` | ✅ Automated |
| API 10 | POST To Verify Login with invalid details | `API10_PostToVerifyLoginInvalidDetails.java` | ✅ Automated |

**Reference:** [API List](https://automationexercise.com/api_list)

**Total Automated Test Cases:** 20 (10 UI + 10 API)

## Prerequisites

Before running the tests, ensure you have the following installed:

1. **Java JDK 11** or higher
   - Check installation: `java -version`

2. **Maven 3.6+**
   - Check installation: `mvn -version`

3. **Chrome Browser** (for UI tests)
   - ChromeDriver will be automatically downloaded by WebDriverManager

4. **Internet Connection** (for accessing the test website and downloading dependencies)

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd test-automation-framework
```

2. Install dependencies using Maven:
```bash
mvn clean install
```

## Running Tests

### Run All Tests

To run all UI and API tests:
```bash
mvn clean test
```

### Run UI Tests Only

```bash
mvn clean test -Dtest=com.automationexercise.ui.*
```

### Run API Tests Only

```bash
mvn clean test -Dtest=com.automationexercise.api.*
```

### Run Specific Test Class

```bash
mvn clean test -Dtest=TestCase01_RegisterUser
```

### Run Tests in Parallel

Tests are configured to run in parallel by default using TestNG. The configuration is in `testng.xml`:
- Parallel execution: `methods`
- Thread count: 3

To modify parallel execution, edit `testng.xml`.

### Run Tests with Different Browser

By default, tests run in Chrome. To use a different browser:
```bash
mvn clean test -Dbrowser=firefox
# or
mvn clean test -Dbrowser=edge
```

### Run Tests in Headless Mode

```bash
mvn clean test -Dheadless=true
```

## Generating Allure Reports

### Generate Report

After running tests, generate the Allure report:
```bash
mvn allure:report
```

### Serve Report

To view the report in your browser:
```bash
mvn allure:serve
```

This will:
1. Generate the Allure report
2. Start a local server
3. Open the report in your default browser

The report will be available at `http://localhost:port`

### Generate Report Only (without serving)

```bash
mvn allure:report
```

The report will be generated in `target/allure-report/index.html`

## Report Features

The Allure reports include:

1. **Test Steps** - Detailed step-by-step execution
2. **Screenshots** - Automatic screenshots for failed UI tests
3. **API Attachments** - Request and response details for API tests
4. **Test History** - Execution history and trends
5. **Categories** - Grouped by severity and status
6. **Timeline** - Test execution timeline

## Framework Features

### Page Object Model (POM)
- All UI pages are implemented using the Page Object Model pattern
- Pages are located in `src/main/java/com/automationexercise/pages/`
- Each page class contains web elements and page-specific methods

### Explicit Waits
- All waits are explicit using WebDriverWait
- No hard-coded Thread.sleep() calls
- Default wait timeout: 20 seconds

### Parallel Execution
- Tests can run in parallel using TestNG
- Configured in `testng.xml`
- Thread-safe WebDriver management using ThreadLocal

### Test Data Management
- Dynamic test data generation using `TestDataGenerator`
- Generates unique emails, names, passwords for each test run

### Error Handling
- Screenshots automatically captured on test failure
- Detailed error messages in Allure reports

## Configuration Files

### testng.xml
- TestNG suite configuration
- Parallel execution settings
- Test class organization

### pom.xml
- Maven project configuration
- Dependencies management
- Build plugins configuration

### allure.properties
- Allure report configuration
- Results and report directory paths

## Troubleshooting

### Common Issues

1. **WebDriver not found**
   - WebDriverManager automatically downloads drivers
   - Ensure internet connection is available
   - Check browser version compatibility

2. **Tests failing with timeout**
   - Increase wait timeouts in BasePage.java
   - Check network connectivity
   - Verify website is accessible

3. **Allure report not generating**
   - Ensure `mvn allure:report` is run after tests
   - Check `target/allure-results` directory exists
   - Verify Allure Maven plugin is configured correctly

4. **Parallel execution issues**
   - Reduce thread count in testng.xml
   - Check system resources (CPU, memory)
   - Ensure tests are thread-safe

## Best Practices Implemented

1. ✅ Page Object Model pattern
2. ✅ Explicit waits (no hard-coded waits)
3. ✅ Parallel test execution support
4. ✅ Comprehensive Allure reporting
5. ✅ Screenshot capture on failure
6. ✅ API request/response logging
7. ✅ Dynamic test data generation
8. ✅ Thread-safe WebDriver management
9. ✅ Clear separation of UI and API tests
10. ✅ Reusable utility classes

## Contact

**Creator:** Davit Tevzadze

For questions or issues, please refer to the repository issues section.

## License

This project is created for educational purposes as part of a final group project.

---

**Note:** All test cases have been automated by Davit Tevzadze as part of the final group project requirements.
