package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SkipTest 
{
	@Test
	public void CreateAccount()
	{
		Reporter.log("Create Account");
	}
	@Test(enabled=false)
	public void UpdateAccount()
	{
		Reporter.log("Update Account");
	}
	
	@Test
	public void DeleteAccount()
	{
		Reporter.log("Delete Account");
	}

}
