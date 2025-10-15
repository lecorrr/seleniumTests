package com.example.testngmy1.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class ProductsPage {
    private WebDriver driver;

    @FindBy(xpath = "//ul[@class='list-group mb-3']/li")
    private List<WebElement> productItems;

    @FindBy(linkText = "Create New Product")
    private WebElement newProductLink;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isAtProducts() {
        return driver.getTitle().equals("Products");
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void clickNewProduct() {
        newProductLink.click();
    }

    public void clickLogout() {
        logoutLink.click();
    }
}
