
package ninzaCRM.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SalesOrdersPage {

	@FindBy(xpath = "//b[contains(.,'Sales')]")
	private WebElement salesOrders;

	@FindBy(xpath = "//select[@class='form-control']")
	private WebElement salesOrdersDropdown;

	@FindBy(xpath = "//input[@class='form-control']")
	private WebElement searchInput;

	@FindBy(xpath = "//span[contains(.,'Create')]")
	private WebElement createSalesOrderBtn;

	@FindBy(xpath = "//i[@title='Edit']")
	private WebElement editBtn;

	@FindBy(xpath = "//i[@title='Delete']")
	private WebElement deleteBtn;

	@FindBy(xpath = "//a[@aria-label='Go to first page']")
	private WebElement firstPageBtn;

	@FindBy(xpath = "//a[@aria-label='Go to previous page']")
	private WebElement previousPageBtn;

	@FindBy(xpath = "//a[@aria-label='Go to last page']")
	private WebElement lastPageBtn;

	@FindBy(xpath = "//a[@aria-label='Go to next page']")
	private WebElement nextPageBtn;

	@FindBy(xpath = "//div[@class='Toastify__toast-body']")
	private WebElement jsPopup;

	// Constructor and initialization

	public SalesOrdersPage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	// Getter to access identified Web Element

	public WebElement getSearchInput() {
		return searchInput;
	}

	public WebElement getSalesOrders() {
		return salesOrders;
	}

	public WebElement getSalesOrdersDropdown() {
		return salesOrdersDropdown;
	}

	public WebElement getCreateSalesOrdersBtn() {
		return createSalesOrderBtn;
	}

	public WebElement getEditBtn() {
		return editBtn;
	}

	public WebElement getDeleteBtn() {
		return deleteBtn;
	}

	public WebElement getFirstPageBtn() {
		return firstPageBtn;
	}

	public WebElement getPreviousPageBtn() {
		return previousPageBtn;
	}

	public WebElement getLastPageBtn() {
		return lastPageBtn;
	}

	public WebElement getNextPageBtn() {
		return nextPageBtn;
	}

	public WebElement getJsPopup() {
		return jsPopup;
	}

}
