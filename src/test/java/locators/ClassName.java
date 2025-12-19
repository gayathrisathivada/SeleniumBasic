package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		By Text = By.className("Pke_EE");
		
		WebElement ele1 = driver.findElement(Text);
		
		ele1.sendKeys("mobiles");
		
		By btn = By.className("_2iLD__");
		
		WebElement ele2 = driver.findElement(btn);
		
		ele2.click();
		
	//	driver.close();
		
		
		

	}

}
