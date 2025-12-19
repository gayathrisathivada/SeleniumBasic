package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_Script 
{
	@DataProvider 
	public Object[][] data() 
	{ 
	
	Object[][] rv = new Object[1][2]; 
	rv[0][0]="abc"; 
	rv[0][1]="Gayatri"; 
	
	return rv; 
	}
	@Test(dataProvider="data") 
	public void Login(String email, String pwd) 
	{ 
		WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/"); 
        driver.findElement(By.xpath("//input[@id = 'email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@id = 'pass']")).sendKeys(pwd);
        driver.findElement(By.xpath("//button[@class = '_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy']")).click();
		
	}

}
