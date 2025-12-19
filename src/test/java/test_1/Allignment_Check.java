package test_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Allignment_Check {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		Thread.sleep(3000);
		WebElement FN = driver.findElement(By.name("firstname"));
		WebElement LN = driver.findElement(By.name("lastname"));
		
		int FN_x_axis = FN.getLocation().getX();
		int FN_y_axis = FN.getLocation().getY();
		
		int LN_x_axis = FN.getLocation().getX();
		int LN_y_axis = FN.getLocation().getY();
		
		if(FN_x_axis == LN_x_axis)
		{
			System.out.println("First name and Surname text fields are having same height");
		}
		else
		{
			System.out.println("No exact height");
		}
		if(FN_y_axis == LN_y_axis)
		{
			System.out.println("First name and Surname text fields are having same width");
		}
		else
		{
			System.out.println("No exact width");
		}
		

	}

}
