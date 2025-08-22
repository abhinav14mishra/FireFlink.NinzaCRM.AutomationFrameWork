package ninzaCRM.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ninzaCRM.genericUtilities.WebDriverUtility;

public class CreatePurchaseOrderPage extends WebDriverUtility {

	@FindBy(name = "dueDate")
	private WebElement dueDateInput;

	@FindBy(name = "subject")
	private WebElement subjectInput;

	@FindBy(name = "status")
	private WebElement statusInput;

	@FindBy(xpath = "//label[contains(.,'Contact')]//following-sibling::div//button")
	private WebElement selectContactBtn;

	@FindBy(xpath = "(//textarea[@name='address'])[1]")
	private WebElement billingAddressInput;

	@FindBy(xpath = "(//textarea[@name='address'])[2]")
	private WebElement shippingAddressInput;

	@FindBy(xpath = "(//input[@name='poBox'])[1]")
	private WebElement billingPoBoxInput;

	@FindBy(xpath = "(//input[@name='poBox'])[2]")
	private WebElement shippingPoBoxInput;

	@FindBy(xpath = "(//input[@name='city'])[1]")
	private WebElement billingCityInput;

	@FindBy(xpath = "(//input[@name='city'])[2]")
	private WebElement shippingCityInput;

	@FindBy(xpath = "(//input[@name='state'])[1]")
	private WebElement billingStateInput;

	@FindBy(xpath = "(//input[@name='state'])[2]")
	private WebElement shippingStateInput;

	@FindBy(xpath = "(//input[@name='postalCode'])[1]")
	private WebElement shippingPostalCodeInput;

	@FindBy(xpath = "(//input[@name='postalCode'])[2]")
	private WebElement billingPostalCodeInput;

	@FindBy(xpath = "(//input[@name='country'])[1]")
	private WebElement shippingCountryInput;

	@FindBy(xpath = "(//input[@name='country'])[2]")
	private WebElement billingCountryInput;

	@FindBy(xpath = "//label[contains(.,'Product')]//following-sibling::div//button")
	private WebElement selectProductBtn;

	@FindBy(xpath = "//input[@placeholder='Enter discount']")
	private WebElement discountInput;

	@FindBy(xpath = "//input[@placeholder='Enter shipping charges']")
	private WebElement shippingChargesInput;

	@FindBy(xpath = "//h3[contains(.,'')]")
	private WebElement childPageHeading;

	@FindBy(xpath = "//select[@id='search-criteria']")
	private List<WebElement> childPageSelectDropdown;

	@FindBy(xpath = "//input[@id='search-input']")
	private WebElement childPageSerachInput;

	@FindBy(xpath = "//td[contains(.,'Select')]")
	private WebElement childPageSelectOption;

	@FindBy(xpath = "//button[@id='prev-btn']")
	private WebElement childPagePreviousBtn;

	@FindBy(xpath = "//button[@id='next-btn']")
	private WebElement childPageNextBtn;

	@FindBy(xpath = "//button[contains(.,'Create')]")
	private WebElement createPurchaseOrderBtn;

	public CreatePurchaseOrderPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void fillData(WebDriver driver, String date, String subject, String status, String bAddress, String sAddress,
			String bPoBox, String sPoBox, String bCity, String sCity, String bState, String sState, String bPostalCode,
			String sPostalCode, String bCountry, String sCountry, String discount, String sCharges) {
		dueDateInput.sendKeys(date);
		subjectInput.sendKeys(subject);
		statusInput.sendKeys(status);

		selectContactBtn.click();
		switchWindow(driver, "Select");
		childPageSelectOption.click();
		switchWindow(driver, "Ninza");

		billingAddressInput.sendKeys(bAddress);
		shippingAddressInput.sendKeys(sAddress);
		billingPoBoxInput.sendKeys(bPoBox);
		shippingPoBoxInput.sendKeys(sPoBox);
		billingCityInput.sendKeys(bCity);
		shippingCityInput.sendKeys(sCity);
		billingStateInput.sendKeys(bState);
		shippingStateInput.sendKeys(sState);
		billingPostalCodeInput.sendKeys(bPostalCode);
		shippingPostalCodeInput.sendKeys(sPostalCode);
		billingCountryInput.sendKeys(bCountry);
		shippingCountryInput.sendKeys(sCountry);

		selectProductBtn.click();
		switchWindow(driver, "Select");
		childPageSelectOption.click();
		switchWindow(driver, "Ninza");

		discountInput.sendKeys(discount);
		shippingChargesInput.sendKeys(sCharges);

		createPurchaseOrderBtn.click();
	}

}
