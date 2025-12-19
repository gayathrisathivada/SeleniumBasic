package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CSS_Selector {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.get("http://Amazon.in");
		
		//Syntax 1 for CSS Selector
		driver.findElement(By.cssSelector("[class='nav-a nav-a-2   nav-progressive-attribute']")).click();

		driver.findElement(By.cssSelector("[id = 'ab-registration-ingress-link']")).click();
		
		driver.findElement(By.cssSelector("[id = 'businessEmail-field-id']")).sendKeys("abc@gmail.com");
		
		driver.findElement(By.cssSelector("[id = 'submit-email']")).click();
		
	}

}
