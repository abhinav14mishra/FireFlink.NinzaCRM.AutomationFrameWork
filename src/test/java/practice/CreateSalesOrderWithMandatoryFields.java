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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateSalesOrderWithMandatoryFields {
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

		String winId = driver.getWindowHandle();
		FileInputStream fisExcel = new FileInputStream("src/test/resources/TestData.xlsx");

		Row row = WorkbookFactory.create(fisExcel).getSheet("TestCase").getRow(13);
		String name = row.getCell(2).getStringCellValue();
		String org = row.getCell(3).getStringCellValue();
		String mobile = "9" + String.format("%09d", (int) (Math.random() * 1000000000));
		String title = row.getCell(4).getStringCellValue();
		String campaign = row.getCell(5).getStringCellValue();
		driver.findElement(By.xpath("//a[.='Contacts']")).click();
		checkVisibility("//b[text()='Contacts']", "Contacts");
		driver.findElement(By.xpath("//span[.='Create Contact']")).click();
		driver.findElement(By.xpath("//input[@name='contactName']")).sendKeys(name);
		driver.findElement(By.xpath("//input[@name='organizationName']")).sendKeys(org);
		driver.findElement(By.xpath("//input[@name='mobile']")).sendKeys(mobile);
		driver.findElement(By.xpath("//input[@name='title']")).sendKeys(title);
		driver.findElement(By.xpath("//label[contains(.,'Campaign')]//following-sibling::div//button")).click();
		Set<String> winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}

		driver.findElement(By.xpath("//input[@id='search-input']")).sendKeys(campaign, Keys.ENTER);
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);
		driver.findElement(By.xpath("//button[.='Create Contact']")).click();
		checkVisibility("//div[@class='Toastify__toast-body' and contains(.,'Added')]", name);

		customWait();

		driver.findElement(By.xpath("//a[.='Opportunities']")).click();
		checkVisibility("//b[text()='Opportunities']", "Opportunities");
		driver.findElement(By.xpath("//span[contains(.,'Create')]")).click();
		String data = row.getCell(6).getStringCellValue();
		String date = row.getCell(7).getStringCellValue();

		driver.findElement(By.xpath("//input[@name='nextStep']")).sendKeys(data);
		driver.findElement(By.xpath("//input[@name='opportunityName']")).sendKeys(data);
		driver.findElement(By.xpath("//input[@name='salesStage']")).sendKeys(data);
		driver.findElement(By.xpath("//input[@name='amount']"))
				.sendKeys("9" + String.format("%09d", (int) (Math.random() * 10000)));
		driver.findElement(By.xpath("//input[@name='businessType']")).sendKeys(data);
		driver.findElement(By.xpath("//label[contains(.,'Lead')]//following-sibling::div//button")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);

		driver.findElement(By.xpath("//button[contains(.,'Create')]")).click();
		customWait();

		driver.findElement(By.xpath("//a[.='Quotes']")).click();
		checkVisibility("//b[text()='Quotes']", "Quotes");
		driver.findElement(By.xpath("//span[contains(.,'Create')]")).click();
		driver.findElement(By.xpath("//input[@name='quoteStage']")).sendKeys(data);
		driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(data);
		driver.findElement(By.xpath("//label[contains(.,'Opportunity')]//following-sibling::div//button")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}

		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);

		driver.findElement(By.xpath("//input[@name='validTill']")).sendKeys(date);

		driver.findElement(By.xpath("//label[contains(.,'Contact')]//following-sibling::div//button")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}

		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);

		String address = row.getCell(8).toString();
		String poBox = row.getCell(9).toString();
		String city = row.getCell(10).toString();
		String state = row.getCell(11).toString();
		String postalCode = row.getCell(12).toString();
		String country = row.getCell(13).toString();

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

		String quantity = String.valueOf((int) row.getCell(14).getNumericCellValue());
		int randomThreeDigits = (int) (Math.random() * 900) + 100; // range: 100–999
		String proName = row.getCell(15).getStringCellValue() + randomThreeDigits;
		String price = String.valueOf((int) row.getCell(16).getNumericCellValue());
		String category = row.getCell(17).getStringCellValue();
		String vID = row.getCell(18).getStringCellValue();

		driver.findElement(By.xpath("//a[.='Products']")).click();
		checkVisibility("//b[text()='Products']", "Products");
		driver.findElement(By.xpath("//span[contains(.,'Add')]")).click();
		driver.findElement(By.xpath("//input[@name='quantity']")).sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
		driver.findElement(By.xpath("//input[@name='quantity']")).sendKeys(quantity);
		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(proName);
		driver.findElement(By.xpath("//input[@name='price']")).sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
		driver.findElement(By.xpath("//input[@name='price']")).sendKeys(price);
		WebElement proCategory = driver.findElement(By.xpath("//select[@name='productCategory']"));
		Select sel = new Select(proCategory);
		sel.selectByValue(category);
		WebElement vendorId = driver.findElement(By.xpath("//select[@name='vendorId']"));
		Select sel2 = new Select(vendorId);
		sel2.selectByValue(vID);
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		customWait();
		
		
		driver.findElement(By.xpath("//a[.='Sales Order']")).click();
		checkVisibility("//b[text()='Sales Order']", "Sales Order");
		driver.findElement(By.xpath("//span[contains(.,'Create Order')]")).click();
		driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(data);
		driver.findElement(By.xpath("//input[@name='validTill']")).sendKeys(date);
		
		driver.findElement(By.xpath("//label[contains(.,'Opportunity')]//following-sibling::div//button")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}

		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);
		
		driver.findElement(By.xpath("//label[contains(.,'Quote')]//following-sibling::div//button")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}

		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);
		
		driver.findElement(By.xpath("//label[contains(.,'Contact')]//following-sibling::div//button")).click();
		winIDs = driver.getWindowHandles();
		for (String winHandle : winIDs) {
			if (!(winId.equals(winHandle))) {
				driver.switchTo().window(winHandle);
				winIDs.clear();
				break;
			}
		}

		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		driver.switchTo().window(winId);
		

		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[@class='user-icon']"))).perform();
		driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		driver.quit();
	}

}
