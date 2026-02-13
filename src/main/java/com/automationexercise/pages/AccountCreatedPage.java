package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedPage extends BasePage {

    @FindBy(css = "h2[data-qa='account-created']")
    private WebElement accountCreatedTitle;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;

    public boolean isAccountCreatedVisible() {
        return isDisplayed(accountCreatedTitle);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
