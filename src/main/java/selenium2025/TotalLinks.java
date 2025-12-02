package selenium2025;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinks {

	public static void main(String[] args) {
		// find total number of links on the page.. then print text of each link on the page
		
		WebDriver driver = new ChromeDriver();
		
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		 List<WebElement> Linklist = driver.findElements(By.tagName("a"));
		 System.out.println("total no of links: " + Linklist.size());
		 
		 List<WebElement> img = driver.findElements(By.tagName("img"));
		 System.out.println("total no of images: " + img.size());
		 
		 
		 for (int i=0; i<Linklist.size(); i++) {
			 String text = Linklist.get(i).getText();
			 if (text.length()!=0) {
			 System.out.println(i + ": " + text);
			 }
		 }
		 System.out.println("**********************************");
		 
		 //foreach loop
		 for (WebElement e: Linklist) {
			String text = e.getText();
			 if (text.length() != 0) {
				 System.out.println(text); 
			 }
		 }
		 
		 for (WebElement e: img) {
				String text = e.getDomAttribute("alt");
				String text1 = e.getDomAttribute("src");
				 if (text.length() != 0) {
					 System.out.println(text + "  " + text1); 
				 }
			 } 
		 
		

	}

}
