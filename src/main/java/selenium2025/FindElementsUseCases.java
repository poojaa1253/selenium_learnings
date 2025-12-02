package selenium2025;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUseCases {


	static WebDriver driver;
	
	public static void main(String[] args) {
		// find total number of links on the page.. then print text of each link on the page
		
		driver = new ChromeDriver();
		By email = By.id("input-email");
		By email1 = By.id("input-1");
		By frgotPasswordLink = By.linkText("Forgotten Password");
		
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		// WebElement ele = driver.findElement(By.id("1"));  //NoSuchElementException
		 List<WebElement> list = driver.findElements(By.id("1")); // it will give empty list , it will not give exception
		 System.out.println(list); // print empty list
		 System.out.println(list.size()); // size 0	
		 boolean e1 = isElementDisplayed(email1);
		 System.out.println(e1);
		
		 if( isElementDisplayed(frgotPasswordLink, 2)) {
			System.out.println("forfot password is on the page 2 time");
		}

	}
	
	public static List<WebElement> getElements(By locator) {
		 return driver.findElements(locator);	
	}
	
	public static boolean isElementDisplayed(By locator) {
		List<WebElement> list = getElements(locator);
		if(list.size()==1) {
			System.out.println("element: " + locator + " is displayed on the page one time ");
			return true;
		}
		return false;
	}
	
	public static boolean isElementDisplayed(By locator, int expectedEleCount) {
		List<WebElement> list = getElements(locator);
		if(list.size()==expectedEleCount) {
			System.out.println("element: " + locator + " is displayed on the page " + expectedEleCount + " times");
			return true;
		}
		return false;
	}
	


}
