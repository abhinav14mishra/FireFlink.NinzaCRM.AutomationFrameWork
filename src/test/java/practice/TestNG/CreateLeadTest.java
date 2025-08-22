package practice.TestNG;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ninzaCRM.ObjectRepository.CreateLeadPage;
import ninzaCRM.ObjectRepository.DashboardPage;
import ninzaCRM.ObjectRepository.LeadsPage;
import ninzaCRM.genericUtilities.BaseClass;
import ninzaCRM.genericUtilities.ListenersImplementation;


@Listeners(ninzaCRM.genericUtilities.ListenersImplementation.class)
public class CreateLeadTest extends BaseClass{

	@Test
	public void createLeadTest() throws IOException {
		

		DashboardPage dP = new DashboardPage(driver);
		dP.getLeadsLink().click();

		LeadsPage lSP = new LeadsPage(driver);
		lSP.createLead();

		CreateLeadPage cLP = new CreateLeadPage(driver);
	
		List<String> data = fU.readDataFromExcelFile("TestCase", 20, 0, 18);// 0-18
		cLP.fillData(driver, data.get(1), data.get(2), data.get(3), data.get(4), data.get(5), data.get(6), data.get(7),
				data.get(8), data.get(9), data.get(10), data.get(11), data.get(12), data.get(13), data.get(14),
				data.get(15), data.get(16), data.get(17), data.get(18));
	}
}
