package test_pkg;

import org.testng.annotations.Test;

import base_pkg.BaseClass;

public class CartpageTest extends BaseClass {
	
	@Test(priority=1)
    public void check() {
    	cartobj.checkoutbutton();
    }
    
    @Test(priority=2)
    public void conti() {
    	cartobj.continuebutton("abcdef","jikd","12345");
    }
    
    @Test(priority=3)
    public void finish() {
    	cartobj.swagfinish();
    }
    
    @Test (priority =4)
    public void shot() throws Exception {
    	cartobj.swagscreenshot();
    }
    

}
