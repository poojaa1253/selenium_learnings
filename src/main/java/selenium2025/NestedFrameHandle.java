package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrameHandle {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		
		driver.get("https://selectorshub.com/iframe-scenario"); 
		Thread.sleep(5000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='pact1']")));  //frame1
		driver.findElement(By.id("inp_val")).sendKeys("My first Crush was my math teacher");
		Thread.sleep(2000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='pact2']"))); //frame1
		driver.findElement(By.id("jex")).sendKeys("His name was Automation");
		Thread.sleep(2000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='pact3']"))); //frame1
		driver.findElement(By.id("glaf")).sendKeys("Never believe in destiny");
		
		//f3==>f2
		driver.switchTo().parentFrame();
		driver.findElement(By.id("jex")).clear();
		//f2==>f1
		driver.switchTo().parentFrame();
		driver.findElement(By.id("inp_val")).clear();
		
		driver.findElement(By.id("inp_val")).sendKeys("Hello again");
		
		driver.switchTo().defaultContent();
		System.out.println(driver.findElement(By.tagName("h3")).getText());
		
		
		
	}

}

