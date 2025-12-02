package selenium2025;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTest {


	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		// find total number of links on the page.. then print text of each link on the page
		
		String text = "selenium automation";
		By Locator = By.name("q");
		By Sugg = By.xpath("//ul//div//div//span[contains(text(),'selenium automation')]");
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.findElement(Locator).sendKeys(text);
		Thread.sleep(3000);
		
		List<WebElement> suggList = driver.findElements(Sugg);
		System.out.println(suggList.size());
		
		for (WebElement e: suggList) {
			String textlist = e.getText();
			System.out.println(textlist);
			if (textlist.contains("job")) {
				e.click();
				break;
			}
		}
		
	}

}
