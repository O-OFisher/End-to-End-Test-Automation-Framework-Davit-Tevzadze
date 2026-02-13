package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = "table[id='cart_info_table'] tbody tr")
    private List<WebElement> cartItems;

    @FindBy(css = "a[class='cart_quantity_delete']")
    private List<WebElement> deleteButtons;

    @FindBy(css = "a[class='btn btn-default check_out']")
    private WebElement proceedToCheckoutButton;

    @FindBy(css = "h2[class='title text-center']")
    private WebElement subscriptionTitle;

    @FindBy(id = "susbscribe_email")
    private WebElement subscriptionEmailInput;

    @FindBy(id = "subscribe")
    private WebElement subscriptionSubmitButton;

    @FindBy(css = "div[class='alert-success alert']")
    private WebElement subscriptionSuccessMessage;

    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().contains("/view_cart");
    }

    public int getCartItemsCount() {
        return cartItems.size();
    }

    public boolean verifyProductInCart(String productName) {
        for (WebElement item : cartItems) {
            if (item.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    public void deleteFirstProduct() {
        if (!deleteButtons.isEmpty()) {
            click(deleteButtons.get(0));
        }
    }

    public void clickProceedToCheckout() {
        click(proceedToCheckoutButton);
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
}
