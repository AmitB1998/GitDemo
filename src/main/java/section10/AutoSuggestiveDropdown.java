package section10;

import java.awt.RenderingHints.Key;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AutoSuggestiveDropdown {

	
	@Test
	public void autoSuggestiveDropdownTest() throws InterruptedException {
		WebDriver driver= new EdgeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.manage().window().maximize();
		
		SoftAssert st= new SoftAssert();
		int links=driver.findElements(By.tagName("a")).size();
//		Assert.assertEquals(links, 25);
		st.assertEquals(links, 25);
		
		
		 System.out.println(driver.findElements(By.tagName("a")).size());
	driver.findElement(By.cssSelector("input#autocomplete")).sendKeys("ind");
	Thread.sleep(5000);
	driver.findElement(By.cssSelector("input#autocomplete")).sendKeys(Keys.DOWN);
	driver.findElement(By.cssSelector("input#autocomplete")).sendKeys(Keys.DOWN,Keys.ENTER);
	
	System.out.println(driver.findElement(By.cssSelector("input#autocomplete")).getAttribute("value"));
	
	st.assertEquals(driver.getTitle(), "Practice page");
//	List<WebElement> countries= driver.findElements(By.cssSelector("li[class='ui-menu-item'] div"));
//
//	for(int i=0;i<countries.size();i++) {
//	System.out.println(countries.get(i).getText());
//		if(countries.get(i).getText().equalsIgnoreCase("India")) {
//			countries.get(i).click();
//		}
//	}
//		
	st.assertAll();
		driver.quit();
		
	}
}
