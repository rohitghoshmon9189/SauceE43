package testCases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AddLowestPriceProductToCart {
	public static void main(String[] args) throws Throwable {
		/*
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		
		//login
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		*/
		
		//trying ddt fw on 04-06-2026
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		String BROWSER = prop.getProperty("Browser"); 
		//System.out.println(BROWSER);
		
		WebDriver driver = null;
		
		if(BROWSER.equals("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(BROWSER.equals("Edge")) {
			driver = new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox")){
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String URL = prop.getProperty("Url");
		driver.get(URL);
		
		String USERNAME = prop.getProperty("Username");
		String PASSWORD = prop.getProperty("Password");
		
		//login
		driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		FileInputStream fis1 = new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Products");
		Row r = sh.getRow(4);
		String prodName = r.getCell(2).getStringCellValue();
		
		//add to cart
		//driver.findElement(By.xpath("//div[text()='Sauce Labs Onesie']")).click();
		//abv line writing in nxt line using excel file
		driver.findElement(By.xpath("//div[text()='"+prodName+"']")).click();
		driver.findElement(By.id("add-to-cart")).click();
		
		//navigate to cart
		driver.findElement(By.id("shopping_cart_container")).click();
		
		//validation
		String prod = driver.findElement(By.className("inventory_item_name")).getText();
				
		//if(prod.equals("Sauce Labs Onesie")) {
		if(prod.equals(prodName)) { //writing abv line due to excel on 05-05
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
		//logout
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.linkText("Logout")).click();
		driver.quit();
	}
}
