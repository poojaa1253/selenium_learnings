package selenium2025;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitforPageLoading {

	static WebDriver driver;

	public static void main(String[] args) {
		
		 driver = new ChromeDriver();
		
		driver.get("https://www.freshworks.com/");
		
//		WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.jsReturnsValue("return document.readyState == 'complete'"));
		
		//System.out.println(waitForPagetoLoad(1));
		
		if (waitForPagetoLoad(1)) {
			System.out.println("page is loaded completely");
		}

	}
	
	public static boolean waitForPagetoLoad(int timeout) {
		
	WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(timeout));
	String flag =wait.until(ExpectedConditions.jsReturnsValue("return document.readyState == 'complete'")).toString();
	return Boolean.parseBoolean(flag);
	
	}

}
