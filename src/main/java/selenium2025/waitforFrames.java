package selenium2025;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitforFrames {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		
		By img = By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']");
		By frame = By.xpath("//iframe[contains(@id,'frame-one')]");
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/"); 
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(img)).click();

		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
		
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("testing");
		
		
		
		
	}

}
