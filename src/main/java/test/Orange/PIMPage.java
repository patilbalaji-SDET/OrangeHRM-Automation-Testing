
package test.Orange;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

public class PIMPage {

	Page page;
	Locator PIM;
	Locator AddButton;
	Locator login;
	Locator FirstName;
	Locator LastName;
	Locator SaveButton;
	Locator EmployeeName;
	Locator selectEmployee;
	Locator search;
	Locator employeeRow;

	public PIMPage(Page page) {
		this.page = page;

		PIM = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("PIM"));
		AddButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add"));
		FirstName = page.getByPlaceholder("First Name");
		LastName = page.getByPlaceholder("Last Name");
		SaveButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save"));
		EmployeeName = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints..."))
				.first();
		// selectEmployee = page.locator(".oxd-autocomplete-text-input--after").first();
		selectEmployee = page.locator(".oxd-autocomplete-option").first();

		search = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
		employeeRow = page.locator(".oxd-table-row");

	}

	// Click PIM menu
	public void clickPIM() {
		PIM.click();

	}

	// Click Add button
	public void clickAddButton() {
		AddButton.click();
	}

	// Enter First Name
	public void enterFirstName(String firstName) {

		FirstName.fill(firstName);
	}

	// Enter Last Name
	public void enterLastName(String lastName) {

		LastName.fill(lastName);
	}

	// Click Save button
	public void clickSaveButton() {

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	}

	// Verify employee details
	public boolean verifyEmployeeDetails(String firstName, String lastName) {

		return FirstName.inputValue().equals(firstName) && LastName.inputValue().equals(lastName);
	}

	// Search employee by name
	public void enterEmployeeName(String firstName, String lastName) {

		PIM.click();

		EmployeeName.fill(firstName + " " + lastName);

		// Select employee suggestion
		selectEmployee.click();
	}

	public void clickSearch() {
		search.click();
	}

	// Verify employee in search results
	public boolean verifyEmployee(String firstName, String lastName) {

		employeeRow.filter(new Locator.FilterOptions().setHasText(firstName).setHasText(lastName));

		return employeeRow != null;
	}
}
