package multipleElements;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Images {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		List<WebElement> images = driver.findElements(By.xpath("//img"));
		int size = images.size();
		for(WebElement img : images)
		{			
			String src = img.getAttribute("src");
		System.out.println(src);
		}

	}

}
