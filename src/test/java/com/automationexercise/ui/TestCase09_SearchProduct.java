package com.automationexercise.ui;

import com.automationexercise.base.BaseUITest;
import com.automationexercise.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("Products")
@Feature("Product Search Functionality")
public class TestCase09_SearchProduct extends BaseUITest {

    @Test
    @Description("Test Case 9: Search Product")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User should be able to search for products")
    public void testSearchProduct() {
        HomePage homePage = new HomePage();
        ProductsPage productsPage = new ProductsPage();

        Allure.step("Verify that home page is visible successfully");
        homePage.isHomePageVisible();

        Allure.step("Click on 'Products' button");
        homePage.clickProducts();

        Allure.step("Verify user is navigated to ALL PRODUCTS page successfully");
        productsPage.isAllProductsPageVisible();

        Allure.step("Enter product name in search input and click search button");
        productsPage.searchProduct("top");

        Allure.step("Verify 'SEARCHED PRODUCTS' is visible");
        productsPage.isSearchedProductsVisible();

        Allure.step("Verify all the products related to search are visible");
        productsPage.areSearchedProductsVisible();
    }
}
