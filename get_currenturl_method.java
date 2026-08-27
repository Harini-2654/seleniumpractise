package webdriver_interface_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class get_currenturl_method {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com");
		
		//fetch  the URL
		String url=driver.getCurrentUrl();
		System.out.println("URL: "+url);

	}

}
