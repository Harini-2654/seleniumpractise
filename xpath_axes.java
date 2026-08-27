package locators;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class xpath_axes {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Register']/ancestor::div[@class='header-links']/descendant::a[@class='ico-login']"));
	//	driver.findElement(By.xpath("//a[@class='ico-register']/ancestor::li/following-sibling::li[1]/descendant::a"));
	}

}
