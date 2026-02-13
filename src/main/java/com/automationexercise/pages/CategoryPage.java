package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CategoryPage extends BasePage {

    @FindBy(css = "div[class='left-sidebar']")
    private WebElement leftSidebar;

    @FindBy(css = "a[href='#Women']")
    private WebElement womenCategory;

    @FindBy(css = "a[href='/category_products/1']")
    private WebElement womenDressLink;

    @FindBy(css = "h2[class='title text-center']")
    private WebElement categoryTitle;

    @FindBy(css = "a[href='#Men']")
    private WebElement menCategory;

    @FindBy(css = "a[href='/category_products/3']")
    private WebElement menTshirtLink;

    public boolean isCategoriesVisible() {
        return isDisplayed(leftSidebar);
    }

    public void clickWomenCategory() {
        click(womenCategory);
    }

    public void clickWomenDress() {
        click(womenDressLink);
    }

    public boolean isCategoryPageDisplayed(String category) {
        return isDisplayed(categoryTitle) && 
               getText(categoryTitle).contains(category.toUpperCase());
    }

    public void clickMenCategory() {
        click(menCategory);
    }

    public void clickMenTshirt() {
        click(menTshirtLink);
    }
}
