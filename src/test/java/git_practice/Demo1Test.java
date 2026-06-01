package git_practice;

import org.testng.annotations.Test;

public class Demo1Test {
		@Test(groups="regression")
		public void placeTest() {
			System.out.println("Bangalore");
		}
		
		@Test(groups="regression")
		public void companyTest() {
			System.out.println("IBM");
		}
}
