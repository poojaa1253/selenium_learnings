package selenium2025;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtil {
	
	private WebDriver driver;
	
	ElementUtil (WebDriver driver){
		this.driver = driver;
	}
	
	private void nullCheck(CharSequence... value) {
		if (value==null) {
			throw new RuntimeException ("====================VALUE CANNOT BE NULL=====================");
			}
	}
	
	public WebElement getElement (By locator) {
		return driver.findElement(locator);	
	}
	
	public void sendKeys (By locator, String value) {
		nullCheck(value);
		getElement(locator).sendKeys(value);
	}
	
	public void sendKeys (By locator, CharSequence... value) {
		
		getElement(locator).sendKeys(value);
	}
	
	public String getDomAttribute(By locator, String attribute) {
		nullCheck(attribute);
		return getElement(locator).getDomAttribute(attribute);
	}
	
	public String getDomProperty(By locator, String property) {
		nullCheck(property);
		return getElement(locator).getDomProperty(property);
	}
		//********************************find Elements utils****************************************
		

		public List<WebElement> getElements(By locator) {
			 return driver.findElements(locator);	
		}
		
		public int printElementsCount(By locator) {
			List<WebElement> list = getElements(locator);
			System.out.println("Element count====> " + list.size() );
			return list.size();
		}
		
		public List<String> getElementsTextList(By locator) {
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
		
		public boolean isElementDisplayed(By locator) {
			List<WebElement> list = getElements(locator);
			if(list.size()==1) {
				System.out.println("element: " + locator + " is displayed on the page one time ");
				return true;
			}
			return false;
		}
		
		public boolean isElementDisplayed(By locator, int expectedEleCount) {
			List<WebElement> list = getElements(locator);
			if(list.size()==expectedEleCount) {
				System.out.println("element: " + locator + " is displayed on the page " + expectedEleCount + " times");
				return true;
			}
			return false;
		}
	

}