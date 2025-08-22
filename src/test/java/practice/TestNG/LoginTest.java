package practice.TestNG;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ninzaCRM.ObjectRepository.LoginPage;
import ninzaCRM.genericUtilities.FileUtility;
import ninzaCRM.genericUtilities.ListenersImplementation;
import ninzaCRM.genericUtilities.WebDriverUtility;


@Listeners(ninzaCRM.genericUtilities.ListenersImplementation.class)

public class LoginTest{
	@Test
	public void loginTest() throws IOException {
		WebDriverUtility wD = new WebDriverUtility();
		FileUtility fU = new FileUtility();

		String BROWSER = fU.readDataFromPropertyFile("browser");
		String URL = fU.readDataFromPropertyFile("url");
		String USERNAME = fU.readDataFromPropertyFile("username");
		String PASSWORD = fU.readDataFromPropertyFile("password");
		WebDriver driver = null;
		if (BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();

		} else {
			driver = new ChromeDriver();

		}
		wD.maximizeWindow(driver);
		wD.implicitwait(driver);
		driver.get(URL);

		LoginPage lP = new LoginPage(driver);
		lP.loginToApp(USERNAME, PASSWORD);

		driver.quit();
	}

}
