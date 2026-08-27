package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xapth_by_text {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("ram@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ram@123");
		
		driver.findElement(By.xpath("//span[text()='Forgotten password?']")).click();
		
		driver.findElement(By.xpath("//div[text()='தமிழ்']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='हिन्दी']")).click();
		
	}

}
