package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import com.automationexercise.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

@Epic("User Logout")
@Feature("User Logout Functionality")
public class TestCase04_LogoutUser extends BaseUITest {

    private String email;
    private String password;
    private String name;

    @BeforeMethod
    public void createTestUser() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        SignupPage signupPage = new SignupPage();
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage();

        name = TestDataGenerator.generateName();
        email = TestDataGenerator.generateEmail();
        password = TestDataGenerator.generatePassword();

        homePage.clickSignupLogin();
        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(email);
        loginPage.clickSignupButton();
        signupPage.selectTitle("Mr");
        signupPage.fillAccountDetails(name, email, password, "1", "1", "1990");
        signupPage.fillAddressDetails("John", "Doe", "Test Company", 
                                     "123 Main St", "Apt 4", "United States",
                                     "California", "Los Angeles", "90001", "1234567890");
        signupPage.clickCreateAccount();
        accountCreatedPage.clickContinue();
    }

    @Test
    @Description("Test Case 4: Logout User")
    @Severity(SeverityLevel.NORMAL)
    @Story("User should be able to logout successfully")
    public void testLogoutUser() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        LoggedInPage loggedInPage = new LoggedInPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Signup / Login' button");
        homePage.clickSignupLogin();

        Allure.step("Verify 'Login to your account' is visible");
        loginPage.isLoginToAccountVisible();

        Allure.step("Enter correct email address and password");
        loginPage.enterLoginEmail(email);
        loginPage.enterLoginPassword(password);

        Allure.step("Click 'login' button");
        loginPage.clickLoginButton();

        Allure.step("Verify that 'Logged in as username' is visible");
        loggedInPage.isLoggedInAsUsernameVisible();

        Allure.step("Click 'Logout' button");
        loggedInPage.clickLogout();

        Allure.step("Verify that user is navigated to login page");
        Assert.assertTrue(loginPage.isLoginToAccountVisible(), 
                         "User should be navigated to login page");
    }
}
