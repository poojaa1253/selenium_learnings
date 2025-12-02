package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckElemdisabledEnabledSelected {
	
	static WebDriver driver;

	
public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		WebElement pword = driver.findElement(By.id("pass"));
		
		boolean displayed = pword.isDisplayed();
		System.out.println("displayed: " +displayed );
		boolean Enabled = pword.isEnabled();
		System.out.println("Enabled: " +Enabled );
		
         driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
         
         WebElement privacychkbox = driver.findElement(By.name("agree"));
         System.out.println("Selected: " + privacychkbox.isSelected());
         privacychkbox.click();
         
         System.out.println("Selected: " + privacychkbox.isSelected());
         
         
	}

}
