package switchto_method;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class zomato_iframe {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/india");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//input[@placeholder='Phone']")).sendKeys("123456789");
		driver.findElement(By.xpath("//*[name()='svg' and @class='sc-rbbb40-0 fJjczH']")).click();
		
		
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//button[text()='Sign up']")).click();
		driver.findElement(By.xpath("//section[@label='Full Name']/descendant::input")).sendKeys("harini");
		driver.findElement(By.xpath("//section[@label='Email']/descendant::input")).sendKeys("harinioffcl@gmail.com");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//span[text()='Sign in with Google']")).click();
		
		Thread.sleep(2000);
		 String currentId=driver.getWindowHandle();
	     Set<String> allIds=driver.getWindowHandles();
	     
	     for(String win:allIds) {
	    	 if(!win.equals(currentId)) {
	    		 driver.switchTo().window(win);
	    	 }
	     }
	     
	     driver.findElement(By.xpath("//input[@id='identifierId']")).sendKeys("harinioffcl@gmail.com");
	     driver.findElement(By.xpath("//span[text()='Next']")).click();
	     
	     
		
		
		
	}

}
