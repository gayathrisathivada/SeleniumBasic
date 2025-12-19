package multipleElements;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class FaceBook_MonthList {

	public static void main(String[] args) 
	{
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@class ='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		WebElement month_dropdown = driver.findElement(By.xpath("//select[@id = 'month']"));
				
        Select select = new Select(month_dropdown);
      
        List<WebElement> options = select.getOptions(); 
        
        List<String> monthNames = new ArrayList<>();
        for (WebElement option : options)
        {
            monthNames.add(option.getText());
        }
        
        Collections.sort(monthNames);
        for (String monthsList : monthNames) 
        {
            System.out.println(monthsList);
        }


	}

}
