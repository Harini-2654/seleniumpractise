package selectclass;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;

	public class selectbyprime {

		public static void main(String[] args) throws Exception {
			// TODO Auto-generated method stub
			
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
			Thread.sleep(2000);
			
			WebElement dropdown = driver.findElement(By.name("Month"));
			
			// create obj foe select class 
			
			Select select = new Select(dropdown);
			
			List<WebElement> alloptions = select.getOptions();
			for (int i = 0; i < alloptions.size(); i++) {

			    boolean flag = true;

			    if (i < 2) {
			        flag = false;
			    }

			    for (int j = 2; j < i; j++) {

			        if (i % j == 0) {
			            flag = false;
			            break;
			        }
			    }

			    if (flag) {
			        select.selectByIndex(i);
			        System.out.println("Index: " + i +
			                           " Country: " + alloptions.get(i).getText());
			    }
			}

		}

	}
