package selenium2025;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitforWindow {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/30-day-free-trial"); 
		driver.manage().window().maximize();
		
		By cookieallow = By.xpath("//button[text()='Allow all']");
		By facebook = By.xpath("//img[@alt='facebook']");
		
		

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
		wait.until(ExpectedConditions.presenceOfElementLocated(cookieallow)).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).build().perform();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(facebook));
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(facebook)).click();
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		Set<String>  WindowHandles =driver.getWindowHandles();
		Iterator<String> i = WindowHandles.iterator();
		
		String parentWindowID  =i.next();
		System.out.println("Parent window ID: " +parentWindowID );
		String childWindowID = i.next();
		System.out.println("Child window ID: " +childWindowID );
		
		driver.switchTo().window(childWindowID);
		wait.until(ExpectedConditions.titleContains("World's Most Popular"));
		System.out.println(driver.getTitle());
		driver.close();
		driver.switchTo().window(parentWindowID);
		System.out.println(driver.getTitle());
		driver.close();
		
		
		

	}

}
