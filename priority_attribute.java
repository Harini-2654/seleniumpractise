package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class priority_attribute {

	@Test(priority=1)
	public void register() {
		Reporter.log("pass -> user registered successfully..",true);
		
	}
	@Test(priority=2)
		public void logintest() {
		Reporter.log("pass -> user logged in successfully..",true);
		}
	
	@Test(priority=3)
	public void shoppingtest() {
	Reporter.log("pass -> order placed  successfully..",true);
	}
	
	@Test(priority=4)
	public void logouttest() {
	Reporter.log("pass -> user logged out  successfully..",true);
	}
}
