package com.uitests.step_definitions;

import com.uitests.pages.LoginPage;
import com.uitests.utilities.ConfigurationReader;
import com.uitests.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class US01_Login_StepDefinitions {

    LoginPage loginPage = new LoginPage();

    @Given("User is on the login page")
    public void user_is_on_the_login_page() {

        Driver.getDriver().get(ConfigurationReader.getProperty("url"));

    }
    @When("User enters valid username {string} and password {string}")
    public void user_enters_valid_username_and_password(String string, String string2) {

        loginPage.login( ConfigurationReader.getProperty("username"),
                ConfigurationReader.getProperty("password"));


    }
    @When("User clicks the login button")
    public void user_clicks_the_login_button() {

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), java.time.Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.submitButton)).click();


    }
    @Then("User should see the products page")
    public void user_should_see_the_products_page() {

        Assert.assertTrue(Driver.getDriver().getCurrentUrl().contains("inventory.html"));

    }

    @When("User enters valid username {string} and invalid password {string}")
    public void user_enters_valid_username_and_invalid_password(String string, String string2) {

        loginPage.login(string, string2);
        loginPage.submitButton.click();

    }
    @Then("User should see an error message")
    public void user_should_see_an_error_message() {

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());

    }

    @When("User leaves username and password fields empty")
    public void user_leaves_username_and_password_fields_empty() {

    }
    @When("Clicks on login button")
    public void clicks_on_login_button() {
        loginPage.submitButton.click();
    }
    @Then("User should see an error message {string}")
    public void user_should_see_an_error_message(String string) {

        Assert.assertTrue(loginPage.emptyErrorMessage.isDisplayed());

    }

}
