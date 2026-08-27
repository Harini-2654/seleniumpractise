package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class depends_on {
	@Test
	public void register() {
		Reporter.log("pass -> user registered successfully..",true);
		
	}
	@Test(dependsOnMethods = "register")
		public void logintest() {
		Reporter.log("pass -> user logged in successfully..",true);
		}
	
	@Test(dependsOnMethods = "logintest")
	public void shoppingtest() {
	Reporter.log("pass -> order placed  successfully..",true);
	}
	
	@Test(dependsOnMethods = {"register","logintest","shoppingtest"})
	public void logouttest() {
	Reporter.log("pass -> user logged out  successfully..",true);
	}
	
	}

