package LearnSwitchTo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LearnFrame {

	
	public static void main(String args [])
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
		
//		driver.switchTo().frame("singleframe");
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("manjay");
		
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("manjay");
		
//		driver.switchTo().parentFrame();    //back to parent frame
		driver.switchTo().defaultContent();   //back to parent frmae
		
	}
}
