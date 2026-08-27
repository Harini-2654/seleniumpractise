package switchto_method;


import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
public class practise_1 {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		 driver.findElement(By.xpath("//span[@role='button']")).click();
	     driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	     Thread.sleep(2000);
	     
	     
	     driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]")).click();
	     driver.findElement(By.xpath("(//div[@class='RG5Slk'])[7]")).click();
	     driver.findElement(By.xpath("(//div[@class='RG5Slk'])[20]")).click();
	     driver.findElement(By.xpath("(//div[@class='RG5Slk'])[21]")).click();
	     driver.findElement(By.xpath("(//div[@class='RG5Slk'])[24]")).click();
	     
	     String currentId=driver.getWindowHandle();
	     Set<String> allIds=driver.getWindowHandles();
	     
	     for(String id:allIds) {
	    	 driver.switchTo().window(id);
	    	 if(driver.getTitle().contains("realme")){
	    		 Thread.sleep(2000);
	    		driver.findElement(By.xpath("//div[text()='Buy now']/ancestor::div[@class='_1psv1zeb9 _1psv1ze0 _7dzyg20 _1psv1ze9l _1psv1ze7o _1psv1ze2u _1psv1ze53']/descendant::*[name()='svg']")).click();
	    	 }
	    	 else {
	    		 driver.close();
	    	 }
	     }
	     
	}

}
