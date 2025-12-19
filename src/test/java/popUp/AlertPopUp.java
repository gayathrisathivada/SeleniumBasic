package popUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertPopUp {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts ");
		
		driver.findElement(By.xpath("//button[.='Click for JS Alert']")).click();
		Alert alert1 = driver.switchTo().alert();
		Thread.sleep(3000);
		alert1.accept();
		
		driver.findElement(By.xpath("//button[.='Click for JS Confirm']")).click();
		Alert alert2 = driver.switchTo().alert();
		Thread.sleep(3000);
		alert2.accept();
		
		driver.findElement(By.xpath("//button[.='Click for JS Prompt']")).click();
		Alert alert3 = driver.switchTo().alert();
		Thread.sleep(3000);
		alert3.sendKeys("abc");
		alert3.accept();

	}

}
