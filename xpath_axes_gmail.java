package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_axes_gmail {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=  new ChromeDriver();
		driver.get("https://www.gmail.com");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[text()='Next']/ancestor::div[@class='O1Slxf']/descendant::span[text()='Create account']")).click();
		
	}

}
