package test.Orange;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ExcelsheetCode;

public class TestCase4_SearchUser extends BaseTest {
	@Test(retryAnalyzer = utility.RetryLogic.class, dataProvider = "adminUsers", dataProviderClass = ExcelsheetCode.class)

	public void SearchUser(String username) {

		TestCase1_LoginToOrange login = new TestCase1_LoginToOrange();
		login.VerifyLogin();

		AdminPage admin = new AdminPage(page);

		admin.clickAdmin();

		admin.enterUsername(username);

		admin.clickSearch();

		Assert.assertTrue(admin.verifyUser(username), "User not found: " + username);

		System.out.println("User found successfully: " + username);
	}
}
