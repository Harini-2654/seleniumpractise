package switchto_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class caratlane {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.caratlane.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//p[text()='Rings ']")).click();
		driver.findElement(By.xpath("//div[@class='css-11k35qk ekxtb8g4']/descendant::img[@alt='Line of Hearts Diamond Band' and @title='Line of Hearts Diamond Band']")).click();  
	}

}
