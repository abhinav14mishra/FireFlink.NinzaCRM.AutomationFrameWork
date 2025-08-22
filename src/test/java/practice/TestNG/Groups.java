package practice.TestNG;

import java.io.IOException;
import java.util.List;

import org.testng.annotations.Test;

import ninzaCRM.ObjectRepository.ContactsPage;
import ninzaCRM.ObjectRepository.CreateContactPage;
import ninzaCRM.ObjectRepository.DashboardPage;
import ninzaCRM.genericUtilities.BaseClass;

public class Groups extends BaseClass {
	@Test(groups = "SmokeSuite")
	public void createContact() throws IOException, InterruptedException {
		DashboardPage dP = new DashboardPage(driver);
		dP.getContactsLink().click();
		ContactsPage cP = new ContactsPage(driver);
		cP.getCreateContactBtn().click();
		;
		CreateContactPage cCP = new CreateContactPage(driver);

		List<String> data = fU.readDataFromExcelFile("TestCase", 23, 0, 7);// 0-18
		cCP.fillData(driver, data.get(1), data.get(2), data.get(3), data.get(4), data.get(5), data.get(6), data.get(7));

	}

	@Test
	public void sampleRun() {
		System.out.println("++++++++++++Abhinav Mishra+++++++++++");
	}
	
	@Test
	public void sampleRun2() {
		System.out.println("++++++++++++Abhinav Mishra+++++++++++");
	}
}
