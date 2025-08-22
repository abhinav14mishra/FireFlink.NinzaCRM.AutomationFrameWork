package ninzaCRM.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ninzaCRM.genericUtilities.WebDriverUtility;

public class CreateContactPage extends WebDriverUtility {
	@FindBy(name = "contactName")
	private WebElement contactNameInput;

	@FindBy(name = "organizationName")
	private WebElement orgNameInput;

	@FindBy(name = "mobile")
	private WebElement mobileInput;

	@FindBy(name = "title")
	private WebElement titleInput;

	@FindBy(name = "email")
	private WebElement emailInput;

	@FindBy(name = "department")
	private WebElement departmentInput;

	@FindBy(name = "officePhone")
	private WebElement officePhoneInput;

	@FindBy(xpath = "//button[.='Create Contact']")
	private WebElement createContactBtn;

	@FindBy(xpath = "//label[contains(.,'Campaign')]//following-sibling::div//button")
	private WebElement addCampaignBtn;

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

	public WebElement getChildPageHeading() {
		return childPageHeading;
	}

	public List<WebElement> getChildPageSelectDropdown() {
		return childPageSelectDropdown;
	}

	public WebElement getChildPageSerachInput() {
		return childPageSerachInput;
	}

	public WebElement getChildPageSelectOption() {
		return childPageSelectOption;
	}

	public WebElement getChildPagePreviousBtn() {
		return childPagePreviousBtn;
	}

	public WebElement getChildPageNextBtn() {
		return childPageNextBtn;
	}

	public CreateContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getContactNameInput() {
		return contactNameInput;
	}

	public WebElement getOrgNameInput() {
		return orgNameInput;
	}

	public WebElement getMobileInput() {
		return mobileInput;
	}

	public WebElement getTitleInput() {
		return titleInput;
	}

	public WebElement getCreateContactBtn() {
		return createContactBtn;
	}

	public WebElement getAddCampaignBtn() {
		return addCampaignBtn;
	}

	public WebElement getEmail() {
		return emailInput;
	}

	public WebElement getDepartment() {
		return departmentInput;
	}

	public WebElement getOfficePhoneInput() {
		return officePhoneInput;
	}

	// Business Library
	public void fillData(WebDriver driver, String contactName, String orgName, String mobile, String title,
			String email, String department, String officePhone) throws InterruptedException {
		contactNameInput.sendKeys(contactName);
		orgNameInput.sendKeys(orgName);
		mobileInput.sendKeys(mobile);
		titleInput.sendKeys(title);
		emailInput.sendKeys(email);
		departmentInput.sendKeys(department);
		officePhoneInput.sendKeys(officePhone);
		addCampaignBtn.click();
		switchWindow(driver, "Select");
		childPageSelectOption.click();
		switchWindow(driver, "Ninza");
		createContactBtn.click();
	}
}
