package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ArticlePage {
    private final WebDriver driver;
    private final By title = By.cssSelector("h1, .article-title, .b-article__title");
    private final By commentsAnchor = By.cssSelector("a[href*='#comments'], a.comments, .comments-link");

    public ArticlePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public void openComments() {
        driver.findElement(commentsAnchor).click();
    }
}
