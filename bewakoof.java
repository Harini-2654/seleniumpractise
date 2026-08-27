package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class bewakoof {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		WebDriver driver=  new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bewakoof.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//button[text()='women']")).click();
		driver.findElement(By.xpath("//input[@class='header_search_field_input__R0r_M']")).sendKeys("women shirt",Keys.ENTER);
		
		WebElement name=driver.findElement(By.xpath(""));
		System.out.println("name"+name.getText());
		
		
		
	}

}
