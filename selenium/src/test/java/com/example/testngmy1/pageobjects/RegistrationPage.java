package com.example.testngmy1.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
    private WebDriver driver;

    // Тут немного по другому
    private By userField = By.name("username");
    private By passField = By.name("password");
    private By submitBtn = By.cssSelector("button[type='submit']");
    private By errorMsg = By.cssSelector("div.alert.alert-danger");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(userField).clear();
        driver.findElement(userField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passField).clear();
        driver.findElement(passField).sendKeys(password);
    }

    public void clickRegister() {
        driver.findElement(submitBtn).click();
    }

    public String getError() {
        if (driver.findElements(errorMsg).size() > 0) {
            return driver.findElement(errorMsg).getText();
        }
        return "";
    }
}
