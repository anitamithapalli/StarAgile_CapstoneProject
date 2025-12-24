package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage {
    WebDriver driver;

    public ReservePage(WebDriver driver) {
        this.driver = driver;
    }

    By chooseFlightBtn = By.cssSelector("input[type='submit']");

    public void chooseFlight() {
        driver.findElements(chooseFlightBtn).get(0).click();
    }
}
