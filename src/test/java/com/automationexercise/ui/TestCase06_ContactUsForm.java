package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import com.automationexercise.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Epic("Contact Us")
@Feature("Contact Us Form Submission")
public class TestCase06_ContactUsForm extends BaseUITest {

    @Test
    @Description("Test Case 6: Contact Us Form")
    @Severity(SeverityLevel.NORMAL)
    @Story("User should be able to submit contact form successfully")
    public void testContactUsForm() throws IOException {
        HomePage homePage = new HomePage();
        ContactUsPage contactUsPage = new ContactUsPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Contact Us' button");
        homePage.clickContactUs();

        Allure.step("Verify 'GET IN TOUCH' is visible");
        contactUsPage.isGetInTouchVisible();

        Allure.step("Enter name, email, subject and message");
        contactUsPage.fillContactForm(
            TestDataGenerator.generateName(),
            TestDataGenerator.generateEmail(),
            "Test Subject",
            "This is a test message for contact form."
        );

        Allure.step("Upload file");
        Path tempFile = Files.createTempFile("test", ".txt");
        Files.write(tempFile, "Test file content".getBytes());
        contactUsPage.uploadFile(tempFile.toAbsolutePath().toString());

        Allure.step("Click 'Submit' button");
        contactUsPage.clickSubmit();

        Allure.step("Click OK button");
        contactUsPage.acceptAlert();

        Allure.step("Verify success message 'Success! Your details have been submitted successfully.' is visible");
        contactUsPage.isSuccessMessageVisible();

        Allure.step("Click 'Home' button and verify that landed to home page successfully");
        contactUsPage.clickHomeButton();
        homePage.isHomePageVisible();

        Files.deleteIfExists(tempFile);
    }
}
