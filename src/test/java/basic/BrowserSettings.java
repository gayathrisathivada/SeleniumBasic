package basic;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserSettings {

	public static void main(String[] args) 
	{
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.get("https://www.facebook.com/");
		
		System.out.println(" Now I am in facebook page");
		
		driver.navigate().back();
		
		System.out.println("Now I went back to Google page");
		
		driver.navigate().forward();
		
		System.out.println("Now I navigated to Facebook page again");
		
		driver.navigate().refresh();
		
		System.out.println("Now I refreshed the page");
		
		driver.manage().window().setSize(new Dimension(300,500));
		driver.manage().window().setPosition(new Point(180,300));
		
		driver.manage().window().maximize();
		driver.manage().window().fullscreen();
		driver.manage().window().minimize();
		
//		driver.close();
	}

}
