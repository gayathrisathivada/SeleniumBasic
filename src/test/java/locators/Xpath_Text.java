package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Xpath_Text {

	public static void main(String[] args) 
	{
		WebDriver driver =new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("http://naukri.com");
		driver.findElement(By.xpath("//a[text() = 'Login']")).click();
		driver.findElement(By.xpath("//span[text() = 'Sign in with Google']")).click();

	}

}
