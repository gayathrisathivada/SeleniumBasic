package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class GetTextMethod {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.actitime.com/free-online-trial ");
		
		String txt = driver.findElement(By.className("start-trial__title")).getText();
		System.out.println(txt);

	}

}
