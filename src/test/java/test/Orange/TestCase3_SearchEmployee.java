
package test.Orange;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ExcelsheetCode;

public class TestCase3_SearchEmployee extends BaseTest {

	@Test(retryAnalyzer = utility.RetryLogic.class, dataProvider = "addProducts", dataProviderClass = ExcelsheetCode.class)

	public void SearchEmployee(String firstName, String lastName) {

		
		TestCase1_LoginToOrange login = new TestCase1_LoginToOrange();
		login.VerifyLogin();
		PIMPage pim = new PIMPage(page);

		pim.clickPIM();
		pim.enterEmployeeName(firstName,lastName);
		pim.clickSearch();
		Assert.assertTrue(pim.verifyEmployee(firstName, lastName), "Employee not found: " + firstName + " " + lastName);

	}
}
