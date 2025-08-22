package ninzaCRM.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ninzaCRM.genericUtilities.WebDriverUtility;

public class CreateProductPage extends WebDriverUtility {

	@FindBy(name = "quantity")
	private WebElement quantityInput;

	@FindBy(name = "productName")
	private WebElement productNameInput;

	@FindBy(name = "price")
	private WebElement priceInput;

	@FindBy(name = "productCategory")
	private WebElement productCategoryInput;

	@FindBy(name = "vendorId")
	private WebElement vendorIdInput;

	@FindBy(xpath = "//button[contains(.,'Add')]")
	private WebElement addProductBtn;

	public CreateProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getQuantityInput() {
		return quantityInput;
	}

	public WebElement getProductNameInput() {
		return productNameInput;
	}

	public WebElement getPriceInput() {
		return priceInput;
	}

	public WebElement getProductCategoryInput() {
		return productCategoryInput;
	}

	public WebElement getVendorIdInput() {
		return vendorIdInput;
	}

	public WebElement getAddProductBtn() {
		return addProductBtn;
	}

	public void fillData(String quantity, String productName, String price, String productCategory, String vendorId) {

		quantityInput.sendKeys(quantity);
		productNameInput.sendKeys(productName);
		priceInput.sendKeys(price);
		handleDropdownByText(productCategoryInput, productCategory);
		handleDropdownByText(vendorIdInput, vendorId);
		addProductBtn.click();

	}

}
