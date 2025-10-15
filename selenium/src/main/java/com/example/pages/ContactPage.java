package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {
    private final WebDriver driver;
    private final By contactForm = By.cssSelector("form#contact, form.contact, form[name='contact']");
    private final By nameField = By.cssSelector("input[name='name'], input[name='contact-name']");
    private final By emailField = By.cssSelector("input[type='email'], input[name='email']");
    private final By messageField = By.cssSelector("textarea[name='message']");
    private final By submit = By.cssSelector("button[type='submit'], input[type='submit']");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isFormPresent() {
        return !driver.findElements(contactForm).isEmpty();
    }

    public void fillAndSubmit(String name, String email, String message) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(messageField).sendKeys(message);
        driver.findElement(submit).click();
    }
}
