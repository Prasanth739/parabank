package com.parabank.pages;

import com.parabank.framework.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenAccountPage {
	private final WebDriver driver;
	private final WebDriverWait wait;

	public OpenAccountPage() {
		this.driver = DriverFactory.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	private final By openAccLink = By.linkText("Open New Account");
	private final By typeDropdown = By.id("type");
	private final By fromAccountDropdown = By.id("fromAccountId");
	private final By openBtn = By.cssSelector("input[value='Open New Account']");
	private final By newAccountId = By.id("newAccountId");

	private void goTo() {
		driver.findElement(openAccLink).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(typeDropdown));
	}

	public String openNewAccount(String accountType, Integer fromAccountIndex) {
		goTo();
		System.out.println("Selecting account type: " + accountType);

		new Select(driver.findElement(typeDropdown)).selectByVisibleText(accountType);

		Select fromSel = new Select(driver.findElement(fromAccountDropdown));
		int options = fromSel.getOptions().size();
		if (options > 0) {
			int idx = (fromAccountIndex != null && fromAccountIndex >= 0 && fromAccountIndex < options)
					? fromAccountIndex
					: 0;
			fromSel.selectByIndex(idx);
		}

		driver.findElement(openBtn).click();

		String createdId = wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId)).getText().trim();
		return createdId;
	}

	public String openNewCheckingAccount() {
		return openNewAccount("CHECKING", 0);
	}

	public String openNewSavingsAccount() {
		return openNewAccount("SAVINGS", 0);
	}

	public boolean isNewAccountCreated() {
		try {
			String id = wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId)).getText().trim();
			return !id.isEmpty();
		} catch (Exception e) {
			System.out.println("❌ Account creation failed.");
			return false;
		}
	}

	public String getNewAccountId() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId)).getText().trim();
	}
}
