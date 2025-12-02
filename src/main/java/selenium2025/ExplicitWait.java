package selenium2025;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		
		//Explicit Wait
		
		//wait[I]<===>Implements FluentWait(C): until(){} + other methods <------ extends WebDriverWait(C): no Methods
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		 By email = By.id("input-email");
		 By password = By.id("input-password");
		 By loginbtn = By.xpath("//input[@type='submit']");
		 By forgotPassword  = By.linkText("Forgotten Password");
		 
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 WebElement email_el = wait.until(ExpectedConditions.presenceOfElementLocated(email));
		 email_el.sendKeys("pooja@gmail.com");
		 
		driver.findElement(password).sendKeys("Test@123");
		
		wait.until(ExpectedConditions.presenceOfElementLocated(loginbtn)).click();

	}

}
