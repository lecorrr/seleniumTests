
package com.example.testngmy1.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {
    private WebDriver driver;

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement updateButton;

    @FindBy(css = "div.alert.alert-success")
    private WebElement successMessage;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getUsername() {
        return usernameField.getAttribute("value");
    }

    public void enterPassword(String newPassword) {
        passwordField.clear();
        passwordField.sendKeys(newPassword);
    }

    public void clickUpdate() {
        updateButton.click();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }
}
