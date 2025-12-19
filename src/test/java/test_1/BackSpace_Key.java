package test_1;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BackSpace_Key {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		WebElement FN = driver.findElement(By.name("firstname"));
        Thread.sleep(3000);
        String input = "abc";
		FN.sendKeys(input);
				
//		FN.sendKeys(Keys.BACK_SPACE); // It is deleting only one character
		
		int length = input.length();
		for(int i = 0; i <=length; i++)
		{
			FN.sendKeys(Keys.BACK_SPACE);
		}
       
		driver.close();
	}

}
