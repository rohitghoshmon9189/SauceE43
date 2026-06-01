package testCases;

import org.testng.annotations.Test;

import baseTest.BaseClass;
import genericUtility.ExcelFileUtility;
import objectRepository.CartPage;
import objectRepository.ProductPage;

public class AddLowestPriceProductToCartBaseExtendingTest extends BaseClass{
	
	@Test(groups="regression")
	public void toAddLowestPriceProductToCartTest() throws Throwable {
		ExcelFileUtility eutil = new ExcelFileUtility();
		String prodname1 = eutil.toReadDataFromExcelFile("Products", 4, 3);
		
		ProductPage pp = new ProductPage(driver);
		pp.getPRODNAME1().click();
		pp.getADDCARTBTN().click();
		pp.getCARTICON().click();
		
		CartPage cp = new CartPage(driver);
		String prod = cp.getINVENTITEM().getText();
		if(prod.equals(prodname1)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	
}
