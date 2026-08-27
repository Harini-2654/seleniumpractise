package launchbrowser;

import org.openqa.selenium.chrome.ChromeDriver;

public class launchchromebrowser {

	public static void main(String[] args) {
		// TODO launch/open chrome browser
		
		
		//set the path for driver executable file(not needed in v4)
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		
		
		//it will open chrome browser
		new ChromeDriver();

	}

}
