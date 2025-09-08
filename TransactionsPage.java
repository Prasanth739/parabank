package com.parabank.pages;

import com.parabank.framework.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransactionsPage {
	private final WebDriver driver;

	public TransactionsPage() {
		this.driver = DriverFactory.getDriver();
	}

	private final By accountsOverview = By.linkText("Accounts Overview");
	private final By firstAccountLink = By.xpath("//table[@id='accountTable']//a[contains(@href,'activity.htm?id=')]");
	private final By transactionTable = By.id("transactionTable");

	public void openFirstAccountActivity() {
		driver.findElement(accountsOverview).click();
		driver.findElement(firstAccountLink).click();
		System.out.println("Opened first account activity.");
	}

	public boolean hasTransactionsTable() {
		boolean present = !driver.findElements(transactionTable).isEmpty();
		if (present) {
			System.out.println("✅ Transaction table is displayed.");
		} else {
			System.out.println("❌ Transaction table not found.");
		}
		return present;
	}
}
