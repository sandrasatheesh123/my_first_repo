package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Dashboard {
	WebDriver driver;
	 
	public Dashboard(WebDriver ldriver)
	{
		this.driver=ldriver;
	}

	@FindBy(how=How.XPATH, using="//input[@autocomplete='off']") WebElement search;
	
	//@FindBy(how=How.XPATH, using="//span[@id='delete-record-undefined']") WebElement delete;
	public void clickonButton(String SearchApplication)
	{
		
		search.sendKeys(SearchApplication);
		search.click();
		
	}
	
	//public void deletebutton()
	//{
		
		//delete.click();
		
	//}
	
}
