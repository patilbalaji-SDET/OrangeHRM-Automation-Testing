package test.Orange;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ExcelsheetCode;

public class TestCase6_SearchDirectory extends BaseTest {
	@Test(retryAnalyzer = utility.RetryLogic.class, dataProvider = "directoryData", dataProviderClass = ExcelsheetCode.class)
	public void SearchDirectory(String employeeName) {

		System.out.println("Searching Employee: " + employeeName);

		TestCase1_LoginToOrange login = new TestCase1_LoginToOrange();
		login.VerifyLogin();

		DirectoryPage directory = new DirectoryPage(page);

		// Click Directory
		directory.clickDirectory();

		// Enter Employee Name
		directory.enterEmployeeName(employeeName);

		// Click Search
		directory.clickSearch();

		// Verify Employee
		Assert.assertTrue(directory.verifyEmployee(employeeName), "Employee not found in Directory: " + employeeName);
		System.out.println("Employee found successfully: " + employeeName);
	}

}
