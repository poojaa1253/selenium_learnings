package selenium2025;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		String loc = "//a[contains(text(),'Joe.Root')]/parent::td//preceding-sibling::td/input[@type='checkbox']"; 
		String loc1 =  "//a[contains(text(),'Garry.White')]/ancestor::tr//input[@type='checkbox']";  // ( can be written this way as well)
		
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(3000);
		
		//driver.findElement(By.xpath(loc)).click();
		
		selectUser("Joe.Root");
		if (getUserDetails("Joe.Root").contains("Enabled")){
			System.out.println("Test====pass");
		}
		
		
		// //a[contains(text(),'Joe.Root')]/parent::td//preceding-sibling::td/input[@type='checkbox']

	}
	
	public static void selectUser(String Username) {
		driver.findElement(By.xpath("//a[contains(text(),'"+Username+"')]/ancestor::tr//input[@type='checkbox']")).click();	
	}
	
	public static List<String> getUserDetails(String Username) {
		List<WebElement> columnData= driver.findElements(By.xpath("//a[contains(text(),'"+Username+"')]/parent::td/following-sibling::td"));
		List<String> newlist = new ArrayList<String>();
		System.out.println(columnData.size());
		
		for(WebElement e:columnData) {
			String text = e.getText();
			System.out.println(text);
			newlist.add(text);	
		}
		return newlist;
	}

}
