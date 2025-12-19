package keyBoardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeysUpKeysDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class = '_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy'] ")).click();
		WebElement FN = driver.findElement(By.name("firstname"));
		Actions a = new Actions(driver);
		String input = "gayatri";
		
		FN.click();
		
		for (int i = 0; i < input.length(); i++) 
		{
            char ch = input.charAt(i);

            if (i % 2 == 0)
            {
                a.keyDown(Keys.SHIFT).sendKeys(Character.toString(ch)).perform();
                a.keyUp(Keys.SHIFT).perform();
            } else 
            {
              a.sendKeys(Character.toString(ch)).perform();
            }
		}


	}

}
