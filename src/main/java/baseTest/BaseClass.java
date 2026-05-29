package baseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import genericUtility.PropertiesFileUtility;
import genericUtility.WebDriverFileUtility;
import objectRepository.CartPage;
import objectRepository.LoginPage;

public class BaseClass {
	
	public WebDriver driver = null;
	public static WebDriver sdriver = null; //listner purpose writtn 23-05
	public PropertiesFileUtility prUtil = new PropertiesFileUtility();
	
	@BeforeSuite(groups= {"smoke", "regression"}) //groups added as part of group exe 19-05
	public void beforeSuite() {
		Reporter.log("DB Open", true);
	}
	
	//@Parameters("BROWSER")
	@BeforeClass(groups= {"smoke", "regression"}) //groups added as part of group exe 19-05
	//public void beforeClass(String BROWSER) throws Throwable { //commented this on 21-05 as strbrwsr arg in method used with parameter with suite and not needed normally
	public void beforeClass() throws Throwable {
		
		//String BROWSER = prUtil.toReadDataFromPropertiesFile("Browser"); //commenting this line on 20-05 as used parameters with xml file
		
		//String BROWSER = prUtil.toReadDataFromPropertiesFile("Browser"); //uncommenting the abv line on 21 and commented parameter to use before normally without suite
		//commenting abv line on 27-05 to read from mvn Dkey
		String BROWSER = System.getProperty("Browser"); //for cmd line Dkey
		
		if(BROWSER.equals("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(BROWSER.equals("Edge")) {
			driver = new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox")){
			driver = new FirefoxDriver();
		}
		sdriver = driver; //listener purpose on 23-05
		Reporter.log("Launch Browser", true);
	}
	
	@BeforeMethod(groups= {"smoke", "regression"}) //groups added as part of group exe 19-05
	public void beforeMethod() throws Throwable {
		WebDriverFileUtility wbUtil = new WebDriverFileUtility();
		driver.manage().window().maximize();
		wbUtil.waitForPageToLoad(driver);
		String URL = prUtil.toReadDataFromPropertiesFile("Url");
		driver.get(URL);
		String USERNAME = prUtil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = prUtil.toReadDataFromPropertiesFile("Password");
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);	
		lp.getPWD().sendKeys(PASSWORD);	
		lp.getLOGINBTN().click();
		Reporter.log("Login", true);
	}
	
	@AfterMethod(groups= {"smoke", "regression"}) //groups added as part of group exe 19-05
	public void afterMethod() {
		CartPage cp = new CartPage(driver);
		cp.getBURGERICON().click();
		cp.getLOGOUT().click();
		Reporter.log("Logout", true);
	}
	
	@AfterClass(groups= {"smoke", "regression"}) //groups added as part of group exe 19-05
	public void afterClass() {
		driver.quit();
	}
	
	@AfterSuite(groups= {"smoke", "regression"}) //groups added as part of group exe 19-05
	public void afterSuite() {
		Reporter.log("DB Close", true);
	}
}
