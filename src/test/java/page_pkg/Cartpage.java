package page_pkg;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
    
    WebDriver driver;
    
  //locate and click checkout button
  	//form submission and click on continue button
  	//locate and click on finish button
  	//create a method for screenshot

   @FindBy(xpath="//*[@id=\"checkout\"]")WebElement swagcheckout;
   @FindBy(xpath="//*[@id=\"first-name\"]")WebElement sfirstname;
   @FindBy(xpath="//*[@id=\"last-name\"]")WebElement slastname;
   @FindBy(xpath="//*[@id=\"postal-code\"]")WebElement spostcode;
   @FindBy(xpath="//*[@id=\"continue\"]")WebElement scontinue;
   @FindBy(xpath="//*[@id=\"finish\"]")WebElement swagfinish;
   @FindBy(xpath="//*[@id=\"checkout_complete_container\"]")WebElement swagscreen;

    
    public Cartpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements( driver,this);
    }

    public void checkoutbutton() {
        swagcheckout.click();
    }

   public void continuebutton(String firstname, String lastname,String postcode) 
   {
	   sfirstname.sendKeys(firstname);
	   slastname.sendKeys(lastname);
	   spostcode.sendKeys(postcode);
	   scontinue.click();
   }
   
   public void swagfinish() {
	   swagfinish.click();
   }
   
   public void swagscreenshot() throws Exception
   {
	   File s1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	   //File s1 = swagscreen.getScreenshotAs(OutputType.FILE);
	   FileHandler.copy(s1,new File("./Swagscreenshot/swag.png"));
	   System.out.println("Screenshot saved successfully");
   }
}
	


