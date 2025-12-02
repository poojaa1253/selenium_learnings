package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderHandling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
		Thread.sleep(5000);
		
		driver.findElement(By.id("datepicker")).click();
		selectFutureDate("September 2026", "15");

	}
	
	public static void selectFutureDate(String YearAndMOnth, String date) {
		
		String CurrentDate = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
		
		while (!CurrentDate.equalsIgnoreCase(YearAndMOnth)) {
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			CurrentDate = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();	
		}
		driver.findElement(By.linkText(date)).click();
		
		
		
	}

}
