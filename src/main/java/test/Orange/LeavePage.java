package test.Orange;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LeavePage {
	Page page;
	Locator Leave;
	Locator Apply;
	Locator selectLeaveType;
	Locator FromDate;
	Locator ToDate;
	Locator Comment;
	Locator ApplyButton;

	public LeavePage(Page page) {
		this.page = page;

		Leave = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Leave"));
		Apply = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Apply"));
		selectLeaveType = page.locator(".oxd-select-text").first();
		FromDate = page.locator("//label[text()='From Date']/../following-sibling::div//input");
		ToDate = page.locator("//label[text()='To Date']/../following-sibling::div//input");
		Comment = page.locator("textarea");
		ApplyButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply"));

	}

	public void clickLeave() {

		Leave.click();
	}

	public void clickApply() {

		Apply.click();
	}

	// Select Leave Type
	public void selectLeaveType(String leaveType) {

		selectLeaveType.click();

		Locator option = page.locator(".oxd-select-option").filter(new Locator.FilterOptions().setHasText(leaveType));

		option.first().waitFor();
		option.first().click();
	}

	// Enter From Date
	public void enterFromDate(String fromDate) {

		FromDate.fill(fromDate);
	}

	// Enter To Date
	public void enterToDate(String toDate) {

		ToDate.fill(toDate);
	}

	// Enter Comment
	public void enterComment(String comment) {

		Comment.fill(comment);
	}

	// Click Apply button
	public void clickApplyButton() {

		ApplyButton.click();
	}

	public boolean verifyLeaveApplied() {

		Locator message = page.locator(".oxd-toast-content");

		message.waitFor();

		String text = message.innerText();

		System.out.println("Application message: " + text);

		return text.contains("Successfull Saved");
	}
}
