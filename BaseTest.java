package com.parabank.framework;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BaseTest {

	protected static final String BASE_URL = "https://parabank.parasoft.com/parabank/index.htm";

	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		DriverFactory.initDriver();
		DriverFactory.getDriver().get(BASE_URL);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverFactory.quitDriver();
	}

	// To capture screenshot
	public static String takeScreenshot(String nameHint) {
		try {
			WebDriver driver = DriverFactory.getDriver();
			if (driver == null)
				return null;
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			Path dir = Path.of(System.getProperty("user.dir"), "test-output", "screenshots");
			Files.createDirectories(dir);
			Path dest = dir.resolve(nameHint + "_" + System.currentTimeMillis() + ".png");
			Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
			return dest.toString();
		} catch (Exception e) {
			return null;
		}
	}
}
