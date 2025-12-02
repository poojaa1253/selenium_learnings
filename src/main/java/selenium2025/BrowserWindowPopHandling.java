package selenium2025;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowPopHandling {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		//WindowHandlerAPI:  window: browser window pop up
		// they have their own URL, title, WebElement
		driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/en/30-day-free-trial"); //parent window
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//WebElement frames = driver.findElement(By.xpath("//iframe[@name='__uspapiLocator']"));
		
		//driver.switchTo().frame(frames);
		driver.findElement(By.xpath("//button[text()='Allow all']")).click();
		//driver.switchTo().parentFrame();
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).build().perform();
		
		
		
		act.scrollToElement(driver.findElement(By.linkText("About Us"))).build().perform();
	
		Thread.sleep(5000);
	
		driver.findElement(By.linkText("About Us")).click(); // child window
		
		//1st: fetch the window Ids
		Set<String> windowID= driver.getWindowHandles();
		
		Iterator<String> winIds = windowID.iterator();
		String parentWindowId = winIds.next();
		System.out.println("Parent Window ID  is: " + parentWindowId); //52E5C29575397A4D62AED616ECC078EA
		
		String childWindowId = winIds.next();
		System.out.println("Child Window ID  is: " + childWindowId); //64CC98D8F458A8F821A20C75F681F022
		
		driver.switchTo().window(childWindowId);
		
		System.out.println("Child Window title is: " + driver.getTitle());
		Thread.sleep(2000);
		driver.close();
		
		driver.switchTo().window(parentWindowId);
		
		System.out.println("parent Window title is: " + driver.getTitle());
		Thread.sleep(2000);
		driver.quit();
		

	}

}
