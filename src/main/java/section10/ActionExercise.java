package section10;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class ActionExercise {

	@Test
	public void actionTest() {
		
		WebDriver driver= new EdgeDriver();
		
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[contains(text(),'Multiple Windows')]")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Click Here')]")).click();
		
	Set<String>	handles=driver.getWindowHandles();
	Iterator<String> it= handles.iterator();
	String parent=it.next();
	String child=it.next();
	driver.switchTo().window(child);
		driver.findElement(By.cssSelector(".example")).getText();
		System.out.println(driver.findElement(By.cssSelector(".example")).getText());
		driver.switchTo().window(parent);
		driver.findElement(By.cssSelector(".example h3")).getText();
		System.out.println(driver.findElement(By.cssSelector(".example h3")).getText());
		
	}
}
