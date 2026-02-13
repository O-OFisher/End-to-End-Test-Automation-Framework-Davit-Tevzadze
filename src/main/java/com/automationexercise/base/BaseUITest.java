package com.automationexercise.base;

import com.automationexercise.utils.AllureAttachment;
import com.automationexercise.utils.WebDriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseUITest {
    protected WebDriver driver;
    protected static final String BASE_URL = "https://automationexercise.com";

    @BeforeMethod
    public void setUp() {
        driver = WebDriverManager.getDriver();
        driver.get(BASE_URL);
        Allure.step("Navigate to " + BASE_URL);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            AllureAttachment.attachScreenshotToAllure(driver, "Screenshot on Failure");
        }
        WebDriverManager.quitDriver();
    }
}
