package listeners;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
@Listeners(com.crm.listeners.WithScreenShot.class)
public class FailureScreenShot extends HomePageBase {
	
	@Test(priority = 0)
    public void creaAccount()
	{
		Reporter.log("I am CreateAccount",true);
	}
	
	@Test(priority = 1)
    public void updateAccount()
    {
        Reporter.log("i am updateAccount",true);
      fail();
    }
	
	@Test(priority = 2,dependsOnMethods = "updateAccount")
	public void deleteAccount() 
	{
		Reporter.log("I am delete account");
	}
}
