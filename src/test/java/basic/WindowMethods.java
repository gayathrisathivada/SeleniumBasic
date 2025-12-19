package basic;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class WindowMethods {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
//		driver.manage().window().minimize();
//		driver.manage().window().fullscreen();
		
//		Before Maximizing
		System.out.println("Before maximizing the screen the dimensions are: ");
		Dimension size = driver. manage().window().getSize();
		int ht = size.getHeight();
		int width = size.getWidth();
		System.out.println(size);
		System.out.println(ht);
		System.out.println(width);
		
//		After Maximizing the screen
		driver.manage().window().maximize();
		
		Dimension size1 = driver. manage().window().getSize();
		int ht1 = size.getHeight();
		int width1 = size.getWidth();
		System.out.println("After maximizing the screen the dimensions are: ");
		System.out.println(size1);
		System.out.println(ht1);
		System.out.println(width1);
		
//		Setting the size of the screen
		driver.manage().window().setSize(new Dimension(300,300));
		
//		get the position of the screen
		
		Point P = driver.manage().window().getPosition();
		int X = P.getX();
		int Y = P.getY();
		System.out.println(P);
		System.out.println(X);
		System.out.println(Y);
		
//		Set the position of the screen
		driver.manage().window().setPosition(new Point(300,300));
		
		

	}

}
