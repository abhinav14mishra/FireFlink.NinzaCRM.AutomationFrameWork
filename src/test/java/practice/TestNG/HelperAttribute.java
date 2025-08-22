package practice.TestNG;

import org.testng.annotations.Test;

public class HelperAttribute {
	@Test(priority = 1)
	public void create() {
		System.out.println("Create");
	}

	@Test(invocationCount = 2, priority = -2,dependsOnMethods = "create")
	public void modify() {
		System.out.println("Modify");
	}

	@Test(priority = -1)
	public void delete() {
		System.out.println("Delete");
	}

}
