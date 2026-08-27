package actions;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class draganddrop {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/harin/Downloads/DragandDrop.html");
		
		Thread.sleep(2000);
		
	/*	WebElement drag=driver.findElement(By.id("cap-1"));
		WebElement drop=driver.findElement(By.id("cc-1"));
		
		WebElement drag1=driver.findElement(By.id("cap-2"));
		WebElement drop1=driver.findElement(By.id("cc-2"));
		
		WebElement drag2=driver.findElement(By.id("cap-3"));
		WebElement drop2=driver.findElement(By.id("cc-3"));
		
		WebElement drag3=driver.findElement(By.id("cap-4"));
		WebElement drop3=driver.findElement(By.id("cc-4"));
		
		WebElement drag4=driver.findElement(By.id("cap-5"));
		WebElement drop4=driver.findElement(By.id("cc-5"));
		
		WebElement drag5=driver.findElement(By.id("cap-6"));
		WebElement drop5=driver.findElement(By.id("cc-6"));
		
		Actions action=new Actions(driver);
		action.dragAndDrop(drag, drop).perform();
		
		Thread.sleep(1000);
		action.dragAndDrop(drag1, drop1).perform();
		
		Thread.sleep(1000);
		action.dragAndDrop(drag2, drop2).perform();
		
		
		Thread.sleep(1000);
		action.dragAndDrop(drag3, drop3).perform();
		
		Thread.sleep(1000);
		action.dragAndDrop(drag5, drop5).perform();
		
		Thread.sleep(1000);
		action.dragAndDrop(drag4, drop4).perform();
		
*/
		
		
		
	}

}
