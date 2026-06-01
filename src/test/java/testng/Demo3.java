package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo3 {
	
	@Test
	public void apple() {
		Reporter.log("apple", true);
	}
	
	@Test
	public void Mango() {
		Reporter.log("Mango", true);
	}
	
	@Test
	public void orange() {
		Reporter.log("orange", true);
	}
	
	@Test
	public void Banana() {
		Reporter.log("Banana", true);
	}
	
	@Test
	public void grapes() {
		Reporter.log("grapes", true);
	}
	
}
