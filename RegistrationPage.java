package com.parabank.pages;

import com.parabank.framework.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
	private final WebDriver driver;

	public RegistrationPage() {
		this.driver = DriverFactory.getDriver();
	}

	private final By registerLink = By.linkText("Register");
	private final By firstName = By.id("customer.firstName");
	private final By lastName = By.id("customer.lastName");
	private final By address = By.id("customer.address.street");
	private final By city = By.id("customer.address.city");
	private final By state = By.id("customer.address.state");
	private final By zip = By.id("customer.address.zipCode");
	private final By phone = By.id("customer.phoneNumber");
	private final By ssn = By.id("customer.ssn");
	private final By username = By.id("customer.username");
	private final By password = By.id("customer.password");
	private final By confirm = By.id("repeatedPassword");
	private final By registerBtn = By.cssSelector("input[value='Register']");
	private final By successMsg = By.cssSelector("#rightPanel h1");

	public void open() {
		driver.findElement(registerLink).click();
	}

	public void registerUser(String fn, String ln, String addr, String cty, String st, String zp, String ph,
			String ssnNo, String uname, String pwd) {

		open();
		driver.findElement(firstName).sendKeys(fn);
		driver.findElement(lastName).sendKeys(ln);
		driver.findElement(address).sendKeys(addr);
		driver.findElement(city).sendKeys(cty);
		driver.findElement(state).sendKeys(st);
		driver.findElement(zip).sendKeys(zp);
		driver.findElement(phone).sendKeys(ph);
		driver.findElement(ssn).sendKeys(ssnNo);
		driver.findElement(username).sendKeys(uname);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(confirm).sendKeys(pwd);

		System.out.println("Submitting registration form for user: " + fn);
		driver.findElement(registerBtn).click();
	}

	public boolean isRegistered() {
		boolean success = driver.getPageSource().contains("Your account was created successfully");
		if (success) {
			System.out.println("✅ Registration successful!");
		}
		return success;
	}
}
