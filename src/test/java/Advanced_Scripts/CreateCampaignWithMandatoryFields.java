package Advanced_Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateCampaignWithMandatoryFields {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		//Login to application
		driver.findElement(By.xpath("//input[@id = 'username']")).sendKeys("rmgyantra");
		driver.findElement(By.xpath("//input[@id = 'inputPassword']")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[.='Sign In']")).click();
		Thread.sleep(5000);
		//Create a campaign
		driver.findElement(By.xpath("//span[.='Create Campaign']")).click();
		driver.findElement(By.xpath("//input[@name = 'campaignName']")).sendKeys("GayathriRushika");
		driver.findElement(By.xpath("//input[@type = 'number']")).sendKeys("7");
		driver.findElement(By.xpath("//button[.='Create Campaign']")).click();
		Thread.sleep(3000);
		//Print the toast message
		WebElement txt = driver.findElement(By.xpath("//div[@role='alert']"));
		String msg = txt.getText();
		System.out.println(msg);
		//Validation
		if(msg.contains("Successfully Added"))
		{
			System.out.println("Campaign is created");
		}
		else
		{
			System.out.println("Campaign is not created");
		}
		//Logout the application
	     WebElement user_icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
	    Actions a = new Actions(driver);
	    a.moveToElement(user_icon).perform();	    
	    WebElement logOut_btn = driver.findElement(By.xpath("//div[@class='dropdown-item logout']"));
	    a.moveToElement(logOut_btn).click().perform();
	    //Close the browser
	    driver.quit();
		

	}

}
