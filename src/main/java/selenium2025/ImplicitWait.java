package selenium2025;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);  // sel 3.x
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//implicit wait will not work for non webelement: title url, window, alert	
		// its a global wait. will be applied on all the element
		// we will have to overide it for all the pages.
		
	}

}
