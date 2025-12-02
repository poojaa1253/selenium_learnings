package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	
	 By email = By.id("input-email");
     By pwd = By.id("input-password");
     static String username = "poojaa1253@gmail.com";
     static String password ="Testing123";
     static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		// create a webElement  + perform action ( click, sendkeys, isDisplayed, get text...)
		
		//approch 1
		driver.findElement(By.id("input-email")).sendKeys("poojaa1253@gmail.com");
	    
		// approch 2
		WebElement p2 = driver.findElement(By.id("input-password"));
	     p2.sendKeys("Testing123");
         
	     //approch 3: by locator: we are not   
	     By email = By.id("input-email");
	     By pwd = By.id("input-password");
	     WebElement emal= driver.findElement(email);
	     WebElement pwd1= driver.findElement(pwd);
	     emal.sendKeys("poojaa1253@gmail.com");
	     pwd1.sendKeys("Testing123");
	     driver.quit();
	     
	     //approch 4:by locator create generic function 
	     getElement(email).sendKeys("poojaa1253@gmail.com");
	     getElement(pwd).sendKeys("Testing123");
	    
	    //approch 5:by locator create generic function to get the element and perform action
	     sendKeys (email, username);
	     sendKeys (pwd, password);
	     
	    //approch 6: by locator create generic function to get the element and perform action - create a saparate utility. 
	     
	}
	
	public static WebElement getElement (By locator) {
		return driver.findElement(locator);	
	}
	
	public static void sendKeys (By locator, String value) {
		getElement(locator).sendKeys(value);
	}

}
