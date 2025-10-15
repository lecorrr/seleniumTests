package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class HomePage {
    private final WebDriver driver;
    private final By articleItems = By.cssSelector("article, .b-article, .post, .article");
    private final By searchInput = By.cssSelector("input[type='search'], input[name='q'], input[name='search']");
    private final By searchSubmit = By.cssSelector("button[type='submit'], button.search-button, .search-submit");
    private final By jobsLink = By.cssSelector("a[href*='jobs'], a[href*='vacancies'], a.jobs");
    private final By companiesLink = By.cssSelector("a[href*='companies'], a.companies");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean hasArticles() {
        List<WebElement> list = driver.findElements(articleItems);
        return !list.isEmpty();
    }

    public void search(String query) {
        WebElement input = driver.findElement(searchInput);
        input.clear();
        input.sendKeys(query);
        driver.findElement(searchSubmit).click();
    }

    public void openJobs() {
        driver.findElement(jobsLink).click();
    }

    public void openCompanies() {
        driver.findElement(companiesLink).click();
    }
}
