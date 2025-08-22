package practice.TestNG;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ninzaCRM.genericUtilities.BaseClass;
import ninzaCRM.genericUtilities.ListenersImplementation;

@Listeners(ListenersImplementation.class)

public class GroupsParticularMethod extends BaseClass {

	
	@Test
	public void sampleRun() {
		System.out.println("++++++++++++ 1st => Abhinav Mishra +++++++++++");
	}

	@Test
	public void sampleRun2() {
		System.out.println("++++++++++++ 2nd => Abhinav Mishra +++++++++++");
	}

	@Test
	public void sampleRun3() {
		System.out.println("++++++++++++ 3rd => Abhinav Mishra +++++++++++");
	}
}
