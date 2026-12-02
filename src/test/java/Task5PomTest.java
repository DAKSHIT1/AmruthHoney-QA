package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class Task5PomTest {

    WebDriver driver;
    HomePage homePage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8788");
        homePage = new HomePage(driver);
    }

    @Test
    public void testHomePageTitle() {
        Assert.assertTrue(homePage.getPageTitle().contains("Amruth Natural Honey"));
    }

    @Test
    public void testShopProductsLink() {
        homePage.clickShopProducts();
        Assert.assertEquals(driver.getCurrentUrl(), "http://localhost:8788/#products");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}

