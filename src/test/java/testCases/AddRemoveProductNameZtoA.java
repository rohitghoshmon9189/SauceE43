package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class AddRemoveProductNameZtoA {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		
		//login
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		//filter item
		WebElement lbx = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
		lbx.click();
		Thread.sleep(2000);
		Select sl = new Select(lbx);
		sl.selectByVisibleText("Name (Z to A)");
		Thread.sleep(4000);
				
		//add to cart
		driver.findElement(By.xpath("//div[text()='Test.allTheThings() T-Shirt (Red)']")).click();
		driver.findElement(By.id("add-to-cart")).click();
				
		//navigate to cart
		driver.findElement(By.id("shopping_cart_container")).click();
		
		//remove from cart
		driver.findElement(By.xpath("//button[text()='Remove']")).click();
		
		//back to home page
		driver.findElement(By.xpath("//button[@name='continue-shopping']")).click();
		
		//logout
		driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
		driver.findElement(By.xpath("//a[@id='logout_sidebar_link']")).click();
		driver.close();
	}
}
