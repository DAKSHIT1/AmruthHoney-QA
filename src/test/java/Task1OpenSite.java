import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1OpenSite
{
    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        try {

            driver.get("http://localhost:8788");

            String title = driver.getTitle();
            System.out.println("Page Title "+ title);

        }
        finally {
            driver.quit();
        }
    }
}
