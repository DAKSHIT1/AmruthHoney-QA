import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task3JUnitTest
{
    WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    public void Task3ClickLink()
    {
        driver.get("http://localhost:8788");
        driver.findElement(By.cssSelector("a[href='#products']")).click();

        String actualUrl = driver.getCurrentUrl();
        assertEquals("http://localhost:8788/#products", actualUrl);
    }

    @AfterEach
    public void tearDown()
    {
        driver.quit();
    }

}



