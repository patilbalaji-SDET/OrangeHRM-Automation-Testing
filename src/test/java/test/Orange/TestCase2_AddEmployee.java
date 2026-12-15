package test.Orange;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ExcelsheetCode;

@Listeners(utility.ListenerLogic.class)
public class TestCase2_AddEmployee extends BaseTest {

	@Test(retryAnalyzer = utility.RetryLogic.class, dataProvider = "addProducts", dataProviderClass = ExcelsheetCode.class)
	public void AddEmployee(String firstname, String lastname) {

		TestCase1_LoginToOrange login = new TestCase1_LoginToOrange();
		login.VerifyLogin();

		PIMPage pim = new PIMPage(page);
		pim.clickPIM();
		pim.clickAddButton();
		pim.enterFirstName(firstname);
		pim.enterLastName(lastname);
		pim.clickSaveButton();
		Assert.assertTrue(pim.verifyEmployeeDetails(firstname, lastname), "Employee was not created successfully");
		System.out.println("Employee added successfully: " + firstname + " " + lastname);

	}
}
