package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasketMenuHandling {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		
		driver = new ChromeDriver();
		//driver.get("https://www.facebook.com/reg/");
		driver.get("https://www.bigbasket.com/");
		driver.manage().window().maximize();
        By shopBy_level1 = By.xpath("(//span[text()='Shop by'])[2]");
        By Beverages_level2 = By.linkText("Beverages");
        By tea_level3 = By.linkText("Tea");
        By greentea_level4 = By.linkText("Green Tea");
        
        Actions act = new Actions(driver);
        driver.findElement(shopBy_level1).click();
        Thread.sleep(2000);
        act.moveToElement(driver.findElement(Beverages_level2)).build().perform();
        Thread.sleep(2000);
        act.moveToElement(driver.findElement(tea_level3)).build().perform();
        Thread.sleep(2000);
        driver.findElement(tea_level3).click();
        
        //act.contextClick(driver.findElement(Beverages_level2))act.build().perform();
        
        
	}

}
