package alerts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class file_upload_popup {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/upload");
		Thread.sleep(2000);
		
		//find choose file webelement
		
		WebElement element=driver.findElement(By.id("file-upload"));
		
		//call sendKeys(),by passing the path of file-> INVALIDARGUMENTEXCEPTION
		
		
		
		

	}

}
