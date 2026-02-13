package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(css = "h2[class='title text-center']")
    private WebElement allProductsTitle;

    @FindBy(css = "div[class='features_items']")
    private WebElement productsList;

    @FindBy(css = "a[href='/product_details/1']")
    private WebElement firstProductViewButton;

    @FindBy(id = "search_product")
    private WebElement searchProductInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = "h2[class='title text-center']")
    private WebElement searchedProductsTitle;

    @FindBy(css = "div[class='productinfo text-center'] a")
    private List<WebElement> addToCartButtons;

    @FindBy(css = "div[class='productinfo text-center']")
    private List<WebElement> productItems;

    @FindBy(css = "button[class='btn btn-success close-modal btn-block']")
    private WebElement continueShoppingButton;

    @FindBy(css = "a[href='/view_cart'] u")
    private WebElement viewCartButton;

    @FindBy(css = "div[class='brands_products']")
    private WebElement brandsSection;

    @FindBy(css = "a[href='/brand_products/Polo']")
    private WebElement poloBrandLink;

    @FindBy(css = "a[href='/brand_products/H&M']")
    private WebElement hmBrandLink;

    public boolean isAllProductsPageVisible() {
        return isDisplayed(allProductsTitle) && getText(allProductsTitle).contains("ALL PRODUCTS");
    }

    public boolean isProductsListVisible() {
        return isDisplayed(productsList);
    }

    public void clickFirstProductView() {
        click(firstProductViewButton);
    }

    public void searchProduct(String productName) {
        sendKeys(searchProductInput, productName);
        click(searchButton);
    }

    public boolean isSearchedProductsVisible() {
        return isDisplayed(searchedProductsTitle) && 
               getText(searchedProductsTitle).contains("SEARCHED PRODUCTS");
    }

    public boolean areSearchedProductsVisible() {
        return !productItems.isEmpty();
    }

    public void addFirstProductToCart() {
        if (!addToCartButtons.isEmpty()) {
            scrollToElement(addToCartButtons.get(0));
            click(addToCartButtons.get(0));
        }
    }

    public void addSecondProductToCart() {
        if (addToCartButtons.size() > 1) {
            scrollToElement(addToCartButtons.get(1));
            click(addToCartButtons.get(1));
        }
    }

    public void clickContinueShopping() {
        waitForElement(continueShoppingButton);
        click(continueShoppingButton);
    }

    public void clickViewCart() {
        click(viewCartButton);
    }

    public boolean isBrandsSectionVisible() {
        return isDisplayed(brandsSection);
    }

    public void clickPoloBrand() {
        click(poloBrandLink);
    }

    public void clickHMBrand() {
        click(hmBrandLink);
    }

    public boolean isBrandPageVisible(String brandName) {
        return driver.getCurrentUrl().contains("brand_products/" + brandName);
    }
}
