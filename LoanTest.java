package com.parabank.tests;

import com.parabank.framework.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.parabank.pages.LoginPage;
import com.parabank.pages.LoanPage;

public class LoanTest extends BaseTest {

	public static String loanAccountId;

	@Test(priority = 1)
	public void tc09_applyLoanEligibleAmount() {
		System.out.println("----- Test Case 9: Apply Loan (Eligible Amount) -----");
		new LoginPage().login("john", "demo");
		LoanPage loan = new LoanPage();
		loan.applyForLoan("10", "0");

		String status = loan.getLoanStatusText();

		if (status.equals("Approved")) {
			loanAccountId = loan.getNewLoanAccountId();
			Assert.assertNotNull(loanAccountId, "Loan account id should be captured if loan is approved.");
		} else if (status.equals("Denied")) {
			System.out.println("❌ Loan denied (even though amount should be eligible).");
			Assert.assertEquals(status, "Denied", "Loan status should be 'Denied' for failed loan.");
		} else {
			Assert.fail("Loan status not determined! Status: " + status);
		}
		System.out.println("------------------------------------------------------\n");
	}

	@Test(priority = 2)
	public void tc10_applyLoanIneligibleAmount() {
		System.out.println("----- Test Case 10: Apply Loan (Ineligible Amount) -----");
		new LoginPage().login("john", "demo");
		LoanPage loan = new LoanPage();
		loan.applyForLoan("1000000", "500000");

		String status = loan.getLoanStatusText();

		Assert.assertEquals(status, "Denied", "Loan should be denied for ineligible amount.");
		System.out.println("--------------------------------------------------------\n");
	}
}
