package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")
	private WebElement UN;
	
	@FindBy(id="password")
	private WebElement PWD;
	
	public WebElement getUN() {
		return UN;
	}

	public WebElement getPWD() {
		return PWD;
	}

	public WebElement getLOGINBTN() {
		return LOGINBTN;
	}

	@FindBy(id="login-button")
	private WebElement LOGINBTN;
	
	
	
	
}
