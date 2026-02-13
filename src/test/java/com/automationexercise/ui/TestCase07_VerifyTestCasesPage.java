package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("Navigation")
@Feature("Test Cases Page Navigation")
public class TestCase07_VerifyTestCasesPage extends BaseUITest {

    @Test
    @Description("Test Case 7: Verify Test Cases Page")
    @Severity(SeverityLevel.MINOR)
    @Story("User should be able to navigate to test cases page")
    public void testVerifyTestCasesPage() {
        HomePage homePage = new HomePage();
        TestCasesPage testCasesPage = new TestCasesPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Test Cases' button");
        homePage.clickTestCases();

        Allure.step("Verify user is navigated to test cases page successfully");
        testCasesPage.isTestCasesPageVisible();
    }
}
