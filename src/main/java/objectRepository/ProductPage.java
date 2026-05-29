package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[text()='Sauce Labs Bike Light']")
	private WebElement PRODNAME1;
	
	@FindBy(xpath="//div[text()='Sauce Labs Onesie']")
	private WebElement PRODNAME2;
	
	@FindBy(id="add-to-cart")
	private WebElement ADDCARTBTN;
	
	@FindBy(className="shopping_cart_link")
	private WebElement CARTICON;

	public WebElement getPRODNAME1() {
		return PRODNAME1;
	}

	public WebElement getPRODNAME2() {
		return PRODNAME2;
	}

	public WebElement getADDCARTBTN() {
		return ADDCARTBTN;
	}

	public WebElement getCARTICON() {
		return CARTICON;
	}
	
	
}
