package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod
{
	@Test
	public void Contact()
	{
		Reporter.log("Contact no. should be there for any communication");
	}
	
	@Test(dependsOnMethods="Contact")
	public void Chat()
	{
		Reporter.log("Based on the contact no. selected we can start the chat");
	}

}
