package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CompaniesPage {
    private final WebDriver driver;
    private final By companyItems = By.cssSelector(".companies-list .company, .company, .b-company");

    public CompaniesPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean hasCompanies() {
        return !driver.findElements(companyItems).isEmpty();
    }
}
