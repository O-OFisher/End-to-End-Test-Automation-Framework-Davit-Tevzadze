package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import com.automationexercise.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("User Registration")
@Feature("User Registration Flow")
public class TestCase01_RegisterUser extends BaseUITest {

    @Test
    @Description("Test Case 1: Register User - Complete user registration flow")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User should be able to register a new account successfully")
    public void testRegisterUser() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        SignupPage signupPage = new SignupPage();
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage();
        LoggedInPage loggedInPage = new LoggedInPage();
        AccountDeletedPage accountDeletedPage = new AccountDeletedPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Signup / Login' button");
        homePage.clickSignupLogin();

        Allure.step("Verify 'New User Signup!' is visible");
        loginPage.isNewUserSignupVisible();

        Allure.step("Enter name and email address");
        String name = TestDataGenerator.generateName();
        String email = TestDataGenerator.generateEmail();
        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(email);

        Allure.step("Click 'Signup' button");
        loginPage.clickSignupButton();

        Allure.step("Verify that 'ENTER ACCOUNT INFORMATION' is visible");
        signupPage.isEnterAccountInformationVisible();

        Allure.step("Fill details: Title, Name, Email, Password, Date of birth");
        signupPage.selectTitle("Mr");
        signupPage.fillAccountDetails(name, email, TestDataGenerator.generatePassword(), 
                                     "1", "1", "1990");

        Allure.step("Select checkbox 'Sign up for our newsletter!'");
        signupPage.selectNewsletter();

        Allure.step("Select checkbox 'Receive special offers from our partners!'");
        signupPage.selectSpecialOffers();

        Allure.step("Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number");
        signupPage.fillAddressDetails("John", "Doe", "Test Company", 
                                     "123 Main St", "Apt 4", "United States",
                                     "California", "Los Angeles", "90001", "1234567890");

        Allure.step("Click 'Create Account button'");
        signupPage.clickCreateAccount();

        Allure.step("Verify that 'ACCOUNT CREATED!' is visible");
        accountCreatedPage.isAccountCreatedVisible();

        Allure.step("Click 'Continue' button");
        accountCreatedPage.clickContinue();

        Allure.step("Verify that 'Logged in as username' is visible");
        loggedInPage.isLoggedInAsUsernameVisible();

        Allure.step("Click 'Delete Account' button");
        loggedInPage.clickDeleteAccount();

        Allure.step("Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button");
        accountDeletedPage.isAccountDeletedVisible();
        accountDeletedPage.clickContinue();
    }
}
