package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AttributeConcept {
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement firstname = driver.findElement(By.name("firstname"));
		String plvalue =  firstname.getAttribute("placeholder");
		System.out.println(plvalue);
		
		String plvalue1 = firstname.getDomAttribute("placeholder");
		System.out.println(plvalue1);
		String plvalue2 = firstname.getDomProperty("nodeName");
		System.out.println(plvalue2);
		
		WebElement button = driver.findElement(By.xpath("//input[@type='submit']"));
		System.out.println(button.getDomProperty("baseURI"));
		

	}
	
	public static WebElement getElement( By locator) {
		return driver.findElement(locator);
	}
	
	
	public static String getDomAttribute(By locator, String attribute) {
		return getElement(locator).getDomAttribute(attribute);
	}
	
	public static String getDomProperty(By locator, String property) {
		return getElement(locator).getDomProperty(property);
	}

}
