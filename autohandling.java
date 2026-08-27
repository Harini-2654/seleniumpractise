package locators;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;
public class autohandling {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		
		driver.findElement(By.id("APjFqb")).sendKeys("chennai");
		Thread.sleep(2000);
		
		List<WebElement> allSuggestions=driver.findElements(By.xpath("//div[@class='wM6W7d']"));
		System.out.println(allSuggestions.size());
		Thread.sleep(2000);
		
		for(int i=0;i<allSuggestions.size();i++) {
			String text=allSuggestions.get(i).getText();
			System.out.println(text);
		}
		Thread.sleep(2000);
		
		//click on 5th suggestion
		//--->  allSuggestions.get(4).click();
		
		//click on a specific suggestion
		
		for(WebElement suggestion: allSuggestions) {
			if(suggestion.getText().equals("Chennai Super Kings")){
				suggestion.click();
				break;
			}
		}
		

	}

}
