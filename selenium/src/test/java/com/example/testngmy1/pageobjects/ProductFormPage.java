package com.example.testngmy1.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductFormPage {
    private WebDriver driver;

    @FindBy(name = "name")
    private WebElement nameField;

    @FindBy(name = "description")
    private WebElement descField;

    @FindBy(name = "price")
    private WebElement priceField;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    @FindBy(css = "div.alert.alert-danger")
    private List<WebElement> errorMessages;

    public ProductFormPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterDescription(String description) {
        descField.clear();
        descField.sendKeys(description);
    }

    public void enterPrice(String price) {
        priceField.clear();
        priceField.sendKeys(price);
    }

    public void clickSave() {
        saveButton.click();
    }

    public String getError() {
        return errorMessages.isEmpty() ? "" : errorMessages.get(0).getText();
    }
}
