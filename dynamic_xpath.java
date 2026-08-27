package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamic_xpath {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver= new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.name("q")).sendKeys("Iphone", Keys.ENTER);
		
		WebElement name=driver.findElement(By.xpath("//div[text()='Apple iphone 17 pro(Sliver, 256GB)']"));
		System.out.println(name.getText());
		
		WebElement price=driver.findElement(By.xpath("//div[text()='Apple iphone 17 pro(Sliver, 256GB)']/../..//div[@class='hZ3P6w DeU9vF']"));
		System.out.println(price.getText());
		
		
		

	}

}
