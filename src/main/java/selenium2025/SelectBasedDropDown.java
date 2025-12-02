package selenium2025;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectBasedDropDown {


static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		
		driver = new ChromeDriver();
		//driver.get("https://www.facebook.com/reg/");
		driver.get("https://orangehrm.com/en/30-day-free-trial");
		driver.manage().deleteAllCookies();
		
		//dropdwon if the html tag of the droopdown is select then we have to use select class.
		//htmltag: <select>----> select class----default class in selenium
		//select---.option tag--> value and text
		
		//By day = By.id("day");
		//By month = By.id("month");
		//By year = By.id("year");
		
		By ctry = By.xpath("//select[@name='Country']");
		
		WebElement ctryEle = driver.findElement(ctry);
		//Select select = new Select (ctryEle);
		//select.selectByIndex(2);
		Thread.sleep(2000);
	//	select.selectByVisibleText("Armenia ");
		//Thread.sleep(2000);
		//select.deselectByValue("Australia");
		doSelectdropdownbyvalue(ctry, "Armenia");
		
	}
	
	public static WebElement getElement (By locator) {
		return driver.findElement(locator);	
	}
	
	public static boolean doSelectdropdownbyIndex(By locator, int index) {
		Select select = new Select (getElement(locator));
		try {
		select.deselectByIndex(index);
		return true;
		}
		catch(NoSuchElementException e) {
			System.out.println(index +" is not present in the dropdown");
			return false;	
		}
	}
	
	public static boolean doSelectdropdownbyvalue(By locator, String value) {
		Select select = new Select (getElement(locator));
		try {
			select.selectByValue(value);;	
			return true;
			}
			catch(NoSuchElementException e) {
				System.out.println(value +" is not present in the dropdown");
				return false;
			}
	}
	
	public static boolean doSelectdropdownbyvisibleText(By locator, String text) {
		Select select = new Select (getElement(locator));
		try {
		select.selectByVisibleText(text);	
		return true;
		}
		catch(NoSuchElementException e) {
			System.out.println(text +" is not present in the dropdown");
			return false;
		}
	}

}
