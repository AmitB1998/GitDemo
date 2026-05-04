package section10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class FrameExample {

	@Test
	public void frameTest() {
		WebDriver driver= new EdgeDriver();
		Actions a= new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/droppable/");
		driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
		driver.findElement(By.id("draggable")).click();
		
		a.dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.cssSelector("div[id='droppable']"))).build().perform();
        driver.switchTo().defaultContent();
        
        a.moveToElement(driver.findElement(By.cssSelector("li.dropdown"))).build().perform();
        System.out.println("KKR won the match");
        
        System.out.println("KKR won the match develop branch");
        System.out.println("KKR won the match again");
        
	}
}
