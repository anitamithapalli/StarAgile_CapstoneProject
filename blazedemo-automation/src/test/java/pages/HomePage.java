package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By fromCity = By.name("fromPort");
    By toCity = By.name("toPort");
    By findFlightsBtn = By.cssSelector("input[type='submit']");

    public void selectCities(String from, String to) {
        driver.findElement(fromCity).sendKeys(from);
        driver.findElement(toCity).sendKeys(to);
        driver.findElement(findFlightsBtn).click();
    }
}
