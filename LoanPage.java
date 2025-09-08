package com.parabank.pages;

import com.parabank.framework.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class LoanPage {
	private final WebDriver driver;
	private final WebDriverWait wait;

	public LoanPage() {
		this.driver = DriverFactory.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	private final By loanLink = By.linkText("Request Loan");
	private final By loanAmount = By.id("amount");
	private final By downPayment = By.id("downPayment");
	private final By fromAccountDropdown = By.id("fromAccountId");
	private final By applyButton = By.cssSelector("input[value='Apply Now']");
	private final By loanResultPanel = By.cssSelector("#rightPanel");
	private final By newAccountLink = By.xpath("//a[contains(@href,'activity.htm?id=')]");

	public void applyForLoan(String amount, String down) {
		driver.findElement(loanLink).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(loanAmount));
		driver.findElement(loanAmount).clear();
		driver.findElement(loanAmount).sendKeys(amount);

		driver.findElement(downPayment).clear();
		driver.findElement(downPayment).sendKeys(down);

		Select accounts = new Select(driver.findElement(fromAccountDropdown));
		List<WebElement> options = accounts.getOptions();

		if (!options.isEmpty()) {
			String firstAccount = options.get(0).getText();
			accounts.selectByVisibleText(firstAccount);
			System.out.println("Selected first account: " + firstAccount);
		} else {
			System.out.println("⚠️ No accounts found in dropdown.");
		}

		driver.findElement(applyButton).click();
	}

	public String getLoanStatusText() {
		try {
			wait.until(ExpectedConditions.or(
					ExpectedConditions.textToBePresentInElementLocated(loanResultPanel, "Approved"),
					ExpectedConditions.textToBePresentInElementLocated(loanResultPanel, "Denied")));

			String panelText = driver.findElement(loanResultPanel).getText().trim();
			System.out.println("Loan result panel text -> " + panelText);

			if (panelText.toLowerCase().contains("approved"))
				return "Approved";
			if (panelText.toLowerCase().contains("denied"))
				return "Denied";
			return panelText;
		} catch (Exception e) {
			System.out.println("⚠️ Could not find loan result panel with status.");
			return "";
		}
	}

	public String getNewLoanAccountId() {
		try {
			WebElement link = driver.findElement(By.xpath("//a[contains(@href, 'activity.htm?id=')]"));
			String accId = link.getText().trim();
			System.out.println("✅ Loan account created with ID: " + accId);
			return accId;
		} catch (Exception e) {
			System.out.println("⚠️ No loan account ID found on the page.");
			return null;
		}
	}

}
