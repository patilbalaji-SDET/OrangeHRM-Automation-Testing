package test.Orange;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AdminPage {

	Page page;
	Locator Admin;
	Locator UserName;
	Locator Search;
	Locator result;

	public AdminPage(Page page) {
		this.page = page;

		Admin = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin"));
		UserName = page.locator("(//input[@class=\"oxd-input oxd-input--active\"])[2]");
		Search = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
		result = page.locator(".oxd-table-row");

	}

	public void clickAdmin() {
		Admin.click();
	}

	public void enterUsername(String username) {
		UserName.fill(username);
	}

	public void clickSearch() {
		Search.click();
	}

	// Verify user in result
	public boolean verifyUser(String username) {

		result.filter(new Locator.FilterOptions().setHasText(username));

		return result.count() > 0;
	}

}
