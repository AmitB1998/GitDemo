package section10;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class WebTableAssignment {

	
	@Test
	public void webTableTest() {
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
	List<WebElement> rowCount=	driver.findElements(By.cssSelector("table[name='courses'] tr"));
	
	System.out.println("Number of rows in the table: "+rowCount.size());
	
	List<WebElement> ColCount=	driver.findElements(By.cssSelector("table[name='courses'] tr th"));
	
	
	System.out.println("Number of rows in the table: "+ColCount.size());
	
	System.out.println(driver.findElement(By.cssSelector("table[name='courses'] tr:nth-child(3)")).getText());
	}
	
	
}
