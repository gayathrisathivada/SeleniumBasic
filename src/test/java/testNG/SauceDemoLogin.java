package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SauceDemoLogin 
{
	WebDriver driver;
	
	@BeforeTest
	public void SetUp()
	{
		driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
	}
	
	@Test
	@Parameters({"Username","Pwd"})
	public void login(String Username, String Pwd)
	{
		WebElement UN = driver.findElement(By.id("username"));
		WebElement pwd = driver.findElement(By.id("password"));
		UN.sendKeys(Username);
		pwd.sendKeys(Pwd);
		driver.findElement(By.id("login-button")).click();
	}
	

}
