package selenium2025;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserBlankWindowTab {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login"); //parent window
		String ParentWindowID = driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.google.com/");
		String childWindowID = driver.getWindowHandle();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		driver.close();
		
		driver.switchTo().window(ParentWindowID);
		System.out.println(driver.getTitle());
	}

}
