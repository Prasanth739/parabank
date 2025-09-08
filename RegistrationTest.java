package com.parabank.tests;

import com.parabank.framework.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.parabank.pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

	private static String registeredUsername;

	@Test(priority = 1)
	public void tc01_registerWithValidDetails() {
		System.out.println("----- Test Case 1: Register with Valid Details -----");

		registeredUsername = "john" + System.currentTimeMillis();

		RegistrationPage reg = new RegistrationPage();
		reg.registerUser("John", "Doe", "123 Main St", "NYC", "NY", "10001", "1234567890",
				"999-99-" + registeredUsername.substring(registeredUsername.length() - 4), registeredUsername,
				"Password123!");

		Assert.assertTrue(reg.isRegistered(), "Registration should succeed.");
		System.out.println("---------------------------------------------------\n");
	}

	@Test(priority = 2)
	public void tc02_registerWithExistingUsername() {
		System.out.println("----- Test Case 2: Register with Existing Username -----");

		RegistrationPage reg = new RegistrationPage();
		reg.registerUser("John", "Doe", "123 Main St", "NYC", "NY", "10001", "1234567890", "999-99-0000",
				registeredUsername, "Password123!");

		Assert.assertFalse(reg.isRegistered(), "Registration should fail for existing username.");
		System.out.println("❌ Registration failed - username already exists.");
		System.out.println("---------------------------------------------------------\n");
	}

	@Test(priority = 3)
	public void tc03_registerWithMissingFields() {
		System.out.println("----- Test Case 3: Register with Missing Fields -----");

		RegistrationPage reg = new RegistrationPage();
		reg.registerUser("", "", "", "", "", "", "", "", "", "");

		Assert.assertFalse(reg.isRegistered(), "Registration should fail for missing mandatory fields.");
		System.out.println("❌ Registration failed - missing required fields.");
		System.out.println("------------------------------------------------------\n");
	}
}
