package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CompanyPage {
    private final WebDriver driver;
    private final By title = By.cssSelector("h1, .company-title, .b-company__title");

    public CompanyPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCompanyTitle() {
        return driver.findElement(title).getText();
    }
}
