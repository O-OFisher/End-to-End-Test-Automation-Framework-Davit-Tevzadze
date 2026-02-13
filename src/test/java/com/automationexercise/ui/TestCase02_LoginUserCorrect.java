package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import com.automationexercise.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("User Login")
@Feature("User Login with Valid Credentials")
public class TestCase02_LoginUserCorrect extends BaseUITest {

    private String email;
    private String password;
    private String name;

    @BeforeMethod
    public void createTestUser() {
        // Create a user account first for login test
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        SignupPage signupPage = new SignupPage();
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage();
        LoggedInPage loggedInPage = new LoggedInPage();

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
        loggedInPage.clickLogout();
    }

    @Test
    @Description("Test Case 2: Login User with correct email and password")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User should be able to login with valid credentials")
    public void testLoginUserCorrect() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        LoggedInPage loggedInPage = new LoggedInPage();
        AccountDeletedPage accountDeletedPage = new AccountDeletedPage();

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

        Allure.step("Click 'Delete Account' button");
        loggedInPage.clickDeleteAccount();

        Allure.step("Verify that 'ACCOUNT DELETED!' is visible");
        accountDeletedPage.isAccountDeletedVisible();
    }
}
