package com.uitests.step_definitions;

import com.uitests.pages.CartPage;
import com.uitests.pages.CheckOutPage;
import com.uitests.pages.ProductPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class US03_Cart_Step_Definitions {

    ProductPage productPage = new ProductPage();
    CartPage cartPage = new CartPage();
    CheckOutPage checkOutPage = new CheckOutPage();

    @When("I add the first product to the cart")
    public void i_add_the_first_product_to_the_cart() {

        productPage.addFirstProductToCart();
        cartPage.openShoppingCart();

    }

    @Then("the cart icon should show {int} item")
    public void the_cart_icon_should_show_item(Integer int1) {

        String actualCount = cartPage.shoppingCart.getText();
        Assert.assertEquals(actualCount, int1.toString());


    }

    @When("product was added to cart")
    public void productWasAddedToCart() {

        productPage.addFirstProductToCart();
        cartPage.openShoppingCart();

    }

    @And("remove the product from the cart")
    public void remove_the_product_from_the_cart() {

        cartPage.removeButton.click();

    }
    @Then("the cart should be empty")
    public void the_cart_should_be_empty() {

        Assert.assertTrue(cartPage.isCartEmpty());
    }


    @Given("I have a product in the cart")
    public void iHaveAProductInTheCart() {

        productPage.addFirstProductToCart();
        cartPage.openShoppingCart();

    }

    @When("I proceed to checkout and enter {string}, {string}, {string}")
    public void iProceedToCheckoutAndEnter(String arg0, String arg1, String arg2) {

        cartPage.checkoutButton.click();
        checkOutPage.firstNameField.sendKeys(arg0);
        checkOutPage.lastNameField.sendKeys(arg1);
        checkOutPage.zipCodeField.sendKeys(arg2);
        checkOutPage.continueButton.click();

    }

    @And("I finish the checkout")
    public void iFinishTheCheckout() {
        checkOutPage.finishButton.click();
    }

    @Then("I should see the confirmation message {string}")
    public void iShouldSeeTheConfirmationMessage(String arg0) {

        String actualMessage = checkOutPage.confirmationMessage.getText();
        Assert.assertEquals(actualMessage, arg0);

    }
}
