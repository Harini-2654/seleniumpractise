package locators;

import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practise_watch {

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");

        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//span[@role='button']")).click();
        driver.findElement(By.name("q")).sendKeys("watch",Keys.ENTER);
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("(//div[@class='p0C73x'])[1]")).click();
        
        Thread.sleep(2000);
        
        String curr=driver.getWindowHandle();
        Set <String> allwindow=driver.getWindowHandles();
        
        allwindow.remove(curr);
        
        
        
       for(String windowhandle:allwindow) {
        	driver.switchTo().window(windowhandle);
        	System.out.println(driver.getTitle());
        	Thread.sleep(2000);
        	
        	driver.findElement(By.xpath("//h1[@class='v1zwn21l v1zwn26 _1psv1zeb9 _1psv1ze0']/ancestor::div[@class='CTTtEa']/descendant::div[@class='css-146c3p1 r-dnmrzs r-1udh08x r-1udbk01 r-3s2u2q r-1iln25a' and text()='Add to cart']")).click();
        	Thread.sleep(2000);
        	
        	driver.findElement(By.xpath("//span[text()='Cart']")).click();
        	Thread.sleep(2000);
        	
        }
       
      //Thread.sleep(2000);
        
     WebElement price=driver.findElement(By.xpath("//div[contains(@class,'css-146c3p1 r-dnmrzs')]/ancestor::div[@class='css-g5y9jx']/descendant::div[@dir='auto' and @class='css-146c3p1 r-op4f77 r-1rsjblm r-9iso6']"));
     String actualprice=price.getText();
     System.out.println("Price for 1 item : " + actualprice);
        
  // Remove ₹ and commas
  		actualprice = actualprice.replace("₹", "").replace(",", "").trim();
        

  	// Convert to integer

	int price1 = Integer.parseInt(actualprice);
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//div[contains(@class,'css-146c3p1 r-dnmrzs')]/ancestor::div[@class='css-g5y9jx r-18u37iz r-1xpp3t0 r-1wzrnnt r-136ojw6']/descendant::div[@class='css-g5y9jx r-1m9ckf1 r-3da1kt r-73fqs1 r-1jg9483']")).click();
	driver.findElement(By.xpath("//div[contains(@class,'css-g5y9jx r-1p0dtai')]/descendant::div[contains(@class,'css-146c3p1')[2]]")).click();
	}
}


