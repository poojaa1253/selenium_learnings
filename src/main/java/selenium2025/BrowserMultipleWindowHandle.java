package selenium2025;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserMultipleWindowHandle {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		//WindowHandlerAPI:  window: browser window pop up
		// they have their own URL, title, WebElement
		driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/en/30-day-free-trial"); //parent window
		driver.manage().window().maximize();
		String parentWindowID = driver.getWindowHandle();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Allow all']")).click();  //to accept cookies
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		
		Thread.sleep(2000);
		
		WebElement facebook = driver.findElement(By.xpath("//img[@alt='facebook']"));
		WebElement Linkedin = driver.findElement(By.xpath("(//img[@alt='linkedin'])[1]"));
		WebElement Youtube = driver.findElement(By.xpath("(//img[@alt='linkedin'])[2]"));
		WebElement Intagram = driver.findElement(By.xpath("(//img[@alt='linkedin'])[3]"));
		
		facebook.click();
		Linkedin.click();
		Youtube.click();
		Intagram.click();
		
		Set<String> windowids= driver.getWindowHandles();
		Iterator<String> windowid= windowids.iterator();
		
		while(windowid.hasNext()) {
			String windowsID1 = windowid.next();
			driver.switchTo().window(windowsID1);
			System.out.println(driver.getTitle());
			Thread.sleep(3000);
			if (!windowsID1.equals(parentWindowID)) {
			driver.close();
			}
			
		}
		driver.switchTo().window(parentWindowID);
		System.out.println(driver.getTitle());
		
	}

}
