package test_pkg;

import org.testng.annotations.Test;

import base_pkg.BaseClass;
//import page_pkg.SwagLogin;

public class SwagLogTest extends BaseClass {
	
		
	@Test (priority = 1)
	public void loginValidation() {
		obj.login("standard_user", "secret_sauce");		
	}
	
	@Test (priority = 2)
	public void logincheck() {
		
		String expurl = "https://www.saucedemo.com/";	//login page url 
		String acturl = obj.urlValidation();
		
		if (expurl.equals(acturl))
		{
			System.out.println("Login failed");
		}
		else {
			System.out.println("login successful");
		}
	}
	
}
