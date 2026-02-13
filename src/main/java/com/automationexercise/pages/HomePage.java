package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginButton;

    @FindBy(css = "a[href='/contact_us']")
    private WebElement contactUsButton;

    @FindBy(css = "a[href='/test_cases']")
    private WebElement testCasesButton;

    @FindBy(css = "a[href='/products']")
    private WebElement productsButton;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement cartButton;

    @FindBy(css = "div[class='logo pull-left']")
    private WebElement logo;

    @FindBy(css = "div[class='header-middle']")
    private WebElement headerMiddle;

    @FindBy(css = "h2[class='title text-center']")
    private WebElement subscriptionTitle;

    @FindBy(id = "susbscribe_email")
    private WebElement subscriptionEmailInput;

    @FindBy(id = "subscribe")
    private WebElement subscriptionSubmitButton;

    @FindBy(css = "div[class='alert-success alert']")
    private WebElement subscriptionSuccessMessage;

    @FindBy(css = "a[href='/product_details/1']")
    private WebElement firstProductViewButton;

    @FindBy(css = "div[class='recommended_items']")
    private WebElement recommendedItemsSection;

    @FindBy(css = "div[class='recommended_items'] a[data-product-id='2']")
    private WebElement recommendedProductAddToCart;

    @FindBy(css = "a[href='/view_cart'] u")
    private WebElement viewCartLink;

    public void clickSignupLogin() {
        click(signupLoginButton);
    }

    public void clickContactUs() {
        click(contactUsButton);
    }

    public void clickTestCases() {
        click(testCasesButton);
    }

    public void clickProducts() {
        click(productsButton);
    }

    public void clickCart() {
        click(cartButton);
    }

    public boolean isHomePageVisible() {
        return isDisplayed(logo) && isDisplayed(headerMiddle);
    }

    public void scrollToSubscription() {
        scrollToElement(subscriptionTitle);
    }

    public boolean isSubscriptionVisible() {
        return isDisplayed(subscriptionTitle);
    }

    public void enterSubscriptionEmail(String email) {
        sendKeys(subscriptionEmailInput, email);
    }

    public void clickSubscriptionSubmit() {
        click(subscriptionSubmitButton);
    }

    public boolean isSubscriptionSuccessMessageVisible() {
        return isDisplayed(subscriptionSuccessMessage);
    }

    public void clickFirstProductView() {
        click(firstProductViewButton);
    }

    public void scrollToRecommendedItems() {
        scrollToElement(recommendedItemsSection);
    }

    public boolean isRecommendedItemsVisible() {
        return isDisplayed(recommendedItemsSection);
    }

    public void clickRecommendedProductAddToCart() {
        click(recommendedProductAddToCart);
    }

    public void clickViewCartLink() {
        click(viewCartLink);
    }
}
