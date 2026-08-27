package webdriver_interface_methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigate_method {

	public static void main(String[] args) throws Exception {
		
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chrome.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com");
		Thread.sleep(2000);
		
		//driver.
		

	}

}

