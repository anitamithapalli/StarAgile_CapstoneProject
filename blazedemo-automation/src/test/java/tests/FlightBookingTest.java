package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import base.BaseTest;
import pages.ConfirmationPage;
import pages.HomePage;
import pages.PurchasePage;
import pages.ReservePage;

public class FlightBookingTest extends BaseTest {

     
    @BeforeSuite
    public void startReport() {
        ExtentReports extent = new ExtentReports();
  //      extent.attachReporter(spark);
        
        extent.createTest("TestName").pass("Test Passed");
        
        extent.flush();
        
    }
    
    @Test(dataProvider = "bookingData")
    public void bookFlightDataDriven(String name, String card) {
        test = extent.createTest("Booking Test for " + name);

        HomePage home = new HomePage(driver);
        ReservePage reserve = new ReservePage(driver);
        PurchasePage purchase = new PurchasePage(driver);
        ConfirmationPage confirm = new ConfirmationPage(driver);

        home.selectCities("Boston","New York");
        reserve.chooseFlight();
        purchase.enterDetails(name, card);

        Assert.assertTrue(confirm.isBookingConfirmed());
        test.pass("Booking successful");
    }
  
    
    @DataProvider
    public Object[][] bookingData() {
        return new Object[][]{
                {"Anita Mithapalli","123456"},
                {"Shravan","987654"},
                {"Pranju","555666"}
        };
    }

    @Test
    public void invalidCreditCardTest() {

        test = extent.createTest("Invalid Credit Card Test");

        HomePage home = new HomePage(driver);
        ReservePage reserve = new ReservePage(driver);
        PurchasePage purchase = new PurchasePage(driver);

        home.selectCities("Boston","New York");
        reserve.chooseFlight();
        purchase.enterDetails("TestUser","ABCDEF");

        // ASSERTION
        Assert.assertFalse(
            driver.getTitle().contains("Confirmation"),
            "Booking should not be successful with invalid card"
        );

        test.pass("Negative test validated (demo site limitation)");
    }

}

