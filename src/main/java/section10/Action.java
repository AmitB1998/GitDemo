package section10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Action {

	@Test
	
	public void runCode() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.amazon.in/");
		
		Actions act= new Actions(driver);
		Thread.sleep(3000);
		
		act.moveToElement(driver.findElement(By.cssSelector("div#nav-link-accountList"))).contextClick().build().perform();
		
		//act.click(driver.findElement(By.cssSelector("input#twotabsearchtextbox"))).keyDown(Keys.SHIFT).sendKeys("Jhula").doubleClick().build().perform();
		
		System.out.println("Code Executed Successfully");
		System.out.println("Karbo");
		System.out.println("larbo");
		
//		driver.quit();
	}
	
	@Test
	
	public void runCode2() {
		System.out.println("Code Executed Successfully 2 times");
		System.out.println("Jitbo");
	}
}
