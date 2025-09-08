package com.parabank.pages;

import com.parabank.framework.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferFundPage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	public TransferFundPage() {
		this.driver = DriverFactory.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	private final By transferLink = By.linkText("Transfer Funds");
	private final By amountField = By.id("amount");
	private final By fromAcc = By.id("fromAccountId");
	private final By toAcc = By.id("toAccountId");
	private final By transferBtn = By.cssSelector("input[value='Transfer']");
	private final By confirmation = By.id("transferComplete");
	private final By errorMsg = By.cssSelector("#rightPanel .error");

	public boolean isAmountValid(String amt) {
		if (amt == null || amt.trim().isEmpty()) {
			return false;
		}
		try {
			double value = Double.parseDouble(amt);
			return value > 0;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	public void transfer(String amt, String fromAccountId, String toAccountId) {
		System.out.println("Initiating transfer: " + amt + " from " + fromAccountId + " → " + toAccountId);

		if (!isAmountValid(amt)) {
			throw new IllegalArgumentException("Invalid amount: " + amt);
		}
		if (fromAccountId == null || toAccountId == null) {
			throw new IllegalArgumentException("From/To account IDs must not be null!");
		}

		WebElement transfer = wait.until(ExpectedConditions.elementToBeClickable(transferLink));
		transfer.click();

		WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(amountField));
		amountInput.clear();
		amountInput.sendKeys(amt);
		System.out.println("Entered amount: " + amt);

		new Select(driver.findElement(fromAcc)).selectByValue(fromAccountId);
		new Select(driver.findElement(toAcc)).selectByValue(toAccountId);
		System.out.println("Selected accounts (from: " + fromAccountId + ", to: " + toAccountId + ")");

		driver.findElement(transferBtn).click();
	}

	public boolean isTransferComplete() {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(confirmation));
			return true;
		} catch (Exception e) {
			boolean fallback = driver.getPageSource().contains("Transfer Complete");
			if (fallback) {
				System.out.println("Transfer completed.");
			}
			return fallback;
		}
	}

	public boolean isErrorDisplayed() {
		try {
			return driver.findElement(errorMsg).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String getErrorMessage() {
		try {
			return driver.findElement(errorMsg).getText().trim();
		} catch (Exception e) {
			return "";
		}
	}
}
