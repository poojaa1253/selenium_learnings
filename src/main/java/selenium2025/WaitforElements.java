package selenium2025;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import dev.failsafe.internal.util.Durations;

public class WaitforElements {
	static WebDriver driver;

	public static void main(String[] args) {
		
		 driver = new ChromeDriver();
		
		driver.get("https://www.freshworks.com/");
		
		By footerLinks = By.xpath("//footer//span");
		//Atleast one element present on the page
		WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(10));
		
		//An expetation for checking that each and every element is present on the page and has height and width greater than 0
		List<WebElement> FooterList= wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(footerLinks));
	//	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(footerLinks));
		
		System.out.println(FooterList.size());
		for (WebElement e: FooterList) {
			System.out.println(e.getText());
		}

	}
	
	public static List<WebElement>  waitforallElements (int timeout , By locator) {
		WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}
	
	public static List<WebElement>  waitforallElementsVisible (int timeout , By locator) {
		WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

}
