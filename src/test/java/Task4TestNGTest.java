import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task4TestNGTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8788");
    }

    @Test
    public void testHomePageTitle() {
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Amruth Natural Honey"),
                "Title did not contain Amruth Natural Honey!");
    }

    @Test
    public void testShopProductsLink() {
        driver.findElement(By.cssSelector("a[href='#products']")).click();
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, "http://localhost:8788/#products");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}