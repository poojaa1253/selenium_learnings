package selenium2025;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class JavaScriptUtil {
	
		private WebDriver driver;
		private JavascriptExecutor js;

		JavaScriptUtil (WebDriver driver){
			this.driver = driver;
			js = (JavascriptExecutor)this.driver;
		}
		
		public String getTitleByjs() {
			return js.executeScript("return document.title;").toString();
		}
		
		public String getUrlByjs() {
			return js.executeScript("return document.url;").toString();
		}
		
		public void refreshBrowser() {
			 js.executeScript(" history.go(0);");
		}
		
		public void GoBackBrowser() {
			 js.executeScript(" history.go(-1);");
		}
		
		public void ForwardBrowser() {
			 js.executeScript(" history.go(1);");
		}
		
		public void genrateJSAlert(String message) {
			 js.executeScript("alert('"+message+"')");
			 try {
				 Thread.sleep(2000);
			 }
			 catch(InterruptedException e)
			 {
				e.printStackTrace(); 
			 }
			 driver.switchTo().alert().accept();
		}
		
		public void ScrollBottomofPage() {
			js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		}
		
		public void ScrollPageTop() {
			js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		}

}
