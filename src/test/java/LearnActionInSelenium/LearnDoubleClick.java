package LearnActionInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class LearnDoubleClick {
	
	public static void main(String args [])
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
//	WebElement dclick = 	driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		Actions act = new Actions(driver);
//		act.doubleClick(dclick).build().perform();
		
//		driver.switchTo().alert().accept();
		
		WebElement rclick = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		  act.contextClick().build().perform();
		
		
	}

}
