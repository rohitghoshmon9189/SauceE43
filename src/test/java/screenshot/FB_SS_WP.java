package screenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

public class FB_SS_WP {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		//Step1: Typecasting the driver instance to TakesScreenshot interface type
		TakesScreenshot ts = (TakesScreenshot) driver;
		//Step 2: Take screenshot and store in a temporary location
		File src = ts.getScreenshotAs(OutputType.FILE);
		//Step 3: Create a permanent location
		// File dest = new File("./folder_name/file_name.extension");
		File dest = new File("./screenshot/webpage.png");
		//Step 4: copy screenshot from temporary location to permanent location
		FileHandler.copy(src,dest);
	}
}
