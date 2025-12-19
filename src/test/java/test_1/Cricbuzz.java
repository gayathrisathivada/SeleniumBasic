package test_1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cricbuzz {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.cricbuzz.com");
		driver.findElement(By.xpath("//img[@class = 'cb-view-all-ga']")).click();
		driver.findElement(By.xpath("//div[.='Bangladesh Women won by 7 wkts']")).click();
		driver.findElement(By.xpath("//a[.='Scorecard']")).click();
		WebElement innings = driver.findElement(By.xpath("//div[@id = 'innings_1']"));
		List<WebElement> batsman = innings.findElements(By.xpath("//div[contains(@class, 'cb-scrd-itms')]"));
		
		
		List<WebElement> list = driver.findElements(By.xpath("//div[.='Batter']"));
		for (WebElement names : list)
		{
			String Batters = names.getText();
			System.out.println(Batters);
//			cb-col cb-col-100 cb-scrd-itms
		}

	}

}
