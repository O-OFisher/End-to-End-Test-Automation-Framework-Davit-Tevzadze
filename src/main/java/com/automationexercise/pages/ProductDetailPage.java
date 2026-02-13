package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductDetailPage extends BasePage {

    @FindBy(css = "div[class='product-information'] h2")
    private WebElement productName;

    @FindBy(css = "div[class='product-information'] p")
    private List<WebElement> productDetails;

    @FindBy(css = "div[class='product-information'] span span")
    private WebElement productPrice;

    @FindBy(css = "div[class='product-information'] p:nth-child(6)")
    private WebElement availability;

    @FindBy(css = "div[class='product-information'] p:nth-child(7)")
    private WebElement condition;

    @FindBy(css = "div[class='product-information'] p:nth-child(8)")
    private WebElement brand;

    @FindBy(id = "quantity")
    private WebElement quantityInput;

    @FindBy(css = "button[class='btn btn-default cart']")
    private WebElement addToCartButton;

    @FindBy(css = "a[href='/view_cart'] u")
    private WebElement viewCartButton;

    @FindBy(css = "a[href='#reviews']")
    private WebElement writeYourReviewSection;

    @FindBy(id = "name")
    private WebElement reviewNameInput;

    @FindBy(id = "email")
    private WebElement reviewEmailInput;

    @FindBy(id = "review")
    private WebElement reviewTextInput;

    @FindBy(id = "button-review")
    private WebElement submitReviewButton;

    @FindBy(css = "div[class='alert-success alert'] span")
    private WebElement reviewSuccessMessage;

    public boolean isProductDetailVisible() {
        return isDisplayed(productName);
    }

    public boolean verifyProductDetails() {
        return isDisplayed(productName) && 
               isDisplayed(productPrice) && 
               isDisplayed(availability) && 
               isDisplayed(condition) && 
               isDisplayed(brand);
    }

    public void increaseQuantity(int quantity) {
        sendKeys(quantityInput, String.valueOf(quantity));
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }

    public void clickViewCart() {
        click(viewCartButton);
    }

    public boolean isWriteYourReviewVisible() {
        scrollToElement(writeYourReviewSection);
        return isDisplayed(writeYourReviewSection);
    }

    public void fillReview(String name, String email, String review) {
        sendKeys(reviewNameInput, name);
        sendKeys(reviewEmailInput, email);
        sendKeys(reviewTextInput, review);
    }

    public void clickSubmitReview() {
        click(submitReviewButton);
    }

    public boolean isReviewSuccessMessageVisible() {
        return isDisplayed(reviewSuccessMessage) && 
               getText(reviewSuccessMessage).contains("Thank you for your review");
    }
}
