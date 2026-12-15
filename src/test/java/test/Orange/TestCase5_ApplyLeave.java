package test.Orange;

import org.testng.Assert;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ExcelsheetCode;

public class TestCase5_ApplyLeave extends BaseTest {
	@Test(retryAnalyzer = utility.RetryLogic.class, dataProvider = "leaveData", dataProviderClass = ExcelsheetCode.class)
	public void ApplyLeave(String leaveType, String fromDate, String toDate, String comment) {

		TestCase1_LoginToOrange login = new TestCase1_LoginToOrange();
		login.VerifyLogin();

		LeavePage leave = new LeavePage(page);

		leave.clickLeave();

		// Click Apply
		leave.clickApply();

		// Select Leave Type
		leave.selectLeaveType(leaveType);

		// Enter From Date
		leave.enterFromDate(fromDate);

		// Enter To Date
		leave.enterToDate(toDate);

		// Enter Comment
		leave.enterComment(comment);
		leave.clickApplyButton();

		// Verify result
		Assert.assertTrue(leave.verifyLeaveApplied(), "Leave application was not submitted successfully");

		System.out.println("Leave applied successfully!");
	}
}
