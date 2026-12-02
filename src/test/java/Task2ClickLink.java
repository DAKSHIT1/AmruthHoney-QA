import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2ClickLink
{
    public static void main(String[] args) throws Exception
    {
        WebDriver driver = new ChromeDriver();
        try
        {
                driver.get("http://localhost:8788");
                Thread.sleep(2000);
                driver.findElement(By.cssSelector("a[href='#products']")).click();
                Thread.sleep(2000);
                String url=driver.getCurrentUrl();
                System.out.println("Current url " + url);
        }
        finally
        {
            driver.quit();
        }
    }
}
