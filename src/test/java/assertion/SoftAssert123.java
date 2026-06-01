package assertion;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert123 {
	@Test
	public void demo() throws InterruptedException {
		String expectedTitle = "Facebook - log in or sign up";
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		String actualTitle = driver.getTitle();
		
		SoftAssert soft = new SoftAssert();
		
		soft.assertEquals(actualTitle, expectedTitle);
		
		System.out.println("step1");
		System.out.println("step2");
		
		soft.assertAll();
		
		driver.quit();
	}
}
