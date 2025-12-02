package selenium2025;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGElementHandling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		 driver = new ChromeDriver();
		
		 driver.get("https://petdiseasealerts.org/forecast-map");
		 Thread.sleep(3000); 
//		driver.get("https://www.flipkart.com/");
//		By search = By.xpath("(//*[local-name()='svg' and @fill='none'])[1]");
//		
//		driver.findElement(By.name("q")).sendKeys("macbook");
//		driver.findElement(search).click();
		 
		 By svg = By.xpath("//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='features']//*[name()='g' and @class='region']");
		 WebElement frame = driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000); 
 		List<WebElement> regionList = driver.findElements(svg);
 		System.out.println(regionList.size());
 		Actions act = new Actions(driver);
 		
 		for ( WebElement e: regionList) {
 		String RegionName=e.getDomAttribute("id");
 		System.out.println(RegionName);
 			act.moveToElement(e).perform();
 			Thread.sleep(500);
 		}
		
		

	}

}
