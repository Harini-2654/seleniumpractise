package webdriver_interface_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class getTitlemethod {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com");
		
		//fetch  the title
		String Title=driver.getTitle();
		System.out.println("Title: "+Title);

	}

}
