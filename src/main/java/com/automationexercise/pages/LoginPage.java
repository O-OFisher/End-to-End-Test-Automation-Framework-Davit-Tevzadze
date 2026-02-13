package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(css = "div[class='signup-form'] h2")
    private WebElement newUserSignupTitle;

    @FindBy(css = "div[class='login-form'] h2")
    private WebElement loginToAccountTitle;

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = "p[style='color: red;']")
    private WebElement errorMessage;

    public boolean isNewUserSignupVisible() {
        return isDisplayed(newUserSignupTitle);
    }

    public boolean isLoginToAccountVisible() {
        return isDisplayed(loginToAccountTitle);
    }

    public void enterSignupName(String name) {
        sendKeys(signupNameInput, name);
    }

    public void enterSignupEmail(String email) {
        sendKeys(signupEmailInput, email);
    }

    public void clickSignupButton() {
        click(signupButton);
    }

    public void enterLoginEmail(String email) {
        sendKeys(loginEmailInput, email);
    }

    public void enterLoginPassword(String password) {
        sendKeys(loginPasswordInput, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public String getErrorMessage() {
        waitForElement(errorMessage);
        return getText(errorMessage);
    }
}
