package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class HiddenPopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/ ");
		// For Hidden popups no extra effort is not needed.Directly we can inspect and continue the script.
		driver.findElement(By.xpath("//a[@id = 'login-link']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[. = 'Sign in with google']")).click();

	}

}
