package test.Orange;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DirectoryPage {
	Page page;
	Locator Directory;
	Locator EmployeeName;
	Locator suggestion;
	Locator Search;
	Locator result;

	public DirectoryPage(Page page) {
		this.page = page;

		Directory = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Directory"));
		EmployeeName = page.locator("input[placeholder='Type for hints...']");
		suggestion = page.locator(".oxd-autocomplete-option");
		Search = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
		result = page.locator(".orangehrm-directory-card");

	}

	// Click Directory menu
	public void clickDirectory() {

		Directory.click();
	}

	// Enter employee name and select suggestion
	public void enterEmployeeName(String employeeName) {

		EmployeeName.fill(employeeName);

		suggestion.filter(new Locator.FilterOptions().setHasText(employeeName));

		suggestion.first().waitFor();
		suggestion.first().click();
	}

	// Click Search
	public void clickSearch() {

		Search.click();
	}

	// Verify employee search result
	public boolean verifyEmployee(String employeeName) {

		result.filter(new Locator.FilterOptions().setHasText(employeeName));

		result.first().waitFor();

		System.out.println("Employee result count: " + result.count());

		return result.count() > 0;
	}
}
