package utilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;

import testBase.BaseClass;

public class ExtentListener implements ITestListener {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        try {

            // Get driver from BaseClass
            BaseClass bc = (BaseClass) result.getInstance();
            WebDriver driver = bc.driver;

            String screenshotPath = bc.captureScreen(result.getName());

            test.addScreenCaptureFromPath(screenshotPath);

        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}