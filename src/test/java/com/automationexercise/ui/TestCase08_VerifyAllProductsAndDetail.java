package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("Products")
@Feature("Products List and Detail Page")
public class TestCase08_VerifyAllProductsAndDetail extends BaseUITest {

    @Test
    @Description("Test Case 8: Verify All Products and product detail page")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User should be able to view all products and product details")
    public void testVerifyAllProductsAndDetail() {
        HomePage homePage = new HomePage();
        ProductsPage productsPage = new ProductsPage();
        ProductDetailPage productDetailPage = new ProductDetailPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Products' button");
        homePage.clickProducts();

        Allure.step("Verify user is navigated to ALL PRODUCTS page successfully");
        productsPage.isAllProductsPageVisible();

        Allure.step("The products list is visible");
        productsPage.isProductsListVisible();

        Allure.step("Click on 'View Product' of first product");
        productsPage.clickFirstProductView();

        Allure.step("User is landed to product detail page");
        productDetailPage.isProductDetailVisible();

        Allure.step("Verify that detail detail is visible: product name, category, price, availability, condition, brand");
        productDetailPage.verifyProductDetails();
    }
}
