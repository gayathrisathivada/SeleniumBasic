package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();    // Launching the browser
		
		driver.manage().window().maximize();      // Maximize the browser
		 
		driver.get("https://www.facebook.com/");  // Navigating to Facebook application
		
		By tag = By.tagName("input"); // Locating the element by using Tag name locator
		
        WebElement ele1 = driver.findElement(tag);      // finding the exact element in the application
		
		ele1.sendKeys("admin");  // entering the user name
		
		//driver.close();
		
	}

}
