package Basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public   class afterMethod{
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("BeforeSuite");
	}
	
	@BeforeSuite
	public void beforeTest() {
		System.out.println("BeforeTest");
	}
	
	@BeforeSuite
	public void beforeClass() {
		System.out.println("BeforeClass");
	}
	
	@BeforeSuite
	public void beforeMethod() {
		System.out.println("BeforeMethod");
	}
	
	@Test
	public void main1() {
		System.out.println("main");
	}
	
	@AfterClass
	public void afterMethod() {
		System.out.println("AfterMethod");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("AfterClass");
	}
	
	@AfterTest
	
	public void afterTest() {
		System.out.println("AfterTest");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("AfterSuite");
	}

}
