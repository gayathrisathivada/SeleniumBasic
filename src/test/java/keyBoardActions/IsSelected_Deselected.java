package keyBoardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class IsSelected_Deselected {

	public static void main(String[] args) 
	{
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy'] ")).click();
		WebElement radio_btn1 = driver.findElement(By.xpath("(//input[@id = 'sex'])[1]"));
		radio_btn1.click();
		if (radio_btn1.isSelected())
		{
			System.out.println("Female radio button is selected");
		}
		else
		{
			System.out.println("Female radio button is not selected");
		}
		WebElement radio_btn2 = driver.findElement(By.xpath("(//input[@id = 'sex'])[2]"));
		radio_btn2.click();
		if (radio_btn2.isSelected())
		{
			System.out.println("Male radio button is selected and Female radio button is deselected");
		}
		else
		{
			System.out.println("Male radio button is not selected");
		}
		if (radio_btn1.isSelected())
		{
			System.out.println("Female radio button is selected");
		}
		else
		{
			System.out.println("Female radio button is not selected");
		}

	}

}
