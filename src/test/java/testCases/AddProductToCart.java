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

import genericUtility.ExcelFileUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverFileUtility;
import objectRepository.CartPage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

public class AddProductToCart {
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
		
		//performing ddt on 04-06-2026
		/*
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		Properties prop = new Properties();
		prop.load(fis);*/ //commented lines performed utility on 08-05
		
		PropertiesFileUtility prUtil = new PropertiesFileUtility();
		ExcelFileUtility exUtil = new ExcelFileUtility();
		WebDriverFileUtility wbUtil = new WebDriverFileUtility();
		
		//String BROWSER = prop.getProperty("Browser");  //performing util on 08-05
		String BROWSER = prUtil.toReadDataFromPropertiesFile("Browser"); //to needed in front of filename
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
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //performed util on 08-05
		wbUtil.waitForPageToLoad(driver);
		
		//String URL = prop.getProperty("Url"); //performing util on 08-05
		String URL = prUtil.toReadDataFromPropertiesFile("Url");
		driver.get(URL);
		
		//String USERNAME = prop.getProperty("Username"); //performing util on 08-05
		String USERNAME = prUtil.toReadDataFromPropertiesFile("Username");
		//String PASSWORD = prop.getProperty("Password"); //performing util on 08-05
		String PASSWORD = prUtil.toReadDataFromPropertiesFile("Password");
		
		//login
		/*
		driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		*/ // commented lines as performing pom class obj repo on 11-05
		
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);	
		lp.getPWD().sendKeys(PASSWORD);	
		lp.getLOGINBTN().click();
		
		/*
		FileInputStream fis1 = new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Products");
		Row r = sh.getRow(1);
		String prodName = r.getCell(2).getStringCellValue();*/ //performing ddt on 08-05
		
		String prodName = exUtil.toReadDataFromExcelFile("Products", 1, 2);
		
		//navigate to cart
		//driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']")).click();
		//using excel data on prev line in next line on 05-05
		
		/*
		driver.findElement(By.xpath("//div[text()='"+prodName+"']")).click();
		driver.findElement(By.id("add-to-cart")).click();
		
		driver.findElement(By.id("shopping_cart_container")).click();
		*/ // commented lines as performing pom class obj repo on 11-05
		
		ProductPage pp = new ProductPage(driver);
		pp.getPRODNAME1().click();
		pp.getADDCARTBTN().click();
		pp.getCARTICON().click();
		
		//validation
		/*
		String prod = driver.findElement(By.className("inventory_item_name")).getText();
		*/ // commented lines as performing pom class obj repo on 11-05
		CartPage cp = new CartPage(driver);
		String prod = cp.getINVENTITEM().getText();
		
		//if(prod.equals("Sauce Labs Bike Light")) {
		if(prod.equals(prodName)) { //writing for excel file on 05-05
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
		//logout
		//driver.findElement(By.xpath("//button[@name='continue-shopping']")).click();
		//driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
		//driver.findElement(By.xpath("//a[@id='logout_sidebar_link']")).click();
		
		/*
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.linkText("Logout")).click();
		*/ // commented lines as performing pom class obj repo on 11-05
		
		cp.getBURGERICON().click();
		cp.getLOGOUT().click();
		
		driver.quit();
	}
}
