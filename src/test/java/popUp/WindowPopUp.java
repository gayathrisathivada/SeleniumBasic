package popUp;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WindowPopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/25 ");
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[@id = 'compare']")).click();
		Set<String> OpenedWindows = driver.getWindowHandles();
		
		Iterator<String> iterator = OpenedWindows.iterator();

        while (iterator.hasNext()) 
        {
            String windowID = iterator.next();
            
            driver.switchTo().window(windowID);
           Thread.sleep(5000);
            System.out.println("Window Title: " + driver.getTitle());
        }

	}

}
