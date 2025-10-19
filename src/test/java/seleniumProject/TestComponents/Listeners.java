package seleniumProject.TestComponents;

import java.io.IOException;
import java.lang.reflect.Field;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import seleniumProject.resources.ExtenReporterNG;

public class Listeners extends BaseTest implements ITestListener {

    // Thread-safe ExtentTest
    private static ThreadLocal<ExtentTest> threadLocalTest = new ThreadLocal<>();
    ExtentReports extent = ExtenReporterNG.getReportObject();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        threadLocalTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        threadLocalTest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        threadLocalTest.get().fail(result.getThrowable());
        WebDriver driver = null;

        try {
            // Fetch driver from BaseTest (thread-safe)
            driver = getDriver();
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            String filePath = getScreenshot(result.getMethod().getMethodName(), driver);
            threadLocalTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        threadLocalTest.get().log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("Test Suite Finished: " + context.getName());
    }
}
