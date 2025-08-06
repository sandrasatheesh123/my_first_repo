package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage {
	WebDriver driver;
	 
	public LoginPage(WebDriver ldriver)
	{
		this.driver=ldriver;
	}

	@FindBy(how=How.XPATH, using="//input[@id='userName']") WebElement uname;
	
	@FindBy(how=How.XPATH, using="//input[@id='password']") WebElement pass;
	
	@FindBy(how=How.XPATH, using="//button[@id='login']") WebElement loginButton;
	
	public void loginToCRM(String usernameApplication, String passwordApplication)
	{
		try
		{
			Thread.sleep(2000);
		}catch (InterruptedException e)
		{
			
		}
		uname.sendKeys(usernameApplication);
		pass.sendKeys(passwordApplication);
		loginButton.click();
	}
	
}
