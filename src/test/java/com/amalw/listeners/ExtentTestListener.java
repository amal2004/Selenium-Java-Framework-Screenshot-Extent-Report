package com.amalw.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.amalw.driver.DriverFactory;
import com.amalw.reports.ExtentManager;
import com.amalw.reports.ExtentTestManager;
import com.amalw.utils.ScreenshotManager;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestListener implements ITestListener {

	@Override
	public void onStart(ITestContext context) {
		ExtentManager.getInstance();
	}

	@Override
	public void onTestStart(ITestResult result) {

		ExtentTest test = ExtentManager.getInstance()
				.createTest(result.getMethod().getMethodName() + " - " + result.getParameters()[0]);
		ExtentTestManager.setTest(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		ExtentTestManager.getTest().pass("Test passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		WebDriver driver = DriverFactory.getDriver();
		String className = result.getTestClass().getRealClass().getSimpleName();
		String methodName = result.getMethod().getMethodName();
		ExtentTest test = ExtentTestManager.getTest();
		test.fail(result.getThrowable());

		if (driver != null) {
			String path = ScreenshotManager.screenCapture(driver, className, methodName);

			test.addScreenCaptureFromPath(path);
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ExtentTestManager.getTest().skip("Test skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		ExtentManager.getInstance().flush();
		ExtentTestManager.unload();
	}
}
