package com.parabank.tests;

import com.parabank.framework.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.parabank.pages.LoginPage;
import com.parabank.pages.TransactionsPage;

public class TransactionsTest extends BaseTest {

	@Test(priority = 1, description = "Validate transaction history page is accessible")
	public void tc13_validateTransactionHistoryFlow() throws InterruptedException {
		System.out.println("----- Test Case 12: Transaction History -----");

		new LoginPage().login("john", "demo");

		TransactionsPage tx = new TransactionsPage();
		tx.openFirstAccountActivity();

		boolean hasHistory = tx.hasTransactionsTable();
		Assert.assertTrue(hasHistory, "Transaction history table should be displayed.");

		Thread.sleep(5000);

		System.out.println("-------------------------------------------------\n");
	}
}
