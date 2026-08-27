package alerts;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class hidden_part {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Login or Signup']")).click();
		driver.findElement(By.id("shwlogn")).click();
		driver.findElement(By.id("txtEmail")).sendKeys("3456721781");
		driver.findElement(By.id("shwotp")).click();
		
	}

}
