package test_1;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AttributeProperty_Google {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		List<WebElement> link = driver.findElements(By.tagName("a"));
		
		for(WebElement Links:link )
		{			@Nullable
			String AllLinks = Links.getAttribute("href");
		
		    System.out.println(AllLinks);
			
		}

	}

}
