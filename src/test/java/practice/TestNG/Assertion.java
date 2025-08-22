package practice.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion {

	@Test
	public void hardAssert() {
		System.out.println("Step 1");
		System.out.println("Step 2");

		Assert.assertEquals(1, 1); // Match

		System.out.println("Step 3");
		System.out.println("Step 4");

		Assert.assertEquals("a", 1); // Not Match

		System.out.println("Step 5");
	}

	@Test
	public void softAssert() {

		SoftAssert sa = new SoftAssert();
		System.out.println("Step 1");
		System.out.println("Step 2");

		sa.assertEquals(1, 1); // Match

		System.out.println("Step 3");
		System.out.println("Step 4");

		sa.assertEquals("a", 1);// Not Match

		System.out.println("Step 5");
		sa.assertAll(); // Logs all the Assertion Error
	}

}
