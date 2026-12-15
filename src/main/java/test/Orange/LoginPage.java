package test.Orange;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import io.github.cdimascio.dotenv.Dotenv;

public class LoginPage {

	Page page;
	BrowserContext browserContext;
	Locator Username;
	Locator Password;
	Locator login;

	public LoginPage(Page page) {
		this.page = page;

		Username = page.getByPlaceholder("Username");
		Password = page.getByPlaceholder("Password");
		login = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("login"));

	}

	public void ClickLogin() {

		Dotenv env = Dotenv.load();

		String username = env.get("un");
		Username.fill(username);
		String password = env.get("password");
		Password.fill(password);
		login.click();

	}

}
