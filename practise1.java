package mypractise;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
public class practise1 {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/text-box");

        Thread.sleep(2000);
        
        WebElement name =driver.findElement(By.xpath("//input[contains(@placeholder,'Full')]"));
        name.sendKeys("Harini Selenium");
        System.out.println("name"+name.getText());
        
        WebElement email =driver.findElement(By.xpath("//input[starts-with(@class,'mr')]"));
        email.sendKeys("harini@test.com");
        System.out.println("email"+email.getText());
        
        driver.findElement(By.id("currentAddress")).sendKeys("No.5 Anna Nagar Chennai");
        driver.findElement(By.id("permanentAddress")).sendKeys("No.5 Anna Nagar Chennai");
        
        Actions actions = new Actions(driver);
        WebElement element=driver.findElement(By.id("submit"));
        actions.scrollToElement(element).perform();
        element.click();
        
        }

}
