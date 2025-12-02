package selenium2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysConcept {

		static WebDriver driver;

		public static void main(String[] args) {
			
			driver = new ChromeDriver();
			
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
			
			WebElement firstname = driver.findElement(By.name("firstname"));
			String fname = "Testing";
			String lName = "Automation";
			StringBuilder  sb = new StringBuilder("Selenium");
			StringBuffer  sbf = new StringBuffer("Learning");
			firstname.sendKeys(fname," " ,lName," " , sb, " ", sbf);// it takes char sequence, so we can give multiple values, just like  in array
			// what is the input type of send keys: char sequence... parameter.. it will behave like an array. we can pass on string, string buffer, string builder values.
			//can we supply null in send keys: No we cannnot supply null: we will receive illegal argument exception
			
			WebElement Lastname = driver.findElement(By.name("lastname"));
			Lastname.sendKeys(null);
	}

}
