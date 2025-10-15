package com.example.testngmy1.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
    private WebDriver driver;

    @FindBy(name = "email")
    private WebElement emailField;

    @FindBy(name = "message")
    private WebElement messageArea;

    @FindBy(css = "button[type='submit']")
    private WebElement sendButton;

    @FindBy(css = "div.alert.alert-success")
    private WebElement successMessage;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterMessage(String message) {
        messageArea.clear();
        messageArea.sendKeys(message);
    }

    public void clickSend() {
        sendButton.click();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

    public WebElement getSuccessMessageElement() {
        return successMessage;
    }
}
