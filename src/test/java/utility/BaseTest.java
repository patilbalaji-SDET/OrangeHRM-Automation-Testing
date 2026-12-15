package utility;

import java.nio.file.Paths;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

import io.github.cdimascio.dotenv.Dotenv;

public class BaseTest extends ListenerLogic {

	Dotenv env = Dotenv.load();
	String url = env.get("url");

	@Parameters("engine")
	@BeforeMethod
	public void launch(String nameOfEngine) {
		if (nameOfEngine.equals("chromium")) {
			playwright = Playwright.create();
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			browserContext = browser.newContext();

			// video
			browserContext = browser.newContext(new Browser.NewContextOptions().setRecordVideoDir(
					Paths.get("C:\\Users\\Om computers\\eclipse-workspace\\OrangeHRM\\test-output\\Video")));

			// Tracing
			browserContext.tracing()
					.start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));

			page = browserContext.newPage();

		}

		if (nameOfEngine.equals("firefox")) {
			playwright = Playwright.create();
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			browserContext = browser.newContext();
			page = browserContext.newPage();

		}
		page.navigate(url);

	}

	@AfterMethod
	public void quit(ITestResult result) {
		browserContext.tracing().stop(new Tracing.StopOptions()
				.setPath(Paths.get("C:\\Users\\Om computers\\eclipse-workspace\\OrangeHRM\\test-output\\Tracing")));
		browserContext.close();

		browser.close();

	}
}
