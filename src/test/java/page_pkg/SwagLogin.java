package page_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLogin {
	
	WebDriver driver;
	
	@FindBy (xpath="//*[@id=\"user-name\"]")WebElement username;
	@FindBy (xpath="//*[@id=\"password\"]")WebElement password;
	@FindBy (xpath="//*[@id=\"login-button\"]")WebElement loginbtn;
	
	public SwagLogin(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login(String un,String pass) {
		
		username.sendKeys(un);
		password.sendKeys(pass);
		loginbtn.click();
	}
	
	public String urlValidation() {
		
		return (driver.getCurrentUrl());
	}
	

}
