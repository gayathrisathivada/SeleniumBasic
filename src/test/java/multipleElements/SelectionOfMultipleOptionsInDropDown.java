package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectionOfMultipleOptionsInDropDown {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		WebElement year = driver.findElement(By.xpath("//select[@id = 'year']"));
		Select s = new Select(year);
		List<WebElement> options = s.getOptions();
		
		for(int i=0; i<5; i++)
		{
	       s.selectByIndex(i);
		}

	}

}
