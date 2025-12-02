package selenium2025;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WebTablePagination {

	static String country;
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		/*
		 * Actions act = new Actions(driver); 
		 * act.moveToElement(driver.findElement(Ukraine)).perform();
		 */
		
		Thread.sleep(5000);
		// multiple Selection  
		while (true) {
			if(driver.findElements(By.xpath("//td[text()='naveen']")).size()>0) {
				clickMultiopleCheckboxForContry("naveen");
			}
			WebElement next =driver.findElement(By.cssSelector("button.next"));
			if (next.getDomAttribute("class").contains("disabled")) {
				System.out.println("Pagination is over");
				break;
			}
			next.click();
			Thread.sleep(1000);	
		}
	
		//Single Selection
//		while(true){
//			if (driver.findElements( By.xpath("//td[text()='Naveen']")).size()>0){
//				System.out.println("Country is found");
//				selectCountry("Naveen");
//				break;
//			}
//			else {
//				//Pagination logic- click on next
//				WebElement next =driver.findElement(By.cssSelector("button.next"));
//				if (next.getDomAttribute("class").contains("disabled")) {
//					System.out.println("Pagination is over... country is not found");
//					break;
//				}
//				next.click();
//				Thread.sleep(1000);
//			}	
//		}
		
		
		
	}
	
	public static void clickMultiopleCheckboxForContry(String countryName) {
		List<WebElement> list =driver.findElements(By.xpath("//td[text()='"+ countryName +"']/preceding-sibling::td/input[@type='checkbox']"));
		   for (WebElement e: list) {
			   		e.click();
		}
	}
	
	public static void selectCountry(String countryName) {
		driver.findElement(By.xpath("//td[text()='"+ countryName +"']/preceding-sibling::td/input[@type='checkbox']")).click();
	}

}
