package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchResultsPage {
    private final WebDriver driver;
    private final By results = By.cssSelector(".search-results .search-result, .search-result, .posts-list article, .b-article");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getResults() {
        return driver.findElements(results);
    }
}
