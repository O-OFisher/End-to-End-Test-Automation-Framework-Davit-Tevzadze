package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import com.automationexercise.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("Subscription")
@Feature("Subscription on Home Page")
public class TestCase10_VerifySubscriptionHomePage extends BaseUITest {

    @Test
    @Description("Test Case 10: Verify Subscription in home page")
    @Severity(SeverityLevel.NORMAL)
    @Story("User should be able to subscribe from home page")
    public void testVerifySubscriptionHomePage() {
        HomePage homePage = new HomePage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Scroll down to footer");
        homePage.scrollToSubscription();

        Allure.step("Verify text 'SUBSCRIPTION'");
        homePage.isSubscriptionVisible();

        Allure.step("Enter email address in input and click arrow button");
        homePage.enterSubscriptionEmail(TestDataGenerator.generateEmail());
        homePage.clickSubscriptionSubmit();

        Allure.step("Verify success message 'You have been successfully subscribed!' is visible");
        homePage.isSubscriptionSuccessMessageVisible();
    }
}
