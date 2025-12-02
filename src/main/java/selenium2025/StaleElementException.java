package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementException {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		 driver = new ChromeDriver();  //browser
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register"); // page dom-v1
		
		 
		WebElement fName=  driver.findElement(By.id("input-firstname")); //WebElement on dom-v1
				
		fName.sendKeys("pooja@gmail.com"); //WebElement on dom-v1
		
		driver.navigate().refresh();// dom-v2
		 
		 Thread.sleep(2000);
		 // element was created on dom v1 version and when we refreshed the page dom also got refreshed. and element was stale and we 
		 // will have to create the webElement again.
		 fName.sendKeys("p@gmail.com"); // dom-v2

	}

}
