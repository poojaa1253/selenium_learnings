package selenium2025;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverStramsLambda {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> list = driver.findElements(By.tagName("a"));
		
		//list.stream().forEach(linkList -> System.out.println(linkList.getText()));
		
		//list.stream().filter(linkList -> !linkList.getText().isEmpty()).forEach(linkList-> System.out.println(linkList.getText()));
		
		list
		.stream()
		.filter(linkList -> !linkList.getText().isEmpty())
		.filter(linkList-> linkList.getText().startsWith("Flipkart"))
		.forEach(linkList-> System.out.println(linkList.getText()));
		
		List<WebElement> FlipkartLinks= list
											.stream()
												.filter(linkList -> !linkList.getText().isEmpty())
													.filter(linkList-> linkList.getText().startsWith("Flipkart"))
														.collect(Collectors.toList());
		
		List <String> FlipkartLinksTextList = FlipkartLinks.stream().map(e-> e.getText()).collect(Collectors.toList());
		
		System.out.println(FlipkartLinksTextList);
	}

}
