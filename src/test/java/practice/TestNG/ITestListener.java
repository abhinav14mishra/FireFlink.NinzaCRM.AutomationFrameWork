package practice.TestNG;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ninzaCRM.ObjectRepository.CampaignsPage;
import ninzaCRM.ObjectRepository.CreateCampaignsPage;
import ninzaCRM.ObjectRepository.DashboardPage;
import ninzaCRM.genericUtilities.BaseClass;
import ninzaCRM.genericUtilities.ListenersImplementation;

@Listeners(ListenersImplementation.class)

public class ITestListener extends BaseClass {

	@Test
	public void createCampaignTest() throws IOException {
		DashboardPage dP = new DashboardPage(driver);
		dP.getCampaignsLink().click();

		CampaignsPage cP = new CampaignsPage(driver);
		cP.createCampaign();

		String date = fU.readDataFromExcelFile("TestCase", 16, 2);
		String name = fU.readDataFromExcelFile("TestCase", 16, 3);
		String targetaudience = fU.readDataFromExcelFile("TestCase", 16, 4);
		String status = fU.readDataFromExcelFile("TestCase", 16, 5);
		String description = fU.readDataFromExcelFile("TestCase", 16, 6);
		Assert.fail();
		String targetSize = fU.readDataFromExcelFile("TestCase", 16, 7);
		CreateCampaignsPage cCP = new CreateCampaignsPage(driver);
		cCP.fillData(date, name, targetaudience, status, description, targetSize);
	}
}
