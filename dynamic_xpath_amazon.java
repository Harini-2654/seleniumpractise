package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamic_xpath_amazon {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver= new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("bag",Keys.ENTER);
		
		WebElement name=driver.findElement(By.xpath("//span[text()='Wesley Zeus Usb charging Travel Laptop Backpack with 15.6 inch Laptop Compartment business/Office/School/college/Travel/Gifting Bag for men and women (Black)']"));
		System.out.println("name"+ name.getText());
		
		WebElement mrp=driver.findElement(By.xpath("//span[text()='₹1,999']"));
		System.out.println("mrp"+mrp.getText());
		
		
		WebElement price=driver.findElement(By.xpath("//span[text()='Wesley Zeus Usb charging Travel Laptop Backpack with 15.6 inch Laptop Compartment business/Office/School/college/Travel/Gifting Bag for men and women (Black)']/../../../../../../../../../..//span[text( )='525']"));
		System.out.println(price.getText());
		
		
		

	}

}
