package practice.TestNG;

import org.testng.annotations.Test;

public class ReadRunTimeDataFromMaven {
	@Test
	public void readRuntimeParameter() {

		String browser = System.getProperty("browser");
		String url = System.getProperty("url");
		String username = System.getProperty("username");
		String password = System.getProperty("password");
		System.out.println("===Environment Variable=== : " + browser);
		System.out.println("===Environment Variable=== : " + url);
		System.out.println("===Environment Variable=== : " + username);
		System.out.println("===Environment Variable=== : " + password);
//		mvn -Dtest=ReadRunTimeDataFromMaven test -Dbrowser=edge -Durl=http://49.249.28.218:8098/ -Dusername=admin -Dpassword=admin


	}

}
