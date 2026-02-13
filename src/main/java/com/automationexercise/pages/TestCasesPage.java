package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TestCasesPage extends BasePage {

    @FindBy(css = "h2[class='title text-center'] b")
    private WebElement testCasesTitle;

    public boolean isTestCasesPageVisible() {
        return driver.getCurrentUrl().contains("/test_cases") && 
               isDisplayed(testCasesTitle);
    }
}
