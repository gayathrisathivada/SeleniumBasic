package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Xpath_ToHnadleDynamicElement_Contains {

	public static void main(String[] args)
	{
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.actitime.com/free-online-trial ");
		String text = driver.findElement(By.xpath("//h1[contains(text(),'You’re one click away')]")).getText();
		System.out.println(text);

	}

}
