package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    // 1. Locators (kept private inside the page class)
    private By shopProductsBtn = By.cssSelector("a[href='#products']");

    // 2. Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Page Actions
    public String getPageTitle() {
        return driver.getTitle();
    }

    public void clickShopProducts() {
        driver.findElement(shopProductsBtn).click();
    }
}