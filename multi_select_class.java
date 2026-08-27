package selectclass;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;

	public class multi_select_class {

		public static void main(String[] args) throws Exception {
			// TODO Auto-generated method stub
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
			Thread.sleep(2000);
			
			WebElement dropdown = driver.findElement(By.name("Month"));
			
			// create obj foe select class 
			
			Select select = new Select(dropdown);
			
			select.selectByIndex(11);
			select.selectByValue("Feb");
			select.selectByVisibleText("July");
			select.selectByContainsVisibleText("Sep");
			
			List<WebElement> alloptions = select.getOptions();
			for (WebElement option : alloptions) {
				System.out.println(option.getText());
				
			}
			System.out.println("---------------------------------------");
			
			List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
			for (WebElement option : allSelectedOptions) {
				System.out.println(option.getText());
				
			}
			WebElement firstSelectedOption = select.getFirstSelectedOption();
			System.out.println(firstSelectedOption.getText());
			
			
			WebElement wrappedElement = select.getWrappedElement();
			System.out.println(wrappedElement.getText());
			
			
			// deselect the selected  option 
			
			//select.deselectByIndex(2);
			//Thread.sleep(/1000);
			//select.deselectByValue("July");
			//Thread.sleep(/1000);
			//select.deselectByVisibleText("September");
			//Thread.sleep(/1000);
			// select.deSelectByContainsVisibleText("Novem");
			
			
			select.deselectAll();
			

		}

	}