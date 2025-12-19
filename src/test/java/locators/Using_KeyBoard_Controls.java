package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Using_KeyBoard_Controls {

	public static void main(String[] args) 
	{
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement UN = driver.findElement(By.xpath("//input[@id = 'email']"));
		UN.sendKeys("abc",Keys.CONTROL+"a");
		UN.sendKeys(Keys.CONTROL+"c");
		UN.sendKeys(Keys.TAB, Keys.CONTROL+"v");

	}

}
