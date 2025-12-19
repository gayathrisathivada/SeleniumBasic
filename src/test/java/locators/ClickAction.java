package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickAction {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();    // Launching the browser
		driver.manage().window().maximize();      // Maximize the browser
		driver.get("https://www.amazon.in/");    // Navigating to Amazon application
		
		By id1 = By.id("twotabsearchtextbox");    //finding the Search box with ID Locator
		WebElement ele1 = driver.findElement(id1);   // finding the exact Search webelement in the page
		
		ele1.sendKeys("iphone");                  // Entering the text in Search text field
		
		By id2 = By.id("nav-search-submit-text");  // finding the Search button
		WebElement ele2 = driver.findElement(id2);  // finding the exact Search button in the page
		
		ele2.click();   // performing the click action on search button
		
		//driver.close();
				
	}

}
