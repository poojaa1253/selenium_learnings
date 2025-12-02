package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomXpath {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		/*index in Xpath:
		 * index is used when you have similar elements
		 * store is in the capture group.
		 * (//a[text()="Forgotten Password"])[1]
		 * */
    driver.findElement(By.xpath("(//a[text()=\"Forgotten Password\"])[1]")).click();
    Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[contains(text(),'Register')])[2]")).click();
		
		//1st element: (//form//input[@class='form-control'])[1]
		// last function: (//a[contains(text(),'Register')])[last()]
		//2nd last function: (//a[contains(text(),'Register')])[last()-1]
		//3e last : (//a[contains(text(),'Register')])[last()-2]
		// position function: (//a[contains(text(),'Register')])[position()=1]
		
		driver.findElements(By.xpath("(//form//input[@class='form-control')])[last()]"));
		
		/*amazon.com example
		 * footer 4th column (//div[contains(@class,'navFooterLinkCol')])[last()]
		 * footer last column last value: ((//div[contains(@class,'navFooterLinkCol')])[last()]//a)[last()]
		 * footer last column 2nd last value: ((//div[contains(@class,'navFooterLinkCol')])[last()]//a)[last()-1]
		 * 
		 *naveen open cART APPLICATION:
		 *FIRST LINKS ON REGISTER PAGE: (//a[@class='list-group-item'])[1]
		 *lAST LINKS ON REGISTER PAGE: (//a[@class='list-group-item'])[last()]
		 * 
		 * 
		 * */
		
		

	}

}
