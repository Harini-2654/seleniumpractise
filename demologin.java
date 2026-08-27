package locators;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class demologin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Log in")).click();
		
		WebElement email=driver.findElement(By.id("Email"));
		email.sendKeys("csbs259015@saranathan.ac.in");
		
		WebElement pw=driver.findElement(By.id("Password"));
		pw.sendKeys("saranathan123");
		
		driver.findElement(By.className("login-button")).click();
		
		driver.findElement(By.linkText("csbs259015@saranathan.ac.in")).click();
		
		driver.findElement(By.linkText("Addresses")).click();
		
		driver.findElement(By.cssSelector("[class='button-1 add-address-button']")).click();
		
		
		
		
		driver.findElement(By.cssSelector("[data-val-required='First name is required.']")).sendKeys("harini");
		
		
		driver.findElement(By.cssSelector("[data-val-required='Last name is required.']")).sendKeys("bala");
		
		
		driver.findElement(By.cssSelector("[data-val-required='Email is required.']")).sendKeys("csbs259015@saranathan.ac.in");
		
		driver.findElement(By.cssSelector("[name='Address.Company']")).sendKeys("qsp");
		
		
		driver.findElement(By.cssSelector("[data-val-number='The field Country must be a number.']")).sendKeys("india");
		
		driver.findElement(By.cssSelector("[data-val-required='City is required']")).sendKeys("chennai");
		
		
		driver.findElement(By.cssSelector("[data-val-required='Street address is required']")).sendKeys("melapudur");
		
		driver.findElement(By.cssSelector("[name='Address.Address2']")).sendKeys("kk nagar");
		
		driver.findElement(By.cssSelector("[data-val-required='Zip / postal code is required']")).sendKeys("600078");
		
		
		driver.findElement(By.cssSelector("[data-val-required='Phone is required']")).sendKeys("9834527180");
		
		driver.findElement(By.cssSelector("[name='Address.FaxNumber']")).sendKeys("123456789");
		
		
		driver.findElement(By.cssSelector("[class='button-1 save-address-button']")).click();
		
	
		
	}

}

