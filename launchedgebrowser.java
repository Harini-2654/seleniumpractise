package launchbrowser;

import org.openqa.selenium.edge.EdgeDriver;

public class launchedgebrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.edge.driver","./src/main/resources/msedgedriver.exe");
		new EdgeDriver();
		

	}

}
