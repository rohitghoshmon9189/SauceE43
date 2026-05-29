package testCases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseTest.BaseClass;
import genericUtility.ExcelFileUtility;
import objectRepository.CartPage;
import objectRepository.ProductPage;

@Listeners(listnerUtility.ListnerImplementation.class) //listenr used on 23-05
public class AddProductToCartBaseExtendingTest extends BaseClass {

	@Test(groups="smoke") //groups added as part of group exe 19-05
	public void toAddProductToCartTest() throws Throwable {
		ExcelFileUtility eutil = new ExcelFileUtility();
		
		String prodName = eutil.toReadDataFromExcelFile("Products", 1, 2);
		
		ProductPage pp = new ProductPage(driver);
		pp.getPRODNAME1().click();
		pp.getADDCARTBTN().click();
		//pp.getCARTICON().click(); //commentiing this line to get error to capture ss on 23-05
		
		pp.getCARTICON().click(); //normal use
		
		CartPage cp = new CartPage(driver);
		String prod = cp.getINVENTITEM().getText();
		/*
		if(prod.equals(prodName)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		*/
		//commenting abv lines as using assertion on 21-05
		
		Assert.assertEquals(prod, prodName);
		
	}
	
}
