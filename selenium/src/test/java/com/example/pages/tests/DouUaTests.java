import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DouUaTests {
    private WebDriver driver;
    private WebDriverWait wait;
    private final String baseUrl = "https://dou.ua/";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void testHomePageTitle() {
        driver.get(baseUrl);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("dou"));
    }

    @Test
    public void testNavigationToJobs() {
        driver.get(baseUrl);
        driver.findElement(By.linkText("Работа")).click();
        wait.until(ExpectedConditions.titleContains("Работа"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/jobs"));
    }

    @Test
    public void testNavigationToSalaries() {
        driver.get(baseUrl);
        driver.findElement(By.linkText("Зарплаты")).click();
        wait.until(ExpectedConditions.titleContains("Зарплаты"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/salaries"));
    }

    @Test
    public void testSearchFunctionality() {
        driver.get(baseUrl);
        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys("Java");
        search.submit();
        wait.until(ExpectedConditions.titleContains("Java"));
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("java"));
    }

    @Test
    public void testLoginLinkExists() {
        driver.get(baseUrl);
        WebElement login = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a[href*='auth']")));
        Assert.assertTrue(login.isDisplayed());
    }

    @Test
    public void testCompanyListPageLoads() {
        driver.get(baseUrl + "companies/");
        List<WebElement> companies = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".company")));
        Assert.assertFalse(companies.isEmpty());
    }

    @Test
    public void testForumPageLoads() {
        driver.get(baseUrl + "forums/");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("форумы"));
    }

    @Test
    public void testEventsPageLoads() {
        driver.get(baseUrl + "calendar/");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("события"));
    }

    @Test
    public void testArticlesPresenceOnMainPage() {
        driver.get(baseUrl);
        List<WebElement> articles = driver.findElements(By.cssSelector(".b-postcard"));
        Assert.assertTrue(articles.size() > 0);
    }

    @Test
    public void testSwitchLanguageToEnglish() {
        driver.get(baseUrl);
        WebElement lang = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("English")));
        lang.click();
        wait.until(ExpectedConditions.urlContains("/en"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/en"));
    }
}
