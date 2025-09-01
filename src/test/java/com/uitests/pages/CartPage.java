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

public class CartPage {

    public CartPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }


    @FindBy (className = "shopping_cart_badge")
    public WebElement shoppingCart;

    @FindBy (className = "shopping_cart_link")
    public WebElement shoppingCartLink;

    @FindBy (xpath = "//button[@id='remove-sauce-labs-backpack']")
    public WebElement removeButton;

    @FindBy (xpath = "//button[@id='checkout']")
    public WebElement checkoutButton;

    @FindBy (xpath = "//*[@data-test='inventory-item']")
    public List<WebElement> cartItems;

    public void openShoppingCart() {
        shoppingCartLink.click();

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("cart.html"));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("[data-test='inventory-item']"), 0));
    }



    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }

}
