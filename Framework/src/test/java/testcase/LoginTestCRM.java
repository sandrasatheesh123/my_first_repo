package testcase;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pages.BaseClass;
import pages.Dashboard;
import pages.LoginPage;
import pages.Logout;


public class LoginTestCRM extends BaseClass {
	
 
 @Test
 public void loginApp() throws Exception
 {
	
	 
	 System.out.println(driver.getTitle()); 
	 
	 LoginPage loginPage=PageFactory.initElements(driver, LoginPage.class);
	 
	 loginPage.loginToCRM("sandraDemoqa", "Sandra@123");
	 
	 
	 
	 
	 Dashboard dashboard=PageFactory.initElements(driver, Dashboard.class);
	 
	 dashboard.clickonButton("git");
	 Thread.sleep(3000);
	 
	 //Dashboard delete=PageFactory.initElements(driver, Dashboard.class);
	 
	 //delete.deletebutton();
	 //Thread.sleep(3000);
	 
	 Logout logout=PageFactory.initElements(driver, Logout.class);
	 
	 logout.LogoutButton();
	 
 }
 
}
