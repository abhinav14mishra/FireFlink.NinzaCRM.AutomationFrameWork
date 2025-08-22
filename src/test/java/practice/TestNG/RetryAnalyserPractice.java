package practice.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryAnalyserPractice {

	@Test(retryAnalyzer = ninzaCRM.genericUtilities.RetryAnalyzerImplementation.class)
	public void sample() {
		Assert.fail();
		System.out.println("Demo");
	}

}
