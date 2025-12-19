package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PriorityTest 
{
	@Test(priority=0)
	public void CreateAccount()
	{
		Reporter.log("Create Account");
	}

	@Test(priority=1)
	public void UpdateAccount()
	{
		Reporter.log("Update Account");
	}
	
	@Test(priority=2)
	public void DeleteAccount()
	{
		Reporter.log("Delete Account");
	}

}
