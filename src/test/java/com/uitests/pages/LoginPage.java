package com.uitests.pages;

import com.uitests.utilities.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    public LoginPage (){
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(id="user-name")
    public WebElement userNamelInput;

    @FindBy(id="password")
    public WebElement passwordInput;

    @FindBy(css = "button[type='submit'], input[type='submit']")
    public WebElement submitButton;

    @FindBy(css = "h3[data-test='error']")
    public WebElement errorMessage;

    @FindBy(xpath = "//h3[text()='Epic sadface: Username is required']")
    public WebElement emptyErrorMessage;

    public void login(String username, String password){
        userNamelInput.sendKeys(username);
        passwordInput.sendKeys(password);
    }



}
