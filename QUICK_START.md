# Quick Start Guide

## Quick Commands

### 1. Install Dependencies
```bash
mvn clean install
```

### 2. Run All Tests
```bash
mvn clean test
```

### 3. Generate and View Allure Report
```bash
mvn allure:serve
```

### 4. Run Only UI Tests
```bash
mvn clean test -Dtest=com.automationexercise.ui.*
```

### 5. Run Only API Tests
```bash
mvn clean test -Dtest=com.automationexercise.api.*
```

## Test Execution Flow

1. **Compile the project:**
   ```bash
   mvn clean compile
   ```

2. **Run tests:**
   ```bash
   mvn test
   ```

3. **Generate report:**
   ```bash
   mvn allure:report
   ```

4. **View report:**
   ```bash
   mvn allure:serve
   ```

## Expected Results

After running `mvn clean test`, you should see:
- ✅ 10 UI tests executed
- ✅ 10 API tests executed
- ✅ Total: 20 test cases
- ✅ Allure results generated in `target/allure-results/`

## Report Location

- **Results:** `target/allure-results/`
- **Report:** `target/allure-report/`
- **View:** Run `mvn allure:serve` to open in browser

## Notes

- Tests run in parallel by default (3 threads)
- Screenshots are captured automatically on UI test failures
- API requests/responses are attached to Allure reports
- All test data is generated dynamically
