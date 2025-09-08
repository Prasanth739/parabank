package com.parabank.framework;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestNGListener implements ITestListener {

	private static final ExtentReports extent = ExtentManager.getInstance();
	private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	public static ThreadLocal<ExtentTest> getTest() {
		return test;
	}

	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getMethod().getMethodName();
		ExtentTest t = extent.createTest(name).assignCategory(result.getTestContext().getName());
		test.set(t);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass("Test passed ✅");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String screenshotPath = BaseTest.takeScreenshot(result.getMethod().getMethodName());
		if (screenshotPath != null) {
			test.get().fail(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);
		} else {
			test.get().fail(result.getThrowable());
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String skipReason;
		if (result.getThrowable() != null) {
			skipReason = result.getThrowable().getMessage();
		} else {
			skipReason = "Test skipped manually or disabled in @Test";
		}
		test.get().skip("⚠ Test skipped: " + result.getMethod().getMethodName()).warning(skipReason);

	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}