package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignupPage extends BasePage {

    @FindBy(css = "h2[class='title text-center'] b")
    private WebElement enterAccountInformationTitle;

    @FindBy(id = "id_gender1")
    private WebElement titleMrRadio;

    @FindBy(id = "id_gender2")
    private WebElement titleMrsRadio;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "days")
    private WebElement daysDropdown;

    @FindBy(id = "months")
    private WebElement monthsDropdown;

    @FindBy(id = "years")
    private WebElement yearsDropdown;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement specialOffersCheckbox;

    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "company")
    private WebElement companyInput;

    @FindBy(id = "address1")
    private WebElement address1Input;

    @FindBy(id = "address2")
    private WebElement address2Input;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberInput;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    public boolean isEnterAccountInformationVisible() {
        return isDisplayed(enterAccountInformationTitle);
    }

    public void selectTitle(String title) {
        if (title.equalsIgnoreCase("Mr")) {
            click(titleMrRadio);
        } else {
            click(titleMrsRadio);
        }
    }

    public void fillAccountDetails(String name, String email, String password, 
                                   String day, String month, String year) {
        sendKeys(nameInput, name);
        sendKeys(emailInput, email);
        sendKeys(passwordInput, password);
        
        org.openqa.selenium.support.ui.Select daysSelect = 
            new org.openqa.selenium.support.ui.Select(daysDropdown);
        daysSelect.selectByValue(day);
        
        org.openqa.selenium.support.ui.Select monthsSelect = 
            new org.openqa.selenium.support.ui.Select(monthsDropdown);
        monthsSelect.selectByValue(month);
        
        org.openqa.selenium.support.ui.Select yearsSelect = 
            new org.openqa.selenium.support.ui.Select(yearsDropdown);
        yearsSelect.selectByValue(year);
    }

    public void selectNewsletter() {
        if (!newsletterCheckbox.isSelected()) {
            click(newsletterCheckbox);
        }
    }

    public void selectSpecialOffers() {
        if (!specialOffersCheckbox.isSelected()) {
            click(specialOffersCheckbox);
        }
    }

    public void fillAddressDetails(String firstName, String lastName, String company,
                                   String address1, String address2, String country,
                                   String state, String city, String zipcode, String mobile) {
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(companyInput, company);
        sendKeys(address1Input, address1);
        sendKeys(address2Input, address2);
        
        org.openqa.selenium.support.ui.Select countrySelect = 
            new org.openqa.selenium.support.ui.Select(countryDropdown);
        countrySelect.selectByValue(country);
        
        sendKeys(stateInput, state);
        sendKeys(cityInput, city);
        sendKeys(zipcodeInput, zipcode);
        sendKeys(mobileNumberInput, mobile);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }
}
