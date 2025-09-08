package com.parabank.tests;

import com.parabank.framework.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.parabank.pages.LoginPage;
import com.parabank.pages.TransferFundPage;

public class TransferFundsTest extends BaseTest {

	@Test(priority = 1, description = "Transfer funds from Loan account to Savings account")
	public void tc11_transferFundsFromLoanToSavings() {
		System.out.println("----- Test Case 11: Fund Transfer -----");
		new LoginPage().login("john", "demo");
		TransferFundPage tf = new TransferFundPage();

		String amount = "100";
		String fromAccount = LoanTest.loanAccountId;
		String toAccount = OpenAccountTest.newSId;

		tf.transfer(amount, fromAccount, toAccount);

		boolean transferSuccess = tf.isTransferComplete();
		Assert.assertTrue(transferSuccess, "Transfer should complete successfully.");

		System.out.println("✅ Funds transferred successfully from Loan account (" + fromAccount
				+ ") to Savings account (" + toAccount + ").");
		System.out.println("------------------------------------------------------\n");

	}
}
