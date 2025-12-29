package Locators;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class LocatorSession1 {
	public static void main(String arga [])
	{
		 WebDriver driver = new FirefoxDriver();
		 driver.get("http://www.facebook.com");
		 
//		 WebElement input = driver.findElement(By.xpath("//*[@name='email']"));
//		 input.sendKeys("manjay.yadav@gmail.com");
		 
		 WebElement emal = driver.findElement(By.name("email"));
		 emal.sendKeys("manjay.yadav");
		 
		 WebElement pss = driver.findElement(By.id("pass"));
		  pss.sendKeys("manjay");
		  
		  ///id//name//xpath//classname//css//
		  
	//	  WebElement linktext = driver.findElement(By.linkText("Forgotten password?"));
	//	  linktext.click();
		  
//		  WebElement partiallinktext = driver.findElement(By.partialLinkText("Forgotten"));
		  
//		  partiallinktext .click();
		  
		  
//		  WebElement classname = driver.findElement(By.className("selected"));
//		  classname.clzz);
		  
		  WebElement cssid = driver.findElement(By.cssSelector("#jsldj"));
		        cssid.click();
		        
		       
		        
		  
		  
		  
		  
		  
		 
	}

}
