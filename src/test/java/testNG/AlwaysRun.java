package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AlwaysRun
{
	@Test
	public void SignUp()
	{
		Assert.fail();
		System.out.println("SignUp method executed");
	}
	
	@Test(dependsOnMethods = "SignUp", alwaysRun=true)
	public void login()
	{
		System.out.println("Login method executed");
	}

}
