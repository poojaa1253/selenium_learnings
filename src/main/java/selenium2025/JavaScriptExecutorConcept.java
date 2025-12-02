package selenium2025;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorConcept {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		JavaScriptUtil js = new JavaScriptUtil(driver);
		
		String pageTitle = js.getTitleByjs();
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		String pageTitle = js.executeScript("return document.title;").toString();
		
		System.out.println(pageTitle);
		
//		String pageurl = js.executeScript("return document.url;").toString();
//		System.out.println(pageurl);
		
		js.genrateJSAlert("Hello there") ;
		
	}
	
	

}
