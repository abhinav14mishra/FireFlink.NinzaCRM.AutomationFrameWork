package practice.TestNG;

import org.testng.annotations.Test;

import ninzaCRM.genericUtilities.BaseClass;

public class DistributedExe extends BaseClass{
	@Test
	public void sampleRun() {
		System.out.println("++++++++++++ 1) => 1st => Abhinav Mishra +++++++++++");
	}
	
	@Test
	public void sampleRun2() {
		System.out.println("++++++++++++ 1) => 2nd => Abhinav Mishra +++++++++++");
	}
	
	@Test
	public void sampleRun3() {
		System.out.println("++++++++++++ 1) => 3rd => Abhinav Mishra +++++++++++");
	}
}
