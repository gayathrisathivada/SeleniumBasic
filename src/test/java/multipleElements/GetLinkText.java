package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class GetLinkText {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		List<WebElement> AllLinks = driver.findElements(By.xpath("//a"));
		int size = AllLinks.size();
		for (WebElement linkText : AllLinks) 
		{
            String Text = linkText.getText();
            {
                System.out.println(Text);
            }
		}

	}

}
