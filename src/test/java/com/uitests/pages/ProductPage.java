package com.uitests.pages;

import com.uitests.utilities.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class ProductPage {

    public ProductPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }


    @FindBy (className = "inventory_item")
    public WebElement productList;

    @FindBy (className = "product_sort_container")
    public WebElement sortDropDown;

    @FindBy (className = "inventory_item_price")
    public List<WebElement> productPrices;

    @FindBy (id = "add-to-cart-sauce-labs-backpack")
    public WebElement addFirstProductButton;



    public boolean isProductListDisplayed() {
        return productList != null && productList.isDisplayed();
    }

    public void sortBy (String option) {
        sortDropDown.sendKeys(option);
    }

    public List<Double> getProductPrices() {
        return productPrices.stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public void addFirstProductToCart() {
        addFirstProductButton.click();

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector(".shopping_cart_badge"), "1"));
    }

}


