package base_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pkg.Cartpage;
import page_pkg.Home_page;
import page_pkg.SwagLogin;

public class BaseClass {
	
	public static WebDriver driver;
	public SwagLogin obj;	
	public Home_page homeobj;
	public Cartpage cartobj;
	
	@BeforeTest
	public void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void objmthd() {
		obj = new SwagLogin(driver);	//can be used in every @Test method in the test class(Swaglogtest)
		homeobj = new Home_page(driver);
		cartobj = new Cartpage(driver);
	}
	
	 @AfterTest
	 public void tearDown() {
		 if (driver !=null) {
			 driver.quit();
		 }
	 }
	 

}
