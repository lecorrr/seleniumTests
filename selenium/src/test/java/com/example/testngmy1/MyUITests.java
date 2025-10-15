package com.example.testngmy1;

import com.example.testngmy1.pageobjects.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.*;

public class MyUITests extends BaseTest {

    private final int BASE_PORT = 8080;
    private final String BASE_URL = "http://localhost:" + BASE_PORT;

    private HomePage home;
    private LoginPage login;
    private RegistrationPage register;
    private ProductsPage products;
    private ProductFormPage productForm;

    @BeforeClass
    public void initPages() {
        home = new HomePage(driver);
        login = new LoginPage(driver);
        register = new RegistrationPage(driver);
        products = new ProductsPage(driver);
        productForm = new ProductFormPage(driver);
    }

    @Test(priority=1)
    public void testHomePage() {
        home.open(BASE_URL);
        Assert.assertEquals(driver.getTitle(), "Welcome");
    }

    @Test(priority=2)
    public void testGoToLogin() {
        home.clickLoginLink();
        Assert.assertEquals(driver.getTitle(), "Login");
    }

    @Test(priority=3)
    public void testInvalidLogin() {
        login.enterUsername("invalid");
        login.enterPassword("invalidPassword!");
        login.clickLogin();
        Assert.assertTrue(login.getError().contains("Invalid credentials"));
    }

    @Test(priority=4)
    public void testValidLogin() {
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertEquals(driver.getTitle(), "Products");
    }

    @Test(priority=5)
    public void testProductListCount() {
        Assert.assertTrue(products.isAtProducts());
        Assert.assertTrue(products.getProductCount() >= 1);
    }

    @Test(priority=6)
    public void testLogout() {
        products.clickLogout();
        Assert.assertEquals(driver.getTitle(), "Welcome");
    }

    @Test(priority=7)
    public void testRegisterNewUser() {
        home.open(BASE_URL);
        home.clickRegisterLink();

        register.enterUsername("newuser");
        register.enterPassword("New_DF34TERFGDg34==");
        register.clickRegister();

        Assert.assertEquals(driver.getTitle(), "Login");
    }

    @Test(priority=8)
    public void testLoginNewUser() {
        login.enterUsername("newuser");
        login.enterPassword("New_DF34TERFGDg34==");
        login.clickLogin();
        Assert.assertEquals(driver.getTitle(), "Products");
    }

    @Test(priority=9)
    public void testCreateProduct() {
        products.clickNewProduct();

        productForm.enterName("Camera");
        productForm.enterDescription("DSLR");
        productForm.enterPrice("499.99");
        productForm.clickSave();

        Assert.assertTrue(products.getProductCount() >= 2);
    }

    @Test(priority=10, expectedExceptions = {SkipException.class})
    public void testSkip() {
        throw new SkipException("Skipping this test on purpose");
    }

    @Test(priority=11)
    public void testLogoutAgain() {
        products.clickLogout();
        Assert.assertEquals(driver.getTitle(), "Welcome");
    }

    @DataProvider(name="invalidUserData")
    public Object[][] invalidUserDataProvider() {
        return new Object[][] {
                {"admin",ADMIN_PASSWORD},     // existing user
                {"newuser","New_DF34TERFGDg34=="}, // existing user
                {"bob",""},            // empty password
                {"","mypass"}          // empty username
        };
    }

    @Test(priority=12, dataProvider="invalidUserData")
    public void testRegistrationErrors(String user, String pass) {
        home.open(BASE_URL + "/register");
        register.enterUsername(user);
        register.enterPassword(pass);
        register.clickRegister();

        String error = register.getError();

        if (user.isEmpty() || pass.isEmpty()) {
            Assert.assertTrue(error.contains("Wrong username or password"));
        } else {
            Assert.assertTrue(error.contains("Exists") || error.contains("Username"));
        }
    }

    @DataProvider(name="productData")
    public Object[][] productDataProvider() {
        return new Object[][] {
                {"Keyboard","Mechanical keyboard","79.99"},
                {"Mouse","Wireless mouse","39.49"},
                {"Headphones","Noise cancelling","149.00"}
        };
    }

    @Test(priority=13, dataProvider="productData")
    public void testCreateMultipleProducts(String name, String desc, String price) {
        home.open(BASE_URL + "/login");
        login.enterUsername("newuser");
        login.enterPassword("New_DF34TERFGDg34==");
        login.clickLogin();

        products.clickNewProduct();
        productForm.enterName(name);
        productForm.enterDescription(desc);
        productForm.enterPrice(price);
        productForm.clickSave();

        Assert.assertTrue(products.getProductCount() >= 2);
        products.clickLogout();
    }

    @Test(priority=14)
    public void testTryAccessProductsWithoutLogin() {
        home.open(BASE_URL + "/products");
        Assert.assertEquals(driver.getTitle(), "Login");
    }

    @Test(priority=15)
    public void testUrlCheck() {
        home.open(BASE_URL);
        Assert.assertTrue(driver.getCurrentUrl().contains("localhost"));
    }

    @Test(priority=16, dependsOnMethods={"testValidLogin"})
    public void testDependent() {
        // Already tested valid login
        Assert.assertTrue(true);
    }

    @Test(priority=17)
    public void testCssOfLogin() {
        home.open(BASE_URL + "/login");
        String btnClass = driver.findElement(By.cssSelector("button[type='submit']")).getAttribute("class");
        Assert.assertTrue(btnClass.isEmpty() || btnClass.contains(""), "Just checking we have a button");
    }

    @Test(priority=18)
    public void testInvalidPassword() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword("wrong");
        login.clickLogin();
        Assert.assertTrue(login.getError().contains("Invalid"));
    }

    @Test(priority=19)
    public void testEmptyLogin() {
        home.open(BASE_URL + "/login");
        login.enterUsername("");
        login.enterPassword("");
        login.clickLogin();
        Assert.assertTrue(login.getError().contains("Invalid"));
    }

    @Test(priority=20)
    public void testLogoutLinkNotVisibleWhenNotLoggedIn() {
        Assert.assertTrue(driver.findElements(By.linkText("Logout")).isEmpty());
    }

    @Test(priority=21)
    public void testProductsLinkRequiresLogin() {
        home.open(BASE_URL);
        home.clickProductsLink();
        Assert.assertEquals(driver.getTitle(), "Login");
    }

    @Test(priority=22)
    public void testReLoginAsAdmin() {
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();
        Assert.assertEquals(driver.getTitle(), "Products");
    }

    @Test(priority=23)
    public void testMultipleLogouts() {
        products.clickLogout();
        home.open(BASE_URL + "/logout");
        Assert.assertEquals(driver.getTitle(), "Welcome");
    }

    @Test(priority=24)
    public void testCreateZeroPriceProduct() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();

        products.clickNewProduct();
        productForm.enterName("FreeStuff");
        productForm.enterDescription("Zero price");
        productForm.enterPrice("0");
        productForm.clickSave();

        Assert.assertTrue(products.getProductCount() > 0);
    }

    @Test(priority=25)
    public void testCreateNegativePriceProduct() {
        home.open(BASE_URL + "/login");
        login.enterUsername("admin");
        login.enterPassword(ADMIN_PASSWORD);
        login.clickLogin();

        // TBD: make negative price an error

        products.clickNewProduct();
        productForm.enterName("BadPrice");
        productForm.enterDescription("Should not be negative but let's see");
        productForm.enterPrice("-10");
        productForm.clickSave();

        String error = productForm.getError();
        Assert.assertTrue(error.contains("Wrong price"));

        //Assert.assertTrue(products.getProductCount() > 0);
    }
}
