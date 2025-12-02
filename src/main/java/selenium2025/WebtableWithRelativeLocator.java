package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

public class WebtableWithRelativeLocator {

public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		String loc = "//a[contains(text(),'Joe.Root')]/parent::td//preceding-sibling::td/input[@type='checkbox']"; 
		String loc1 =  "//a[contains(text(),'Garry.White')]/ancestor::tr//input[@type='checkbox']";  // ( can be written this way as well)
		
		Thread.sleep(300);
		
		WebElement ele = driver.findElement(By.linkText("Joe.Root"));
		driver.findElement(with(By.id("ohrmList_chkSelectRecord_21")).toLeftOf(ele)).click();
		String rightText =driver.findElement(with(By.id("ohrmList_chkSelectRecord_21")).toRightOf(ele)).getText();
		
		//List<WebElement> eleList= driver.findElements(with(By.tagName("td")).toRightOf(ele));  this will give list of all the td to the right of joe.root.
		
		
	}

}
