package webdriver_interface_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class manage_method2 {

	public static void main(String[] args )throws Exception {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com");
		Thread.sleep(2000);
		
		//fetch the size of browser window
		
		Dimension size=driver.manage().window().getSize();
		System.out.println(size);  //(1051,798)
		
		//change the size of browser window
		driver.manage().window().setSize(new Dimension(900, 600));
		Thread.sleep(2000);	
		
		driver.manage().window().setSize(new Dimension(2000, 1000));

	}

}
