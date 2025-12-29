package LearnSwitchTo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LearnAlerts {

	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		
//		driver.findElement(By.xpath("//a[text()='Alert with OK ']")).click();
		
//	   driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
	//	Thread.sleep(2000);
	//	driver.switchTo().alert().accept();
	//String alertText=   driver.switchTo().alert().getText();
	//System.out.println(alertText);
	   
	//   driver.switchTo().alert().dismiss();
	   
	   ///-----------confirm alert
//	   driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
//	   driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
	//   driver.switchTo().alert().accept();
//	   driver.switchTo().alert().dismiss();
		
		///-----------prompt alert----
		driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		driver.switchTo().alert().sendKeys("manjay");
	    driver.switchTo().alert().accept();
	}
}
