package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By loginForm = By.cssSelector("form#login, form.login, .auth-form");
    private final By username = By.cssSelector("input[name='login'], input[name='username']");
    private final By password = By.cssSelector("input[name='password']");
    private final By submit = By.cssSelector("button[type='submit'], input[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginFormPresent() {
        return !driver.findElements(loginForm).isEmpty();
    }

    public void openLoginDirect(String baseUrl) {
        driver.get(baseUrl + "/login");
    }
}
