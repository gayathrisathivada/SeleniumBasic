package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class X_path_Traversing {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@class = 'Pke_EE']")).sendKeys("REDMI 14C 5G (Stargaze Black, 64 GB)");
		driver.findElement(By.xpath("//button[@class = '_2iLD__']")).click();
		String mobile = driver.findElement(By.xpath("//div[.='REDMI 14C 5G (Stargaze Black, 64 GB)']")).getText();
		String price = driver.findElement(By.xpath("//div[.='REDMI 14C 5G (Stargaze Black, 64 GB)']/../..//div[@class='Nx9bqj _4b5DiR']")).getText();
        System.out.println("The Price of the "+mobile+"is "+ price);
         
		String Ratings_Rev = driver.findElement(By.xpath("//div[.='REDMI 14C 5G (Stargaze Black, 64 GB)']/..//span[@class='Wphh3N']")).getText();
        System.out.println(Ratings_Rev);
	}

}
