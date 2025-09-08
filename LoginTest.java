package com.parabank.tests;

import com.parabank.framework.BaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import com.parabank.pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test(priority = 1)
	public void tc04_loginWithValidCredentials() {
		System.out.println("----- Test Case 4: Login with Valid Credentials -----");
		LoginPage login = new LoginPage();
		login.login("john", "demo");
		Assert.assertTrue(login.isLoggedIn(), "Login should succeed with valid credentials.");
		System.out.println("-----------------------------------------------------\n");
	}

	@Test(priority = 2)
	public void tc05_loginWithInvalidCredentials() {
		System.out.println("----- Test Case 5: Login with Invalid Credentials -----");
		System.out.println("Skipped because ParaBank demo site allows invalid login.");
		System.out.println("-----------------------------------------------------\n");
		throw new SkipException("Skipped because ParaBank demo site allows invalid login. Test not executable.");
	}

	@Test(priority = 3)
	public void tc06_loginWithEmptyFields() {
		System.out.println("----- Test Case 6: Login with Empty Fields -----");
		LoginPage login = new LoginPage();
		login.login("", "");

		Assert.assertTrue(login.isErrorDisplayed(), "Error message should be displayed for empty fields.");
		Assert.assertEquals(login.getErrorMessage(), "Please enter a username and password.",
				"Error message should match for empty fields.");
		System.out.println("------------------------------------------------\n");
	}
}
