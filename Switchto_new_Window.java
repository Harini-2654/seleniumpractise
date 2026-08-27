package webdriver_interface_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switchto_new_Window {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		System.out.println("Title : "+ driver.getTitle());
		System.out.println("Title : "+ driver.getCurrentUrl());
		
		
		//open a new tab
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.instagram.com/");
		System.out.println("Title : "+ driver.getTitle());
		System.out.println("Title : "+ driver.getCurrentUrl());
		
		//open new window
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.paytm.com/");
		System.out.println("Title : "+ driver.getTitle());
		System.out.println("Title : "+ driver.getCurrentUrl());
		
		//driver.close();  // it will close the current controlled windows i.e paytm
		
		driver.quit(); // it will close all the tab's or windows
		
		
		
		
		
		
		

	}

}
