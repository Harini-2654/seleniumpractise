package webdriver_interface_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class getPagesource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com");
		
		
		//fetch the html source code/ html document / DOM (document object model)
		String pagesource=driver.getPageSource();
		System.out.println(pagesource);
	}

}
