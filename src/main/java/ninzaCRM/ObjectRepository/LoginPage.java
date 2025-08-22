package ninzaCRM.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	// Rule 2 : Identify webElements using @FindBy, @FindAll, @FindBys

	// @FindBy : Identify single/multiple element using single locator

	@FindBy(id = "username")
	private WebElement userNameTF;

	@FindBy(id = "inputPassword")
	private WebElement passwordTF;

	@FindBy(xpath = "//button[contains(.,'Sign')]")
	private WebElement signInBtn;

	// Rule 3 : Create a constructor and initialize

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Rule 4 : Create getter method to access the Web Element created

	public WebElement getUserNameTF() {
		return userNameTF;
	}

	public WebElement getPasswordTF() {
		return passwordTF;
	}

	public WebElement getSignInBtn() {
		return signInBtn;
	}

	/**
	 * This method will perform the login operation
	 * 
	 * @param USERNAME
	 * @param PASSWORD
	 */

	public void loginToApp(String USERNAME, String PASSWORD) {
		getUserNameTF().sendKeys(USERNAME);
		getPasswordTF().sendKeys(PASSWORD);
		getSignInBtn().click();
	}

}
