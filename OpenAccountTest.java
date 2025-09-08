package com.parabank.tests;

import com.parabank.framework.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.parabank.pages.LoginPage;
import com.parabank.pages.OpenAccountPage;

public class OpenAccountTest extends BaseTest {

	public static String newSId;

	@Test(priority = 1)
	public void tc07_openNewCheckingAccount() {
		System.out.println("----- Test Case 7: Open New Checking Account -----");
		new LoginPage().login("john", "demo");
		OpenAccountPage oa = new OpenAccountPage();
		String newId = oa.openNewCheckingAccount();
		Assert.assertTrue(newId != null && !newId.isEmpty(), "New checking account should be created.");
		System.out.println("✅ Checking account created with ID: " + newId);
		System.out.println("--------------------------------------------------\n");
	}

	@Test(priority = 2)
	public void tc08_openNewSavingsAccount() {
		System.out.println("----- Test Case 8: Open New Savings Account -----");
		new LoginPage().login("john", "demo");
		OpenAccountPage oa = new OpenAccountPage();

		newSId = oa.openNewSavingsAccount();

		Assert.assertTrue(newSId != null && !newSId.isEmpty(), "New savings account should be created.");
		System.out.println("✅ Savings account created with ID: " + newSId);
		System.out.println("-------------------------------------------------\n");
	}
}
