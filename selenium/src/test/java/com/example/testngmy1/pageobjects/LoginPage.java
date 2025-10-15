package com.example.testngmy1.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class LoginPage {
    private WebDriver driver;

    @FindBy(name = "username")
    private WebElement userField;

    @FindBy(name = "password")
    private WebElement passField;

    @FindBy(css = "button[type='submit']")
    private WebElement submitBtn;

    @FindBy(css = "div.alert.alert-danger")
    private List<WebElement> errorMessages;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public LoginPage enterUsername(String username) {
        userField.clear();
        userField.sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passField.clear();
        passField.sendKeys(password);
        return this;
    }

    public LoginPage clickLogin() {
        submitBtn.click();
        return this;
    }

    public String getError() {
        return errorMessages.isEmpty() ? "" : errorMessages.get(0).getText();
    }
}
