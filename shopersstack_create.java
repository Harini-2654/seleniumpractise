package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class shopersstack_create {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com");
		Thread.sleep(20000);
		
		driver.findElement(By.xpath("//button[@name='loginBtn']")).click();
		
		driver.findElement(By.xpath("//button[@name='Create Account']")).click();
		
		driver.findElement(By.xpath("//input[@name='First Name']")).sendKeys("harini");
		driver.findElement(By.xpath("//input[@name='Last Name']")).sendKeys("bala");
		
		driver.findElement(By.xpath("//input[@name='Female']")).click();
		
		driver.findElement(By.xpath("//input[@name='Phone Number']")).sendKeys("3456789021");
		
		
		driver.findElement(By.xpath("//input[@name='Email Address']")).sendKeys("csbs259015@saranathan.ac.in");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Csbs@259015");
		
		driver.findElement(By.xpath("//input[@name='Confirm Password']")).sendKeys("Csbs@259015");
		
		
		driver.findElement(By.xpath("//input[@name='Terms and Conditions']")).click();
		driver.findElement(By.xpath("//button[@name='btnDisabled']")).click();
		
		
		
		
		
		

	}

}
