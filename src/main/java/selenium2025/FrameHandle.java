package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandle {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		
		driver.get("https://www.londonfreelance.org/courses/frames/index.html"); //parent window
		Thread.sleep(3000);
		driver.switchTo().frame("main");
		String text= driver.findElement(By.tagName("h2")).getText();
		System.out.println(text);

	}

}
