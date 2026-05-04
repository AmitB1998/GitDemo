package section10;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class WindowHandleDemo {
	@Test
	
	public void handleExample() {
		WebDriver driver= new EdgeDriver();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("a.blinkingText")).click();
		
	Set<String> handles=driver.getWindowHandles();
	Iterator<String> it= handles.iterator();
	String parent=it.next();
	String child=it.next();
	
	driver.switchTo().window(child);
	
	String[] msg=driver.findElement(By.cssSelector("p[class='im-para red']")).getText().split("at");
	msg[1]=msg[1].trim().split(" ")[0];
	
	System.out.println(msg[1]);
	
	driver.switchTo().window(parent);
	
	driver.findElement(By.cssSelector("input#username")).sendKeys(msg[1]);
	System.out.println("Code Executed Successfully");
	
	
	}
	

}
