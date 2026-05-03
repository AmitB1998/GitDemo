package section10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FrameExercise {

	@Test
	public void frameTest() {
		WebDriver driver = new EdgeDriver();
		
			driver.get("https://the-internet.herokuapp.com/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.manage().window().maximize();

			getFrameName(driver);
			driver.quit();
		} 
	


	private static void getFrameName(WebDriver driver) {
		driver.findElement(By.xpath("//a[contains(text(),'Nested Frames')]")).click();

//		driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-top']")));
		driver.switchTo().frame("frame-top");
//		driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-middle']")));
		driver.switchTo().frame("frame-middle");
		System.out.println(driver.findElement(By.cssSelector("div[id='content']")).getText());
	}
	
}
