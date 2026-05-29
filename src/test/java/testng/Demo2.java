package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2 {
	
	@Test
	public void Amazon() {
		Reporter.log("Amazon", true);
	}
	
	@Test
	public void Baskin() {
		Reporter.log("Baskin", true);
	}
	
	@Test
	public void Bigbasket() {
		Reporter.log("Bigbasket", true);
	}
	
	@Test
	public void Cricbuzz() {
		Reporter.log("Cricbuzz", true);
	}
	
}
