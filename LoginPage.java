package com.parabank.pages;

import com.parabank.framework.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private final WebDriver driver;

	public LoginPage() {
		this.driver = DriverFactory.getDriver();
	}

	private final By username = By.name("username");
	private final By password = By.name("password");
	private final By loginBtn = By.cssSelector("input[value='Log In']");
	private final By welcomeMsg = By.cssSelector("#leftPanel .smallText");
	private final By errorMsg = By.cssSelector("#rightPanel .error");

	public void login(String user, String pass) {
		System.out.println("Logged in with username: '" + user + "' and password: '" + pass + "'");
		driver.findElement(username).clear();
		driver.findElement(username).sendKeys(user);
		driver.findElement(password).clear();
		driver.findElement(password).sendKeys(pass);
		driver.findElement(loginBtn).click();
	}

	public boolean isLoggedIn() {
		boolean success = driver.getPageSource().contains("Accounts Overview")
				|| driver.getPageSource().contains("Welcome");
		if (success) {
			System.out.println("✅ Login successful!");
		}
		return success;
	}

	public boolean isErrorDisplayed() {
		try {
			boolean displayed = driver.findElement(errorMsg).isDisplayed();
			if (displayed) {
				System.out.println("⚠️ Error message is displayed on login page.");
			}
			return displayed;
		} catch (Exception e) {
			System.out.println("No error message displayed.");
			return false;
		}
	}

	public String getErrorMessage() {
		try {
			String msg = driver.findElement(errorMsg).getText().trim();
			System.out.println("Error : " + msg);
			return msg;
		} catch (Exception e) {
			System.out.println("No error message text found.");
			return "";
		}
	}
}
