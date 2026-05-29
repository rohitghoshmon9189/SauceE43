package testng;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DP2 {
	
	@Test(dataProvider="loginDetails")
	public void login(String un, String pwd) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys(un);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
	}
	
	@DataProvider
	public Object[][] loginDetails() throws EncryptedDocumentException, IOException{
	
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Creds1");
		int rowCount = sh.getLastRowNum();
		Object[][] objarr = new Object[rowCount][2];
		for(int i=0;i<rowCount;i++) {
			objarr[i][0] = sh.getRow(i+1).getCell(0).getStringCellValue();
			objarr[i][1] = sh.getRow(i+1).getCell(1).getStringCellValue();
		}
		return objarr;
	}
	
}

