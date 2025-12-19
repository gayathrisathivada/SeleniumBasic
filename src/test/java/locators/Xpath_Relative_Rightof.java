package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Xpath_Relative_Rightof {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement return_ord = driver.findElement(By.xpath("//a[@id = 'nav-orders']"));
		
		driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(return_ord)).click();

	}

}
