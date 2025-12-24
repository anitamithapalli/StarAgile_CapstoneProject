

package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;

import base.BaseTest;

public class TestListener extends BaseTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtil.captureScreenshot(driver, result.getName());
        test.fail("Test Failed",
                MediaEntityBuilder.createScreenCaptureFromPath(path).build());
    }
}
