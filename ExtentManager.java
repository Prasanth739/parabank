package com.parabank.framework;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static ExtentReports extent;

	public synchronized static ExtentReports getInstance() {
		if (extent == null) {
			String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Parabank Automation Report");
			spark.config().setDocumentTitle("Test Execution Report");

			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Application", "Parabank");
			extent.setSystemInfo("Framework", "Selenium + TestNG + POM");
			extent.setSystemInfo("OS", System.getProperty("os.name"));
			extent.setSystemInfo("Java", System.getProperty("java.version"));
		}
		return extent;
	}
}
