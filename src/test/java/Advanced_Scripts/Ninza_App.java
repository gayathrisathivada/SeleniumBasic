package Advanced_Scripts;

import org.apache.commons.math3.optim.nonlinear.vector.jacobian.AbstractLeastSquaresOptimizer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ninza_App {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.xpath("//input[@id = 'username']")).sendKeys("rmgyantra");
		driver.findElement(By.xpath("//input[@id = 'inputPassword']")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[.='Sign In']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[.='Create Campaign']")).click();
		driver.findElement(By.xpath("//input[@name = 'campaignName']")).sendKeys("Gayathri");
		driver.findElement(By.xpath("//input[@type = 'number']")).sendKeys("7");
		driver.findElement(By.xpath("//button[.='Create Campaign']")).click();
		Thread.sleep(8000);
	    driver.findElement(By.xpath("//div[@class='user-icon']")).click();
	    driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
				
		

	}

}
