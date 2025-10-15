package com.example.testngmy1.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SettingsPage {
    private WebDriver driver;

    @FindBy(name = "theme")
    private WebElement themeDropdown;

    @FindBy(name = "notifications")
    private WebElement notificationsCheckbox;

    @FindBy(name = "language")
    private WebElement englishRadioButton;

    @FindBy(name = "language")
    private WebElement spanishRadioButton;

    @FindBy(name = "volume")
    private WebElement volumeSlider;

    @FindBy(css = "button[type='submit']")
    private WebElement saveSettingsButton;

    @FindBy(css = "div.alert.alert-success")
    private WebElement successMessage;

    public SettingsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectTheme(String theme) {
        themeDropdown.sendKeys(theme);
    }

    public void toggleNotifications(boolean enable) {
        if (notificationsCheckbox.isSelected() != enable) {
            notificationsCheckbox.click();
        }
    }

    public void selectLanguage(String language) {
        if ("en".equalsIgnoreCase(language)) {
            englishRadioButton.click();
        } else if ("es".equalsIgnoreCase(language)) {
            spanishRadioButton.click();
        }
    }

    public void setVolume(int volume) {
        volumeSlider.sendKeys(String.valueOf(volume));
    }

    public void clickSave() {
        saveSettingsButton.click();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }
}
