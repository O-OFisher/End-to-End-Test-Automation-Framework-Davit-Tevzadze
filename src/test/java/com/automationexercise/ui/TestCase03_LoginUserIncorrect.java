package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.Test;
import org.testng.Assert;

@Epic("User Login")
@Feature("User Login with Invalid Credentials")
public class TestCase03_LoginUserIncorrect extends BaseUITest {

    @Test
    @Description("Test Case 3: Login User with incorrect email and password")
    @Severity(SeverityLevel.NORMAL)
    @Story("User should see error message when login with invalid credentials")
    public void testLoginUserIncorrect() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Signup / Login' button");
        homePage.clickSignupLogin();

        Allure.step("Verify 'Login to your account' is visible");
        loginPage.isLoginToAccountVisible();

        Allure.step("Enter incorrect email address and password");
        loginPage.enterLoginEmail("incorrect@test.com");
        loginPage.enterLoginPassword("wrongpassword");

        Allure.step("Click 'login' button");
        loginPage.clickLoginButton();

        Allure.step("Verify error 'Your email or password is incorrect!' is visible");
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Your email or password is incorrect!"), 
                         "Error message should be displayed");
    }
}
