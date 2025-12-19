package test_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prokabaddi {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.prokabaddi.com/standings ");
		Thread.sleep(3000);
		WebElement TeamName = driver.findElement(By.xpath("//div[@class = 'team-name']/p[.='Puneri Paltan']"));
		String teamName = TeamName.getText();
		Thread.sleep(3000);
		WebElement Played = driver.findElement(By.xpath("(//div[@class = 'team-name']/p[.='Puneri Paltan']/../..|//p[.='9'])[2]"));
		WebElement WonMatches = driver.findElement(By.xpath("((//div[@class = 'team-name']/p[.='Puneri Paltan']/../..|//p[.='6'])[2]"));
		WebElement LostMatches = driver.findElement(By.xpath("((//div[@class = 'team-name']/p[.='Puneri Paltan']/../..|//p[.='3'])[2]"));
		WebElement TotalPoints = driver.findElement(By.xpath("((//div[@class = 'team-name']/p[.='Puneri Paltan']/../..|//p[.='12'])[2]"));
		
		System.out.println(teamName +"- matches played : "+ Played.getText() );
		System.out.println(teamName +"- Won matches : "+ WonMatches.getText() );
		System.out.println(teamName +"- Lost matches : "+ LostMatches.getText() );
		System.out.println(teamName +"- Total Points gained : "+ TotalPoints.getText() );
		
		
	}

}
