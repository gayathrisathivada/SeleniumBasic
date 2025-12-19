package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllMobilesAddedToCart {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id ='twotabsearchtextbox']")).sendKeys("iphone");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		
		List<WebElement> cart = driver.findElements(By.xpath("//button[.='Add to cart']"));
//		int iphone_size = iphones.size();
		for(WebElement mobiles : cart)
		{
//			WebElement cart = mobiles.findElement(By.xpath("//span[@id = 'nav-cart-count']"));
			mobiles.click();
			System.out.println("All iphones are added to cart");
		}

	}

}
