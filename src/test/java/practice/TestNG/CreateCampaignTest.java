package practice.TestNG;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ninzaCRM.ObjectRepository.CampaignsPage;
import ninzaCRM.ObjectRepository.CreateCampaignsPage;
import ninzaCRM.ObjectRepository.DashboardPage;
import ninzaCRM.genericUtilities.BaseClass;


@Listeners(ninzaCRM.genericUtilities.ListenersImplementation.class)
public class CreateCampaignTest extends BaseClass {

	@Test
	public void createCampaignTest() throws IOException {
		DashboardPage dP = new DashboardPage(driver);
		dP.getCampaignsLink().click();
		Reporter.log("Campaigns Link Clicked",true);

		CampaignsPage cP = new CampaignsPage(driver);
		cP.createCampaign();
		Reporter.log("Create Campaigns Link Clicked",true);

		String date = fU.readDataFromExcelFile("TestCase", 16, 2);
		String name = fU.readDataFromExcelFile("TestCase", 16, 3);
		String targetaudience = fU.readDataFromExcelFile("TestCase", 16, 4);
		String status = fU.readDataFromExcelFile("TestCase", 16, 5);
		String description = fU.readDataFromExcelFile("TestCase", 16, 6);
		String targetSize = fU.readDataFromExcelFile("TestCase", 16, 7);
		CreateCampaignsPage cCP = new CreateCampaignsPage(driver);
		cCP.fillData(date, name, targetaudience, status, description, targetSize);
	}

}
