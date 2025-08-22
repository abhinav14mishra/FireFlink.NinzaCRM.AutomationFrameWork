package practice.TestNG;

import java.io.IOException;
import org.testng.annotations.Test;
import ninzaCRM.genericUtilities.FileUtility;

public class DataProvider {

	@org.testng.annotations.DataProvider
	public Object[][] getData() throws IOException {
		FileUtility fU = new FileUtility();
		return new Object[][] {
				{ fU.readDataFromExcelFile("Sheet1", 1, 0), fU.readDataFromExcelFile("Sheet1", 1, 1) },
				{ fU.readDataFromExcelFile("Sheet1", 2, 0), fU.readDataFromExcelFile("Sheet1", 2, 1) },
				{ fU.readDataFromExcelFile("Sheet1", 3, 0), fU.readDataFromExcelFile("Sheet1", 3, 1) },
		};
	}

	@Test(dataProvider = "getData")
	public void createUser(String username, String password) {
		System.out.println("Username : " + username + "\nPassword : " + password);
	}
}
