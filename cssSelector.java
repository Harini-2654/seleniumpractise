package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/nget/train-search");
		
		driver.findElement(By.xpath("//button[text()='English']")).click();
		driver.findElement(By.cssSelector("[class=\'ng-tns-c68-7 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']")).sendKeys("chennai");
		
		driver.findElement(By.cssSelector("[aria-controls=\'pr_id_2_list\']")).sendKeys("bengaluru");
		
	}

}

 
