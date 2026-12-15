package test.Orange;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import test.Orange.LoginPage;
import utility.BaseTest;

@Listeners(utility.ListenerLogic.class)
public class TestCase1_LoginToOrange extends BaseTest {

	@Test(retryAnalyzer = utility.RetryLogic.class)
	public void VerifyLogin() {

		LoginPage login = new LoginPage(page);

		login.ClickLogin();

	}
}
