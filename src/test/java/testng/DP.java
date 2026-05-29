package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DP {
	
	@Test(dataProvider="details")
	public void login(String un, String pwd) {
		System.out.println(un + "===" + pwd);
	}
	
	@DataProvider
	public Object[][] details(){
		Object[][] obj = new Object[2][2];
		
		obj[0][0] = "A";
		obj[0][1] = "B";
		obj[1][0] = "C";
		obj[1][1] = "D";
		
		return obj;
	}
	
}
