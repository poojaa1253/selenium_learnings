package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassExample {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		
		driver = new ChromeDriver();
		//driver.get("https://www.facebook.com/reg/");
		driver.get("https://www.spicejet.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		By addOn = By.xpath("//div[text()='Add-ons']");
		By Visa = By.xpath("//div[text()='Visa Services']");
	    WebElement target = driver.findElement(addOn);
	
//		Actions act = new Actions(driver);
//		act.moveToElement(target).build().perform();
//		Thread.sleep(1000);
//	    driver.findElement(By.xpath("//div[text()='Visa Services']")).click();
	    
	    handleParentandSubMenu(addOn, Visa);

	}
	
	public static WebElement getElement (By locator) {
		return driver.findElement(locator);	
	}
	
	public static void handleParentandSubMenu(By ParentMenu, By SubMenu) throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(ParentMenu)).build().perform();
		Thread.sleep(1000);
	    getElement(SubMenu).click();	
	}

}
