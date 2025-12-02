package selenium2025;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class shadowDomElement {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		 driver = new ChromeDriver();
		 driver.get("https://selectorshub.com/iframe-in-shadow-dom");

	}

}
