package multipleElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IsMultiple_SelectClass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		WebElement day = driver.findElement(By.xpath("//select[@id = 'day']"));
		Select s = new Select(day);
		boolean multiSelect = s.isMultiple();
		if(multiSelect)
		{
			System.out.println("Day option is multi select one");
		}
		else
		{
			System.out.println("Day option is not multi select one"); // output is "Day option is not multi select one" because there is no - multiple = true in the html code.
		}
		

	}

}
