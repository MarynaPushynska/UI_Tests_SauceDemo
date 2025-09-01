package com.uitests.step_definitions;

import com.uitests.pages.LoginPage;
import com.uitests.pages.ProductPage;
import com.uitests.utilities.ConfigurationReader;
import com.uitests.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class US02_Product_Catalogue_StepDefinitions {

    LoginPage loginPage = new LoginPage();
    ProductPage productPage = new ProductPage();

    @Given("I am logged in as {string} with password {string}")
    public void i_am_logged_in_as_with_password(String string, String string2) {

        Driver.getDriver().get(ConfigurationReader.getProperty("url"));
        loginPage.login(string, string2);
        loginPage.submitButton.click();

    }
    @Then("I should see the product list with at least {int} item")
    public void i_should_see_the_product_list_with_at_least_item(Integer int1) {

        Assert.assertTrue(productPage.isProductListDisplayed());

    }

    @When("I sort products by {string}")
    public void iSortProductsBy(String arg0) {

        productPage.sortBy(arg0);

    }

    @Then("the products should be displayed in ascending order by price")
    public void theProductsShouldBeDisplayedInAscendingOrderByPrice() {


        List<Double> actualPrice = productPage.getProductPrices();
        List<Double> sortedPrice = actualPrice.stream().sorted().collect(Collectors.toList());



        Assert.assertEquals(sortedPrice, actualPrice);

    }
}
