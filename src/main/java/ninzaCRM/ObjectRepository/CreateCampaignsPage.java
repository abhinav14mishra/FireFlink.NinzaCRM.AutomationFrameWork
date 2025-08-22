package ninzaCRM.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignsPage {

	@FindBy(name = "expectedCloseDate")
	private WebElement dateInput;

	@FindBy(name = "campaignName")
	private WebElement campaignNameInput;

	@FindBy(name = "targetAudience")
	private WebElement targetAudienceInput;

	@FindBy(name = "campaignStatus")
	private WebElement campaignStatusInput;

	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement descriptionInput;

	@FindBy(name = "targetSize")
	private WebElement targetSizeInput;

	@FindBy(xpath = "//button[contains(.,'Create')]")
	private WebElement createCampaignButton;

	// Constructor and initialization
	public CreateCampaignsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	public WebElement getDateInput() {
		return dateInput;
	}

	public WebElement getCampaignNameInput() {
		return campaignNameInput;
	}

	public WebElement getTargetAudienceInput() {
		return targetAudienceInput;
	}

	public WebElement getCampaignStatusInput() {
		return campaignStatusInput;
	}

	public WebElement getDescriptionInput() {
		return descriptionInput;
	}

	public WebElement getTargetSizeInput() {
		return targetSizeInput;
	}

	public WebElement getCreateCampaignButton() {
		return createCampaignButton;
	}

	/**
	 * This method is used to provide data for Create Campaign Form
	 * 
	 * @param date
	 * @param name
	 * @param targetAudienece
	 * @param status
	 * @param description
	 * @param targetSize
	 */
	public void fillData(String date, String name, String targetAudienece, String status, String description,
			String targetSize) {
		dateInput.sendKeys(date);
		campaignNameInput.sendKeys(name);
		targetAudienceInput.sendKeys(targetAudienece);
		campaignStatusInput.sendKeys(status);
		descriptionInput.sendKeys(description);
		targetSizeInput.sendKeys(targetSize);
		createCampaignButton.click();
	}
}
