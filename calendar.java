package alerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class calendar {

	public static void main(String[] args) throws Exception {
		

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker");
		Thread.sleep(2000);
		
		WebElement element = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(element);
		
		
		/* see { 
		 * 1-
		
		*/
		driver.findElement(By.id("datepicker")).click();
		
		
		WebElement year = driver.findElement(By.xpath("//div[@id='ui-datepicker-div']/descendant::span[@class='ui-datepicker-year']"));
		
		
		while (!year.getText().equals("1947")) {
			 driver.findElement(By.xpath("//span[text()='Prev']")).click();
			 year = driver.findElement(By.xpath("//div[@id='ui-datepicker-div']/descendant::span[@class='ui-datepicker-year']"));
			
		}
		 WebElement month = driver.findElement(
	                By.xpath("//div[@id='ui-datepicker-div']//span[@class='ui-datepicker-month']")
	        );

		while (!month.getText().equals("August")) {

            driver.findElement(
                    By.xpath("//div[@id='ui-datepicker-div']//span[text()='Prev']")
            ).click();

            month = driver.findElement(
                    By.xpath("//div[@id='ui-datepicker-div']//span[@class='ui-datepicker-month']")
            );
        }

        // Click 15
        driver.findElement(
                By.xpath("//div[@id='ui-datepicker-div']//a[text()='15']")
        ).click();

        // Get selected date
        String selectedDate = driver.findElement(By.id("datepicker"))
                                     .getAttribute("value");

        System.out.println("Selected Date: " + selectedDate);

        // Verify year
        if (selectedDate.contains("1947")) {
            System.out.println("Year is verified: 1947");
        } else {
            System.out.println("Year is not 1947");
        }

        driver.quit();
    }
		
		


	}