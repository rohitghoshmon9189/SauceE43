package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	public CartPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="react-burger-menu-btn")
	private WebElement BURGERICON;
	
	@FindBy(linkText="Logout")
	private WebElement LOGOUT;
	
	@FindBy(id="checkout")
	private WebElement CHECKOUT;
	
	@FindBy(id="continue-shopping")
	private WebElement CONTINUEBTN;

	public WebElement getBURGERICON() {
		return BURGERICON;
	}

	public WebElement getLOGOUT() {
		return LOGOUT;
	}

	public WebElement getCHECKOUT() {
		return CHECKOUT;
	}

	public WebElement getCONTINUEBTN() {
		return CONTINUEBTN;
	}
	
	@FindBy(className="inventory_item_name")
	private WebElement INVENTITEM;

	public WebElement getINVENTITEM() {
		return INVENTITEM;
	}

	
}
