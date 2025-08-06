package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Logout {
	WebDriver driver;
	 
	public Logout(WebDriver ldriver)
	{
		this.driver=ldriver;
	}

	@FindBy(how=How.XPATH, using="//button[@id='submit']") WebElement logout;
	
	
	
	public void LogoutButton()
	{
		
		logout.click();
	}
	
}
