package com.uitests.pages;

import com.uitests.utilities.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {

    public CheckOutPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy (id = "first-name")
    public WebElement firstNameField;

    @FindBy (id = "last-name")
    public WebElement lastNameField;

    @FindBy (id = "postal-code")
    public WebElement zipCodeField;

    @FindBy (id = "continue")
    public WebElement continueButton;

    @FindBy (xpath = "//button[@id='finish']")
    public WebElement finishButton;

    @FindBy(className = "complete-header")
    public WebElement confirmationMessage;





}
