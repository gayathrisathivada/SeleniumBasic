package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id ='twotabsearchtextbox']")).sendKeys("iphone");
		Thread.sleep(5000);
		List<WebElement> autoSuggestions = driver.findElements(By.xpath("//div[@class = 's-suggestion s-suggestion-ellipsis-direction']"));
		for(WebElement AutoSuggestion : autoSuggestions)
		{
			String list = AutoSuggestion.getText();
			System.out.println(list);
		}
		

	}

}
