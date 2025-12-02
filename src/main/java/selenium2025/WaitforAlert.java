package selenium2025;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitforAlert {
	
	static WebDriver driver;
	
public static void main(String[] args) {
	
		
		driver = new ChromeDriver();
		
		driver.get("https://www.lambdatest.com/selenium-playground/javascript-alert-box-demo");
		
		By jAlertButton = By.xpath("//p[text()='JavaScript Alerts']/button");
		
		driver.findElement(jAlertButton).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		//driver.switchTo().alert().accept();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		
		System.out.println(alert.getText());
		
		alert.accept();
		
}

public static Alert waitForAlert(int timeOut) {
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	
	//driver.switchTo().alert().accept();
	return wait.until(ExpectedConditions.alertIsPresent());	
	
}

public static void acceptAlert(int timeOut) {
	waitForAlert(timeOut).accept();
	
}

}
