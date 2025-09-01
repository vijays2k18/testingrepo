package Test.Recall;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {

	@AfterTest
	public void day2()
	{
		System.out.println("After Test");
	}
	
	@BeforeTest
	public void afterTest() {
		System.out.println("BeforeTest");
	}
}
