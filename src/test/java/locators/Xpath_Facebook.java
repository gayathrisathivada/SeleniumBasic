package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Xpath_Facebook {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//input[@id = 'email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@id = 'pass']")).sendKeys("pass");
//	    driver.findElement(By.xpath("//button[@id = 'u_0_5_HQ']")).click(); // it is giving exception - NoSuchElementException
		driver.findElement(By.xpath("//button[text() = 'Log in']")).click();

	}

}
