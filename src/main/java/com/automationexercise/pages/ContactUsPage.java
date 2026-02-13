package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.Alert;

public class ContactUsPage extends BasePage {

    @FindBy(css = "h2[class='title text-center']")
    private WebElement getInTouchTitle;

    @FindBy(css = "input[data-qa='name']")
    private WebElement nameInput;

    @FindBy(css = "input[data-qa='email']")
    private WebElement emailInput;

    @FindBy(css = "input[data-qa='subject']")
    private WebElement subjectInput;

    @FindBy(css = "textarea[data-qa='message']")
    private WebElement messageInput;

    @FindBy(css = "input[name='upload_file']")
    private WebElement uploadFileInput;

    @FindBy(css = "input[data-qa='submit-button']")
    private WebElement submitButton;

    @FindBy(css = "div[class='status alert alert-success']")
    private WebElement successMessage;

    @FindBy(css = "a[href='/'] span")
    private WebElement homeButton;

    public boolean isGetInTouchVisible() {
        return isDisplayed(getInTouchTitle);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        sendKeys(nameInput, name);
        sendKeys(emailInput, email);
        sendKeys(subjectInput, subject);
        sendKeys(messageInput, message);
    }

    public void uploadFile(String filePath) {
        uploadFileInput.sendKeys(filePath);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public void acceptAlert() {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public boolean isSuccessMessageVisible() {
        return isDisplayed(successMessage);
    }

    public void clickHomeButton() {
        click(homeButton);
    }
}
