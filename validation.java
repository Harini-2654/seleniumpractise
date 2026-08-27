package webdriver_interface_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class validation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String Title=driver.getTitle();
		if(Title.equals("Demo Web Shop")) {
			System.out.println("test case pass");
			
		}
		else {
			System.out.println("testcase fail");
		}
		
		driver.navigate().to("https://demowebshop.tricentis.com/register");
		
		if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/register")) {
			System.out.println("test case pass");
			
		}
		else {
			System.out.println("testcase fail");
		}
		
		driver.navigate().to("https://demowebshop.tricentis.com/login");
		
		if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/login")) {
			System.out.println("test case pass");
			
		}
		else {
			System.out.println("testcase fail");
		}
		
		driver.navigate().to("https://demowebshop.tricentis.com/cart");
		
		if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/cart")) {
			System.out.println("test case pass");
			
		}
		else {
			System.out.println("testcase fail");
		}
		
		driver.navigate().to("https://demowebshop.tricentis.com/wishlist");
		
		if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/wishlist")) {
			System.out.println("test case pass");
			
		}
		else {
			System.out.println("testcase fail");
		}
		
		
	}

}
