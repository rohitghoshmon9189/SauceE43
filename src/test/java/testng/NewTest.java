package testng;


import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	
	@Test
	public void TC() {
		Reporter.log("TC executed", true);
	}
	@BeforeMethod
	public void beforeMethod() {
		Reporter.log("Login", true);
	}
	@AfterMethod
	public void afterMethod() {
		Reporter.log("Logout", true);
	}
	@BeforeTest
	public void beforeTest() {
		Reporter.log("Pre Cond", true);
	}
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("Pre Cond", true);
	}
	@AfterTest
	public void afterTest() {
		Reporter.log("Pre Cond", true);
	}
}
