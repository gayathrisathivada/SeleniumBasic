package multipleElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_SelectClass 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		WebElement day = driver.findElement(By.xpath("//select[@id = 'day']"));
		WebElement month = driver.findElement(By.xpath("//select[@id = 'month']"));
		WebElement year = driver.findElement(By.xpath("//select[@id = 'year']"));
		
		Select s = new Select(day);
		s.selectByIndex(10);
		Thread.sleep(3000);
		Select s1 = new Select(month);
		s1.selectByValue("August");
		Thread.sleep(3000);
		Select s2 = new Select(year);
		s2.selectByVisibleText("2025");
		
		

	}

}
