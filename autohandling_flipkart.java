package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;
public class autohandling_flipkart {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.name("q")).sendKeys("mobile");
		Thread.sleep(2000);
		
		List<WebElement> sugg=driver.findElements(By.xpath("//li[@class='Swx5kP']"));
		System.out.println(sugg.size());
		Thread.sleep(2000);
		
		
		for(WebElement sugges:sugg) {
			System.out.println(sugges.getText());
			
			if(sugges.getText().equals("mobile under 20000rs")) {
				sugges.click();
				break;
			}
		}
		
		List<WebElement> name=driver.findElements(By.xpath("//div[contains(@class,'RG5Slk')]"));
		
		List<WebElement> price=driver.findElements(By.xpath("//div[@class='QSCKDh dLgFEE']/../../../../../../../../../..//div[@class='hZ3P6w DeU9vF']"));
		
		Thread.sleep(2000);

        for (int i = 0; i < Math.min(name.size(), price.size()); i++) {

            System.out.println(name.get(i).getText() + " ---> " + price.get(i).getText());
        }

        driver.quit();
		
		
		
	
		
		
		
		
	

	}

}
