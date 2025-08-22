package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VerifyPurchaseOrderWithUpdatedContact {
	private static WebDriver driver = null;

	public static void checkVisibility(String path, String msg) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(path)));
			System.out.println("PASS: " + msg + " displayed.");
		} catch (Exception e) {
			System.out.println("FAIL: " + msg + " not displayed.");
			driver.quit();
			System.exit(0);
		}
	}

	public static void customWait() {
		try {
			Thread.sleep(7500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream(
				"X:\\Advance Selenium\\FireFlink.NinzaCRM.AutomationFrameWork\\src\\test\\resources\\CommonData.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		String browser = pObj.getProperty("browser");
		String url = pObj.getProperty("url");
		String username = pObj.getProperty("username");
		String password = pObj.getProperty("password");

		if (browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();

		} else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();

		} else {
			driver = new ChromeDriver();

		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get(url);

		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[contains(.,'Sign In')]")).click();

		FileInputStream fisExcel = new FileInputStream("src/test/resources/TestData.xlsx");
		Row row = WorkbookFactory.create(fisExcel).getSheet("TestCase").getRow(10);
		String winId = driver.getWindowHandle();
		int randomThreeDigits = (int) (Math.random() * 900) + 100; // range: 100–999

		driver.findElement(By.xpath("//a[.='Purchase Order']")).click();
		checkVisibility("//b[text()='Purchase Orders']", "Purchase Order");
		driver.findElement(By.xpath("//span[contains(.,'Create Order')]")).click();
		String date = row.getCell(2).getStringCellValue();
		String subject = row.getCell(3).getStringCellValue() + randomThreeDigits;

		driver.findElement(By.xpath("//input[@name='dueDate']")).sendKeys(date);
		driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(subject);
		driver.findElement(By.xpath("//label[contains(.,'Contact')]//following-sibling::div//button")).click();
		Set<String> winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}
		Select sel3 = new Select(driver.findElement(By.xpath("//select[@id='search-criteria']")));
		sel3.selectByIndex(1);
		driver.findElement(By.xpath("//input[@id='search-input']")).sendKeys("Capgemini", Keys.ENTER);
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);

		String address = row.getCell(4).toString();
		String poBox = row.getCell(5).toString();
		String city = row.getCell(6).toString();
		String state = row.getCell(7).toString();
		String postalCode = row.getCell(8).toString();
		String country = row.getCell(9).toString();

		driver.findElement(By.xpath("(//textarea[@name='address'])[1]")).sendKeys(address);
		driver.findElement(By.xpath("(//textarea[@name='address'])[2]")).sendKeys(address);
		driver.findElement(By.xpath("(//input[@name='poBox'])[1]")).sendKeys(poBox);
		driver.findElement(By.xpath("(//input[@name='poBox'])[2]")).sendKeys(poBox);
		driver.findElement(By.xpath("(//input[@name='city'])[1]")).sendKeys(city);
		driver.findElement(By.xpath("(//input[@name='city'])[2]")).sendKeys(city);
		driver.findElement(By.xpath("(//input[@name='state'])[1]")).sendKeys(state);
		driver.findElement(By.xpath("(//input[@name='state'])[2]")).sendKeys(state);
		driver.findElement(By.xpath("(//input[@name='postalCode'])[1]")).sendKeys(postalCode);
		driver.findElement(By.xpath("(//input[@name='postalCode'])[2]")).sendKeys(postalCode);
		driver.findElement(By.xpath("(//input[@name='country'])[1]")).sendKeys(country);
		driver.findElement(By.xpath("(//input[@name='country'])[2]")).sendKeys(country);
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}
		Select sel4 = new Select(driver.findElement(By.xpath("//select[@id='search-criteria']")));
		sel4.selectByIndex(1);
		driver.findElement(By.xpath("//input[@id='search-input']")).sendKeys("VivoBook", Keys.ENTER);
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);
		driver.findElement(By.xpath("//button[contains(.,'Create')]")).click();
		customWait();
		
		driver.findElement(By.xpath("//a[.='Contacts']")).click();
		checkVisibility("//b[text()='Contacts']", "Contacts");
		driver.findElement(By.xpath("//a[@class='edit']")).click();
		driver.findElement(By.xpath("//input[@name='contactName']")).sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
		driver.findElement(By.xpath("//input[@name='contactName']"))
				.sendKeys(row.getCell(12).getStringCellValue());
		driver.findElement(By.xpath("//button[contains(.,'Update')]")).click();
		checkVisibility("//div[@class='Toastify__toast-body']", "Update");
		customWait();
		driver.findElement(By.xpath("//a[.='Purchase Order']")).click();
		checkVisibility("//b[text()='Purchase Orders']", "Purchase Order");
		
		Select sel2 = new Select(driver.findElement(By.xpath("//select[@class='form-control']")));
		sel2.selectByIndex(1);
		driver.findElement(By.xpath("//input[@class='form-control']")).sendKeys(row.getCell(10).toString(), Keys.ENTER);
		driver.findElement(By.xpath("//a[@class='edit']")).click();
		System.out.println(driver.findElement(By.xpath("(//input)[5]")).getAttribute("value"));
		driver.findElement(By.xpath("//button[contains(.,'Update')]")).click();
		checkVisibility("//div[@class='Toastify__toast-body']", "Update");
		customWait();
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[@class='user-icon']"))).perform();
		driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		driver.quit();
	}

}
