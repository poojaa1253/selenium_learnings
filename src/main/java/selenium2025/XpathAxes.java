package selenium2025;

public class XpathAxes {

	public static void main(String[] args) {
		
		/*parent to child ;
		 * Axes mean special keywords which are defined. 
		 * whenever we have to parent to child
		 *   //parenttag[@att='value']/chiildtag[@att='value']
		 * 
		 *   //parenttag[@att='value']/child::chiildtag
		 *   ex from naveen open cart app:  (//div[@class='form-group'])[1]/child::input[@id='input-email']
		 *   								//div[@class='form-group']/child::input[@id='input-email']
		 *  when we use axes, single slash or two forward slash does not matter.
		 *  //select[@class='dropdown']/child::option[contains(text(),'Armenia')]
		 *  
		 *  CHILD TO PARENT:  
		 *  //option[contains(text(),'Armenia')]/.. ( immediate parent)
		 *  //input[@id='input-email']/parent::div    ( immediate parent)
		 *  backward traversing: 
		 *  //input[@id='input-email']/../../../../../../../../../..
		 *  //input[@id='input-email']/parent::div/parent::form/parent::div
		 *  
		 *  Child to grandparent:
		 *  //input[@id='input-email']/ancestor::form    ( immediate grandparent)
		 *  //input[@id='input-email']/ancestor::form/ancestor::div[@id='content']   (two lavel up grandparent)
		 *  
		 *  SIBLING:
		 *  //input[@id='input-email']/preceding-sibling::label
		 *  //label[@for='input-email']/following-sibling::input
		 *  (//option[contains(text(),'Armenia')]/following-sibling::option)[1]
		 *  
		 *  //table[@id='resultTable']//child::td/a[contains(text(),'Joe.Root')]/parent::td//preceding-sibling::td/input
		 *  
		 *  //a[contains(text(),'Joe.Root')]/parent::td//preceding-sibling::td/input[@type='checkbox']
		 *
		 *
		 * 
		 * */

	}

}
