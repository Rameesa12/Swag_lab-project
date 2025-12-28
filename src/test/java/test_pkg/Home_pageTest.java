package test_pkg;

import org.testng.annotations.Test;

import base_pkg.BaseClass;

public class Home_pageTest extends BaseClass{
	
	//extend base class
	//@Test priority 1 - method for title verification 
	//@Test priority 2 - method for drop down handling
	//@Test priority 3 - method for add to cart

	@Test(priority=1)
    public void swag() {
        String expcttitle = "Swag Labs";
        String actualtitle = homeobj.swagtitleverifn();  
        if (expcttitle.equals(actualtitle)) {
            System.out.println("title correct");
        } else {
            System.out.println("title not correct");
        }
    }
    
    @Test(priority=2)
    public void dropswag() {
        homeobj.dropswag();  
    }
    
    @Test(priority=3)
    public void cart() {
        homeobj.addcart();  
    }

}
