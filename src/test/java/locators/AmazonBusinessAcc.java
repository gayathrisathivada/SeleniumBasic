package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonBusinessAcc {

	public static void main(String[] args) {
WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://Amazon.in");
		
		By HelloSignIn = By.id("nav-link-accountList-nav-line-1");
		WebElement ele1 = driver.findElement(HelloSignIn);
		ele1.click();
		
		By CreateBtn = By.id("ab-registration-ingress-link");
		WebElement ele2 = driver.findElement(CreateBtn);
		ele2.click();
		
		By Email = By.id("businessEmail-field-id");
		WebElement ele3 = driver.findElement(Email);
		ele3.sendKeys("abc@gmail.com");
		
		By GetStarted = By.id("submit-email");
		WebElement ele4 = driver.findElement(GetStarted);
		ele4.click();
		
		//driver.close();

		
	}

}
