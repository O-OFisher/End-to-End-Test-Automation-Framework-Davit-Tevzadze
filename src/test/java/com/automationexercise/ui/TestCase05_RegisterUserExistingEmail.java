package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import com.automationexercise.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

@Epic("User Registration")
@Feature("User Registration with Existing Email")
public class TestCase05_RegisterUserExistingEmail extends BaseUITest {

    private String existingEmail;
    private String name;

    @BeforeMethod
    public void createExistingUser() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        SignupPage signupPage = new SignupPage();
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage();
        LoggedInPage loggedInPage = new LoggedInPage();

        name = TestDataGenerator.generateName();
        existingEmail = TestDataGenerator.generateEmail();
        String password = TestDataGenerator.generatePassword();

        homePage.clickSignupLogin();
        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(existingEmail);
        loginPage.clickSignupButton();
        signupPage.selectTitle("Mr");
        signupPage.fillAccountDetails(name, existingEmail, password, "1", "1", "1990");
        signupPage.fillAddressDetails("John", "Doe", "Test Company", 
                                     "123 Main St", "Apt 4", "United States",
                                     "California", "Los Angeles", "90001", "1234567890");
        signupPage.clickCreateAccount();
        accountCreatedPage.clickContinue();
        loggedInPage.clickLogout();
    }

    @Test
    @Description("Test Case 5: Register User with existing email")
    @Severity(SeverityLevel.NORMAL)
    @Story("User should see error when trying to register with existing email")
    public void testRegisterUserExistingEmail() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Signup / Login' button");
        homePage.clickSignupLogin();

        Allure.step("Verify 'New User Signup!' is visible");
        loginPage.isNewUserSignupVisible();

        Allure.step("Enter name and already registered email address");
        loginPage.enterSignupName(TestDataGenerator.generateName());
        loginPage.enterSignupEmail(existingEmail);

        Allure.step("Click 'Signup' button");
        loginPage.clickSignupButton();

        Allure.step("Verify error 'Email Address already exist!' is visible");
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Email Address already exist!"), 
                         "Error message should be displayed");
    }
}
