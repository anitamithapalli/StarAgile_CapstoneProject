package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    By name = By.id("inputName");
    By creditCard = By.id("creditCardNumber");
    By purchaseBtn = By.cssSelector("input[type='submit']");

    public void enterDetails(String user, String card) {
        driver.findElement(name).sendKeys(user);
        driver.findElement(creditCard).sendKeys(card);
        driver.findElement(purchaseBtn).click();
    }

    // NEW METHOD
    public boolean isOnPurchasePage() {
        return driver.getTitle().contains("BlazeDemo Purchase");
    }
}
