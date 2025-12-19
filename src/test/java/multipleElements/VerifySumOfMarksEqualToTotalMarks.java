package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifySumOfMarksEqualToTotalMarks
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Hp/Desktop/Rows.html");
		String TotalMarks = driver.findElement(By.xpath("//tr[7]/td[3]")).getText();
		
		int Total = Integer.parseInt(TotalMarks); // Get the total marks from the last row (Total)
		
		List<WebElement> marks = driver.findElements(By.xpath("//tr[td[1] != '' and td[2] != 'Total']/td[3]")); // Get all mark cells (excluding the Total row)
		
		int sum =0;
		
		for(WebElement Marks:marks)
		{
			String list = Marks.getText();
			int List = Integer.parseInt(list);
			sum += List;
		}
		
		System.out.println("Sum of the marks = "+ sum);
		System.out.println("Total marks = "+ Total);
	
		if(sum == Total)
		{
			System.out.println("Total marks displayed in the table is equal to sum of marks.");
		}
		else
		{
			System.out.println("Total marks displayed in the table is not equal to sum of marks");
		}
			
	}
	
}
	

   

   

   


