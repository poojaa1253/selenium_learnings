package selenium2025;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalMenuLinks {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		// find total number of links on the page.. then print text of each link on the page
		
		driver = new ChromeDriver();
		
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		 By menulinks = By.xpath("//a[@class ='list-group-item']");
		 List<WebElement> MenulinkList = driver.findElements(menulinks);
		 System.out.println("total no of links: " + MenulinkList.size());
		 
		 
//		 for (WebElement e : MenulinkList) {
//			String text = e.getText();
//			System.out.println(text);
//			if (text.equals("Forgotten Password")) {
//				e.click();
//				break;
//			}
//			
//		 }
		 
		 List<String>  actMenuList= getElementsTextList(menulinks);
		if (actMenuList.contains("My Account")){
			System.out.println("My Account====> pass");
		}
		 
	}
	
	
	
	public static List<WebElement> getElements(By locator) {
		 return driver.findElements(locator);	
	}
	
	public static int printElementsCount(By locator) {
		List<WebElement> list = getElements(locator);
		System.out.println("Element count====> " + list.size() );
		return list.size();
	}
	
	public static List<String> getElementsTextList(By locator) {
		List<WebElement> list = getElements(locator);
		List<String> ListTexts = new ArrayList<String>();
		for (WebElement e : list) {
			String text =e.getText();
			if (text.length()!= 0) {
				ListTexts.add(text);
			}
		}
		return 	ListTexts;
	}

}
