package locators;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class xpath_by_index {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@name='Gender'])[1]")).click();
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("nikil");
		driver.findElement(By.xpath("(//input[@type='text'])[4]")).sendKeys("c");
		driver.findElement(By.xpath("(//input[@type='text'])[5]")).sendKeys("nikil@gmail.com");

		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("nikil.c");
		

		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("nikil.c");
		
		

	}

}
