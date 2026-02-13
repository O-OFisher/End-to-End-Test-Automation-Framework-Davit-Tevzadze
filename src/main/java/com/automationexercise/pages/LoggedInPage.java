package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoggedInPage extends BasePage {

    @FindBy(css = "a[href='/delete_account']")
    private WebElement deleteAccountButton;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;

    @FindBy(css = "li:nth-child(10) a")
    private WebElement loggedInAsUsername;

    public boolean isLoggedInAsUsernameVisible() {
        return isDisplayed(loggedInAsUsername);
    }

    public void clickDeleteAccount() {
        click(deleteAccountButton);
    }

    public void clickLogout() {
        click(logoutButton);
    }
}
