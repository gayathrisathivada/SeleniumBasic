package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Script_1 
{
	@Test
	public void test1()
	{
		System.out.println("My First TestNG Script"); // it prints the output in the console only not in the report generated
	}

	@Test
	public void test2()
	{
		Reporter.log("My First TestNG Report"); // it prints the output in report generated only not in the console
	}
	
	@Test
	public void test3()
	{
		Reporter.log("My First TestNG Script which prints in both console and report", true);// it prints in both places
	}
}
