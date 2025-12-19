package mouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoWebShop {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		Actions a = new Actions(driver);
		WebElement ele1 = driver.findElement(By.xpath("(//a[contains(text(),'Computers')])[1]"));
		a.moveToElement(ele1).perform();
		driver.findElement(By.xpath("(//a[contains(text(),'Desktops')])[1]")).click();
		

	}

}
