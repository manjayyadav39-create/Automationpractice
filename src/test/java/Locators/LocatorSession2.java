package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.util.*;

import com.sun.tools.javac.util.List;

public class LocatorSession2 {
	 
	public static void main(String args [])
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("http://www.facebook.com");
		
//	relative path and its type
		
//	 operators  
		
//		WebElement register = driver.findElement(By.xpath("//a[@role='button'][@data-testid='open-registration-form-button']"));
//		     register.click();
		
// operator --and
//		WebElement register = driver.findElement(By.xpath("//a[@role='button' and @data-testid='open-registration-form-button']"));
//	     register.click();
	
// operator -- or
//		WebElement emailinput = driver.findElement(By.xpath("//input[@id='email' or @name = 'email']"));
//		           emailinput.sendKeys("manjay yadav");
		           
// - contains
	//	WebElement pasinput = driver.findElement(By.xpath("//input[contains(@aria-label,'Passw')]"));
	//	pasinput.sendKeys("passowrd");
		
		
	//Starts with
		
		WebElement sinput = driver.findElement(By.xpath("//input[starts-with(@aria-label,'Email')]"));
		      sinput.sendKeys("jhhkh");
		      
   // Ends with
		      
		      WebElement sinpas = driver.findElement(By.xpath("//input[ends-with(@aria-label,'word')]"));
		      sinpas.sendKeys("pasdifoas");
		      
// text()  --//input[text()='forgot password']
		      
		//            //input[@name='email']//parent::div
		              //input[@name='name']//ancestor::div[2]
		              //div[@class='_6lix']//child::div[i]
		    //div[@class='_6lux']//descendant::input[1]
		      
		      //div[@name='jazoes']//following-sibling::input
		      //div[name="lsd"]//preceding-sibling::input[1]
		      
		      
		   java.util.List<WebElement>  anchortag =  driver.findElements(By.tagName("a"));
		      
		      System.out.println(anchortag.size());
		     for(WebElement w : anchortag)
		     {
		    	 System.out.println(w.getAttribute("href"));
		     }
		
	}

}
