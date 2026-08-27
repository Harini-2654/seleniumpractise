package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamic_xpath_mynthra {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		

		        WebDriver driver = new ChromeDriver();

		        driver.manage().window().maximize();

		        driver.get("https://www.myntra.com");

		        Thread.sleep(2000);

		        driver.findElement(By.className("desktop-searchBar"))
		              .sendKeys("face wash", Keys.ENTER);

		        Thread.sleep(3000);

		        // Product Name
		        WebElement name = driver.findElement(By.xpath("//h3[contains(text(),'Simple')]"));
		        System.out.println(name.getText());

		        // Product Description
		        WebElement description = driver.findElement(By.xpath("//h3[contains(text(),'Simple')]/../h4"));
		        System.out.println(description.getText());

		        // Price
		        WebElement price = driver.findElement(By.xpath("//h3[contains(text(),'Simple')]/../../..//span[@class='product-discountedPrice']"));
		        System.out.println(price.getText());

		        // MRP
		        WebElement mrp = driver.findElement(By.xpath("//h3[contains(text(),'Simple')]/../../..//span[@class='product-strike']"));
		        System.out.println(mrp.getText());

		        // Discount
		        WebElement discount = driver.findElement(By.xpath("//h3[contains(text(),'Simple')]/../../..//span[@class='product-discountPercentage']"));
		        System.out.println(discount.getText());

		        driver.quit();
		    }
		

	}


