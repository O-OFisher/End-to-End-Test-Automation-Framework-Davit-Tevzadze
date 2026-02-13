package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountDeletedPage extends BasePage {

    @FindBy(css = "h2[data-qa='account-deleted']")
    private WebElement accountDeletedTitle;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;

    public boolean isAccountDeletedVisible() {
        return isDisplayed(accountDeletedTitle);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
