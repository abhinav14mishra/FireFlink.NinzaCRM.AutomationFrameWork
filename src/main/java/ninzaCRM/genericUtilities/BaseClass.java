package ninzaCRM.genericUtilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import ninzaCRM.ObjectRepository.DashboardPage;
import ninzaCRM.ObjectRepository.LoginPage;

public class BaseClass {

	public WebDriverUtility wD = new WebDriverUtility();
	public FileUtility fU = new FileUtility();
	public JavaUtility jU = new JavaUtility();
	public WebDriver driver = null;
	public static WebDriver sDriver = null;

	@BeforeSuite(alwaysRun = true)
	public void beforeSuiteConfig() {

		System.out.println("==========DataBase Connection Establised==========");

	}

//	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void beforeClassConfig(/* String BROWSER */) throws IOException {

		String BROWSER = fU.readDataFromPropertyFile("browser");
		String URL = fU.readDataFromPropertyFile("url");
		if (BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();

		} else if (BROWSER.equalsIgnoreCase("ChromePrivate")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			driver = new ChromeDriver(options);

		} else {
			driver = new ChromeDriver();

		}

		// For Listener
		sDriver = driver;

		System.out.println("==========Browser Maximized==========");
		wD.maximizeWindow(driver);

		wD.implicitwait(driver);
		System.out.println("==========Browser Launched==========");
		driver.get(URL);
		System.out.println("==========Link Navigated==========");

	}

	@BeforeMethod(alwaysRun = true)
	public void beforeMethodConfig() throws IOException {

		String USERNAME = fU.readDataFromPropertyFile("username");
		String PASSWORD = fU.readDataFromPropertyFile("password");
		LoginPage lP = new LoginPage(driver);
		lP.loginToApp(USERNAME, PASSWORD);
		System.out.println("==========Login Successfully==========");

	}

	@AfterMethod(alwaysRun = true)
	public void afterMethodConfig() {
	    try {
	        DashboardPage dP = new DashboardPage(driver);
	        dP.logoutOfApp();
	        System.out.println("==========LogOut Successfully==========");
	    } catch (Exception e) {
	        System.out.println("==========Logout skipped due to error: " + e.getMessage() + " ==========");
	    }
	}


	@AfterClass(alwaysRun = true)
	public void afterClassConfig() {
		driver.quit();
		System.out.println("==========Browser Closed==========");
	}

	@AfterSuite(alwaysRun = true)
	public void afterSuiteConfig() {
		System.out.println("==========DataBase Connection Closed==========");
	}

}
