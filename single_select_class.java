package selectclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class single_select_class {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
		Thread.sleep(2000);
		
		//find the dropdown
		
		WebElement dropdown=driver.findElement(By.name("country"));
		
		//create an object of the select class by passing the dropdown in constructor
		
		Select select=new Select(dropdown);
		
		//Select 20th option
		
		select.selectByIndex(19);
		Thread.sleep(2000);
		
		//select india by its value
		
		select.selectByValue("IN");
		Thread.sleep(2000); 
		
		//select pakisthan
		
		select.selectByVisibleText("Pakistan");
		Thread.sleep(2000);
		
		//select russia by partial text
		
		select.selectByContainsVisibleText("Rus");
		
		
		 
		
		

	}

}
