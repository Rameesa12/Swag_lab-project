package page_pkg;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Home_page {
	
	//home page title verification
		//handle drop down --name
		//add to cart

	 WebDriver driver;

	    @FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement swagdrop;
	    
	    @FindBy(xpath="//*[@id=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]")WebElement swagaddcart;
	    
	    @FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement swagcart;
	 

	    public Home_page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver,this);
	    }

	    public String swagtitleverifn() {
	    	return driver.getTitle();
	    }
	    public void dropswag() {
	    	Select droplist=new Select(swagdrop);
	    	droplist.selectByVisibleText("Name (Z to A)");
	    }
	    public void addcart() {
	    	swagaddcart.click();
	    	swagcart.click();
	    }
	
}
	
	


