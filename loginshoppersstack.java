package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginshoppersstack {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com");
		Thread.sleep(20000);
		
		driver.findElement(By.xpath("//button[@name='loginBtn']")).click();
		driver.findElement(By.xpath("//input[@name='Email']")).sendKeys("csbs259015@saranathan.ac.in");
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Csbs@259015");
		
		driver.findElement(By.xpath("//button[@name='Login']")).click();
	}

}
