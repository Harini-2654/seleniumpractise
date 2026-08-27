package locators;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AddAddress {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Register")).click();
		
		WebElement fname=driver.findElement(By.id("FirstName"));
		fname.sendKeys("harini");
		
		
		WebElement lname=driver.findElement(By.id("LastName"));
		lname.sendKeys("bala");
		
		
		WebElement email=driver.findElement(By.id("Email"));
		email.sendKeys("csbs259015@saranathan.ac.in");
		
		WebElement pw=driver.findElement(By.id("Password"));
		pw.sendKeys("saranathan123");
		
		WebElement cpw=driver.findElement(By.id("ConfirmPassword"));
		cpw.sendKeys("saranathan123");
		
		driver.findElement(By.id("register-button")).click();
		
		
		
		
		
		
		

	}

}
