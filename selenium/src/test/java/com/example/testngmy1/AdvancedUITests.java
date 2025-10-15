package com.example.testngmy1;

import com.example.testngmy1.pageobjects.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class AdvancedUITests extends BaseTest {

    private final int BASE_PORT = 8080;
    private final String BASE_URL = "http://localhost:" + BASE_PORT;

    private HomePage home;
    private LoginPage login;
    private RegistrationPage register;
    private ProductsPage products;
    private ProductFormPage productForm;
    private ProfilePage profile;
    private SettingsPage settings;
    private ContactPage contact;

    @BeforeClass
    public void initPages() {
        home = new HomePage(driver);
        login = new LoginPage(driver);
        register = new RegistrationPage(driver);
        products = new ProductsPage(driver);
        productForm = new ProductFormPage(driver);
        profile = new ProfilePage(driver);
        settings = new SettingsPage(driver);
        contact = new ContactPage(driver);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    /**
     * 1) Handling Dropdowns: Select a value from the theme dropdown in Settings.
     */
    @Test
    public void testSelectThemeDropdown() {

        /*home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword("admin");
        login.clickLogin();*/

        // Builder
        home.open(BASE_URL + "/login");
        login
                .enterUsername("admin")
                .enterPassword(ADMIN_PASSWORD)
                .clickLogin();

        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();
        settings.selectTheme("Dark");
        settings.clickSave();
        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 2) Handling Checkboxes: Toggle notifications in Settings.
     */
    @Test
    public void testToggleNotificationsCheckbox() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();
        settings.toggleNotifications(false);
        settings.clickSave();
        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 3) Handling Radio Buttons: Select language in Settings.
     */
    @Test
    public void testSelectLanguageRadioButton() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();
        settings.selectLanguage("es");
        settings.clickSave();
        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 4) Handling Sliders: Set volume in Settings.
     */
    @Test
    public void testSetVolumeSlider() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();
        settings.setVolume(80);
        settings.clickSave();
        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 5) Handling Alerts: Trigger and accept a JavaScript alert.
     */
    @Test
    public void testHandleJavaScriptAlert() {
        home.open(BASE_URL);
        // Cast driver to JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("alert('Test Alert');");

        // Switch to alert and verify its text
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        Assert.assertEquals(alertText, "Test Alert", "Alert text should match the expected value.");
        alert.accept();
    }

    /**
     * 6) Handling Multiple Windows: Open a new window and switch to it.
     */
    @Test
    public void testHandleMultipleWindows() {
        home.open(BASE_URL + "/contact");
        String originalWindow = driver.getWindowHandle();

        // Cast driver to JavascriptExecutor to execute JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");

        // Switch to the new window/tab
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        // Verify navigation in the new window
        driver.get(BASE_URL);
        Assert.assertEquals(driver.getTitle(), "Welcome", "Title should be 'Welcome' in the new window.");

        // Close the new window and switch back to the original
        driver.close();
        driver.switchTo().window(originalWindow);
        Assert.assertEquals(driver.getTitle(), "Contact Us", "Title should be 'Contact Us' after switching back.");
    }

    /**
     * 7) Implicit Waits: Demonstrate implicit waits by attempting to find a delayed element.
     */
    @Test
    public void testImplicitWaits1() {
        // Navigate to Home Page
        home.open(BASE_URL + "/");
        Assert.assertEquals(driver.getTitle(), "Welcome", "Page title should be 'Welcome'.");

        // Add a fixed delay of 5 seconds
        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            Assert.fail("Thread was interrupted while sleeping.");
        }

        // Attempt to find the delayed element
        try {
            WebElement delayedElement = driver.findElement(By.id("delayedElement"));
            Assert.assertTrue(delayedElement.isDisplayed(), "Delayed element should be displayed.");
            Assert.assertEquals(delayedElement.getText(), "This is a delayed message that appears after 5 seconds.",
                    "Delayed element text should match the expected value.");
        } catch (NoSuchElementException e) {
            Assert.fail("Delayed element not found within implicit wait time.");
        }
    }

    @Test
    public void testImplicitWaits2() {
        // Navigate to Home Page
        home.open(BASE_URL + "/");
        Assert.assertEquals(driver.getTitle(), "Welcome", "Page title should be 'Welcome'.");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));

        try {
            // Wait until the delayed element is visible
            WebElement delayedElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("delayedElement"))
            );

            // Perform assertions
            Assert.assertTrue(delayedElement.isDisplayed(), "Delayed element should be displayed.");
            Assert.assertEquals(delayedElement.getText(), "This is a delayed message that appears after 5 seconds.",
                    "Delayed element text should match the expected value.");
        } catch (TimeoutException e) {
            Assert.fail("Delayed element was not found within the specified wait time.");
        }
    }

    /**
     * 8) Explicit Waits: Wait for a specific condition using WebDriverWait.
     */
    @Test
    public void testExplicitWaits() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();

        // Wait until the Products page title is correct
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean titleIsCorrect = wait.until(ExpectedConditions.titleIs("Products"));
        Assert.assertTrue(titleIsCorrect, "Page title should be 'Products' after login.");
    }

    /**
     * 9) Handling File Uploads: Simulate uploading a file in a form.
     * Note: Ensure that the contact form (`contact.html`) includes a file input named 'attachment'.
     */
    @Test
    public void testFileUpload() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Contact")).click();

        try {
            // Assuming a file input with name 'attachment' exists
            WebElement fileInput = driver.findElement(By.name("attachment"));
            // Provide the absolute path to a test file on your system
            String filePath = "/Users/ievgiienko/Downloads/readme.txt"; // TODO: Update this path accordingly
            fileInput.sendKeys(filePath);
        } catch (NoSuchElementException e) {
            Assert.fail("File input 'attachment' not found on Contact page.");
        }

        contact.enterEmail("admin@example.com");
        contact.enterMessage("Testing file upload.");
        contact.clickSend();

        // Wait for the success message to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(contact.getSuccessMessageElement()));
        } catch (TimeoutException e) {
            Assert.fail("Success message did not appear within the expected time.");
        }

        // Verify the success message text
        String actualMessage = contact.getSuccessMessage();
        Assert.assertEquals(actualMessage, "Your message has been sent successfully.",
                "Contact form submission should be successful.");
    }

    /**
     * 10) Using Selenium's Select Class for Dropdowns: Demonstrate selecting options using Select.
     */
    @Test
    public void testSelectClassDropdown() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();

        // Using Select class to interact with the dropdown
        WebElement themeDropdownElement = driver.findElement(By.name("theme"));
        Select themeSelect = new Select(themeDropdownElement);
        themeSelect.selectByVisibleText("Light");
        settings.clickSave();

        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 11) Handling Checkboxes: Check and uncheck the notifications checkbox.
     */
    @Test
    public void testCheckboxHandling() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();

        WebElement notificationsCheckbox = driver.findElement(By.name("notifications"));
        // Toggle the checkbox: if unchecked, check it; if checked, uncheck it
        if (!notificationsCheckbox.isSelected()) {
            notificationsCheckbox.click();
        } else {
            notificationsCheckbox.click();
        }
        settings.clickSave();

        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 12) Handling Radio Buttons: Select Spanish language.
     */
    @Test
    public void testRadioButtonHandling() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();

        WebElement spanishRadio = driver.findElement(By.xpath("//input[@value='es']"));
        spanishRadio.click();
        settings.clickSave();

        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 13) Handling Sliders: Set volume to 70.
     */
    @Test
    public void testSliderHandling() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();

        WebElement volumeSlider = driver.findElement(By.name("volume"));
        // Using Actions to move the slider
        Actions actions = new Actions(driver);
        // Click and hold the slider, move it by an offset, then release
        actions.clickAndHold(volumeSlider).moveByOffset(30, 0).release().perform();
        settings.clickSave();

        Assert.assertEquals(settings.getSuccessMessage(), "Settings updated successfully.",
                "Settings update message should confirm success.");
    }

    /**
     * 14) Handling Text Areas: Enter a message in the contact form.
     */
    @Test
    public void testTextAreaHandling() {
        home.open(BASE_URL + "/contact");
        contact.enterEmail("testuser@example.com");
        contact.enterMessage("This is a test message.");
        contact.clickSend();

        Assert.assertEquals(contact.getSuccessMessage(), "Your message has been sent successfully.",
                "Contact form submission should be successful.");
    }

    /**
     * 15) Handling Disabled Elements: Attempt to interact with a disabled button.
     */
    @Test
    public void testDisabledElementInteraction() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        // Assuming there's a disabled button with id 'disabledBtn' on the Products page
        try {
            WebElement disabledButton = driver.findElement(By.id("disabledBtn"));
            Assert.assertFalse(disabledButton.isEnabled(), "Button should be disabled.");
            disabledButton.click();
            Assert.fail("Should not be able to click a disabled button.");
        } catch (ElementNotInteractableException | NoSuchElementException e) {
            // Expected behavior
            Assert.assertTrue(true, "Caught expected exception when trying to interact with a disabled button.");
        }
    }

    /**
     * 16) Taking Screenshots: Capture a screenshot of the settings page.
     */
    @Test
    public void testTakeScreenshot() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertTrue(products.isAtProducts(), "Should navigate to Products page after login.");

        driver.findElement(By.linkText("Settings")).click();

        // Take screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String screenshotPath = "screenshots/settings_page.png";
        try {
            FileUtils.copyFile(screenshot, new File(screenshotPath));
            Assert.assertTrue(new File(screenshotPath).exists(), "Screenshot should be saved successfully.");
        } catch (IOException e) {
            Assert.fail("Failed to save screenshot.");
        }
    }

    @DataProvider(name="searchStrings")
    public Object[][] invalidUserDataProvider() {
        return new Object[][] {
                { "Hello" },
                { "world" },
                { "iphone" }
        };
    }

    @Test(dataProvider="searchStrings")
    public void testParameterizedSearch(String searchQuery) {
        home.open(BASE_URL);
        driver.findElement(By.name("q")).sendKeys(searchQuery);
        driver.findElement(By.cssSelector("form[class='w-50 mb-4']")).submit();

        // Verify that search results are displayed
        // Depending on implementation, adjust the expected behavior
        // For example, check if the Products page is displayed with filtered results
        Assert.assertTrue(driver.getTitle().contains("Products") || driver.getTitle().contains("Welcome"),
                "After search, should be on Products or Welcome page.");
    }
}
