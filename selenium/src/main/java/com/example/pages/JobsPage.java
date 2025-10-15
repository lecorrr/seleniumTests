package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JobsPage {
    private final WebDriver driver;
    private final By jobItems = By.cssSelector(".vacancy, .job, .jobs-list .vacancy");
    private final By filters = By.cssSelector(".filters, .jobs-filters, .vacancy-filters");

    public JobsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean hasJobs() {
        return !driver.findElements(jobItems).isEmpty();
    }

    public boolean hasFilters() {
        return !driver.findElements(filters).isEmpty();
    }
}
