package locators;

import java .util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class practise_autohandling_suggestions {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");

        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//span[@role='button']")).click();
        driver.findElement(By.name("q")).sendKeys("women kurti",Keys.ENTER);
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
        	driver.findElement(By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _1o6mltljl _1o6mltleo _1o6mltl4u _1o6mltl9r _7dzyg24u'])[1]")).click();
        	//driver.findElement(By.xpath("//div[text()='Continue']")).click();
        	driver.findElement(By.xpath("//h1[contains(@class,'v1zwn21l v1zwn26 _1psv1zeb9 _1psv1ze0')]/ancestor::div[@class='CTTtEa']/descendant::div[@class='css-146c3p1 r-dnmrzs r-1udh08x r-1udbk01 r-3s2u2q r-1iln25a' and text()='Add to cart']")).click();
        	driver.findElement(By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _1o6mltljl _1o6mltleo _1o6mltl4u _1o6mltl9r _7dzyg24u'])[1]")).click();
        	//driver.findElement(By.xpath("//div[text()='Continue']")).click();
        	driver.findElement(By.xpath("//img[@class='gNunGE']")).click();
        	
        	
        }
       
       
        
     //  driver.findElement(By.xpath("//h1[text()='DEEPFAB Floral Print Pure Cotton Anarkali Kurta for Women (Multicolor)']"));
        
        
        

	}

}
