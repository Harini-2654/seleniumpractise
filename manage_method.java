package webdriver_interface_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class manage_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com");
		Thread.sleep(2000);
		
		//Maximize the browser window
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//full screen the browser window
		driver.manage().window().fullscreen();
		
		

	}

}
