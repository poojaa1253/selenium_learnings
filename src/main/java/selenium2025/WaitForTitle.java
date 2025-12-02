package selenium2025;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForTitle {
	
	static WebDriver driver;

public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		/*
		 * wait.until(ExpectedConditions.urlContains("30-day-free-trial"));
		 * System.out.println(driver.getTitle());
		 */
		String title = waitForTitle ("free-trial", 10);
		System.out.println(title);
		
		WebElement cookie = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='Allow all']")));
		cookie.click();
	}

	public static String waitForTitle(String FactionTitle , int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
		wait.until(ExpectedConditions.urlContains(FactionTitle));
		return driver.getTitle();
		}
		catch(TimeoutException e)
		{
			e.printStackTrace();
			return null;
		}
	}
		
		public static String waitForExactTitle(String Title , int timeout) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
			try {
			wait.until(ExpectedConditions.titleIs(Title));
			return driver.getTitle();
			}
			catch(TimeoutException e)
			{
				e.printStackTrace();
				return null;
			}
		
		
		
	}

}
