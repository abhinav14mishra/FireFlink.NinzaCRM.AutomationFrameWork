package ninzaCRM.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ninzaCRM.genericUtilities.WebDriverUtility;

public class CreateOpportunitiesPage extends WebDriverUtility {

	@FindBy(name = "nextStep")
	private WebElement nextStepInput;

	@FindBy(name = "opportunityName")
	private WebElement opportunityNameInput;

	@FindBy(name = "salesStage")
	private WebElement salesStageInput;

	@FindBy(name = "amount")
	private WebElement amountInput;

	@FindBy(name = "probability")
	private WebElement probabilityInput;

	@FindBy(name = "businessType")
	private WebElement businessTypeInput;

	@FindBy(xpath = "//label[contains(.,'Lead')]//following-sibling::div//button")
	private WebElement selectLeadBtn;

	@FindBy(name = "assignedTo")
	private WebElement assignedToInput;

	@FindBy(name = "description")
	private WebElement descriptionInput;

	@FindBy(name = "expectedCloseDate")
	private WebElement expectedCloseDateInput;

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
	private WebElement createOpportunityBtn;

	public CreateOpportunitiesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getNextStepInput() {
		return nextStepInput;
	}

	public WebElement getOpportunityNameInput() {
		return opportunityNameInput;
	}

	public WebElement getSalesStageInput() {
		return salesStageInput;
	}

	public WebElement getAmountInput() {
		return amountInput;
	}

	public WebElement getProbabilityInput() {
		return probabilityInput;
	}

	public WebElement getBusinessTypeInput() {
		return businessTypeInput;
	}

	public WebElement getSelectLeadBtn() {
		return selectLeadBtn;
	}

	public WebElement getAssignedToInput() {
		return assignedToInput;
	}

	public WebElement getDescriptionInput() {
		return descriptionInput;
	}

	public WebElement getExpectedCloseDateInput() {
		return expectedCloseDateInput;
	}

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

	public WebElement getCreateOpportunityBtn() {
		return createOpportunityBtn;
	}

	public void fillData(WebDriver driver, String nextStep, String oppName, String salesStage, String amount,
			String probability, String buisnessType, String assignedTo, String description, String closeDate) {

		nextStepInput.sendKeys(nextStep);
		opportunityNameInput.sendKeys(oppName);
		salesStageInput.sendKeys(salesStage);
		amountInput.sendKeys(amount);
		probabilityInput.sendKeys(probability);
		businessTypeInput.sendKeys(buisnessType);
		selectLeadBtn.click();
		switchWindow(driver, "Select");
		childPageSelectOption.click();
		switchWindow(driver, "Ninza");
		assignedToInput.sendKeys(assignedTo);
		descriptionInput.sendKeys(description);
		expectedCloseDateInput.sendKeys(closeDate);
		createOpportunityBtn.click();

	}

}
