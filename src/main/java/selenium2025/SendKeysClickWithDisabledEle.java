package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysClickWithDisabledEle {

	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		WebElement pword = driver.findElement(By.id("pass"));
		//pword.sendKeys("testing"); // element is disabled so will get ElementNotInteractableException: element not interactable exception
		pword.click(); // click on disabled element: we don't get any exception.
		
		
	}

}
